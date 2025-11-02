package bookstoreapp;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

// Bookstore with a list of books, list of customers and the owner
public class Bookstore {
    private List<Book> books;           // List to store books in the bookstore
    private List<Customer> customers;   // List to store customers of the bookstore
    private Owner owner;                // The owner of the bookstore
    
    // Constructor used to initialize the variables
    public Bookstore() {
        this.books = new ArrayList<>();
        this.customers = new ArrayList<>();
        this.owner = new Owner();
    }
    
    // Method to add a book to the bookstore if it isn't there
    public void addBook(Book book) {
        if (!books.contains(book)) {
            books.add(book);
        }
    }
    
    // Method to remove a book from the bookstore 
    public void removeBook(Book book) {
        books.remove(book);
    }
   
    // Returns list of books currently in the bookstore 
    public List<Book> getBooks() {
        return new ArrayList<>(books);
    }
    
    // Method to add a customer to the bookstore if they are not on the list
    public void addCustomer(Customer customer) {
        if (!customers.contains(customer)) {
            customers.add(customer);
        }
    }
    
    // Method to remove a customer from the bookstore
    public void removeCustomer(Customer customer) {
        customers.remove(customer);
    }
    
    // Returns a list of customers in the bookstore
    public List<Customer> getCustomers() {
        return new ArrayList<>(customers);
    }
   
    // Looks for a customer using their username and password, then returns the customer when found
    public Customer findCustomer(String username, String password) {
        return customers.stream()
            .filter(c -> c.getUsername().equals(username) && c.getPassword().equals(password))
            .findFirst()
            .orElse(null);
    }
    
    // Verifies the owner or customer by checking their login information
    public boolean authenticate(String username, String password) {
        if (owner.authenticate(username, password)) {
            return true;
        }
        return findCustomer(username, password) != null;
    }
    
    // Loads bookstore data
    public void loadData() {
        loadBooks();
        loadCustomers();
    }
    
    // Saves data 
    public void saveData() {
        saveBooks();
        saveCustomers();
    }
    
    // Uses books.txt file to load books
    private void loadBooks() {
        try (BufferedReader reader = new BufferedReader(new FileReader("books.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 2) {
                    books.add(new Book(parts[0], Double.parseDouble(parts[1])));
                }
            }
        } catch (IOException e) { // Error if it does not exist
            // File doesn't exist yet
        }
    }
   
    // If the file is found, then the list of books is saved
    private void saveBooks() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("books.txt"))) {
            for (Book book : books) {
                writer.write(book.getName() + "," + book.getPrice());
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    // Uses customers.txt file to load the customers
    private void loadCustomers() {
        try (BufferedReader reader = new BufferedReader(new FileReader("customers.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    Customer customer = new Customer(parts[0], parts[1]);
                    customer.setPoints(Integer.parseInt(parts[2]));
                    customers.add(customer);
                }
            }
        } catch (IOException e) { // If it does not exist, there is an error
            // File doesn't exist yet
        }
    }

    // Saves the customer to the file if it is found
    private void saveCustomers() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("customers.txt"))) {
            for (Customer customer : customers) {
                writer.write(customer.getUsername() + "," + customer.getPassword() + "," + customer.getPoints());
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
