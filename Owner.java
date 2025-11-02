package bookstoreapp;

import java.util.List;

// Owner class with a username and password
public class Owner {
    private String username;
    private String password;
    
    // Constructor with hardcoded username and password data
    public Owner() {
        this.username = "admin";
        this.password = "admin";
    }
    
    // Verifies the owner's login by comparing the username and password entered with the actual ones.
    public boolean authenticate(String username, String password) {
        return this.username.equals(username) && this.password.equals(password);
    }
    
    // Method to add a book to the bookstore
    public void addBook(Bookstore bookstore, Book book) {
        bookstore.addBook(book);
    }
    
    // Method to remove a book from the bookstore 
    public void removeBook(Bookstore bookstore, Book book) {
        bookstore.removeBook(book);
    }
    
    // Method to add a customer to the bookstore’s customer data list
    public void addCustomer(Bookstore bookstore, Customer customer) {
        bookstore.addCustomer(customer);
    }
    
    // Method to remove a customer from the bookstore’s customer data list
    public void removeCustomer(Bookstore bookstore, Customer customer) {
        bookstore.removeCustomer(customer);
    }
    
    // Finds the list of books that are in the bookstore
    public List<Book> getBooks(Bookstore bookstore) {
        return bookstore.getBooks();
    }
    
    // Finds the list of customers associated with the bookstore
    public List<Customer> getCustomers(Bookstore bookstore) {
        return bookstore.getCustomers();
    }
}


