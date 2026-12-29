public class Product{
private final int id;
private String name;
private double price;
private String category;
private int stockQuantity;

    public Product(int id, String name, double price, String category, int stockQuantity) {
        this.id = id;
        setName(name);
        setPrice(price);
        setCategory(category);
        setStockQuantity(stockQuantity);
    }

    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if(price <0){
            throw new IllegalArgumentException("Price cannot be negative");
        }
        this.price = price;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        if (category == null || category.isBlank()) {
            throw new IllegalArgumentException("Category cannot be empty");
        }
        this.category = category;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    public void setStockQuantity(int stockQuantity) {
    if (stockQuantity < 0){
        throw new IllegalArgumentException("Stock quantity cannot be negative");
    }
        this.stockQuantity = stockQuantity;
    }

    @Override
    public String toString() {
        return "Product Name : " + name +
                "\nProduct Id : " + id +
                "\nPrice : " + price +
                "\nCategory : " + category +
                "\nStock Quantity : " + stockQuantity;
    }

}