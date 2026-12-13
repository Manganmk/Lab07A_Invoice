public class Product
{
    private String description;
    private double price;

    public Product(String description, double price)
    {
        if (price < 0)
        {
            throw new IllegalArgumentException("Price cannot be negative: " + price);
        }
        this.description = description;
        this.price = price;
    }

    public String getDescription()
    {
        return description;
    }

    public double getPrice()
    {
        return price;
    }
}
