package bookstoreapp;

public class Book {
    private String name;
    private double price;

    // Constructor to initialize book with name and price
    public Book(String name, double price) {
        this.name = name;
        this.price = price;
    }

    // Getter method used to get name of book
    public String getName() {
        return name;
    }

    // Getter method used to get price of book
    public double getPrice() {
        return price;
    }

    // Override equals method which compared books based on their name
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Book book = (Book) obj;
        return name.equals(book.name);
    }

    // Returns string representation of book
    @Override
    public String toString() {
        return name + " ($" + String.format("%.2f", price) + ")";
    }
}
