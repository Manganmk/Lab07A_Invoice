public class LineItem
{
    private Product product;
    private int quantity;

    public LineItem(Product product, int quantity)
    {
        if (quantity < 1)
        {
            throw new IllegalArgumentException("Quantity must be at least 1: " + quantity);
        }
        this.product = product;
        this.quantity = quantity;
    }

    public Product getProduct()
    {
        return product;
    }

    public int getQuantity()
    {
        return quantity;
    }

    public double getTotalPrice()
    {
        return product.getPrice() * quantity;
    }

    public String format()
    {
        return String.format("%-26s%5d%10s%10s",
                product.getDescription(), quantity,
                String.format("$%.2f", product.getPrice()),
                String.format("$%.2f", getTotalPrice()));
    }
}
