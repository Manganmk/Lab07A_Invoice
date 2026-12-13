import java.util.ArrayList;

public class Invoice
{
    private Address billingAddress;
    private ArrayList<LineItem> items = new ArrayList<>();

    public Invoice(Address billingAddress)
    {
        this.billingAddress = billingAddress;
    }

    public Address getBillingAddress()
    {
        return billingAddress;
    }

    public void setBillingAddress(Address billingAddress)
    {
        this.billingAddress = billingAddress;
    }

    public void add(Product product, int quantity)
    {
        items.add(new LineItem(product, quantity));
    }

    public int getItemCount()
    {
        return items.size();
    }

    public LineItem getItem(int index)
    {
        return items.get(index);
    }

    public double getAmountDue()
    {
        double amountDue = 0;
        for (LineItem item : items)
        {
            amountDue += item.getTotalPrice();
        }
        return amountDue;
    }

    public String format()
    {
        String thickLine = "=".repeat(51) + "\n";
        StringBuilder text = new StringBuilder();

        text.append(String.format("%30s%n%n", "I N V O I C E"));
        text.append(billingAddress.format()).append("\n\n");
        text.append(thickLine);
        text.append(String.format("%-26s%5s%10s%10s%n", "Item", "Qty", "Price", "Total"));
        text.append("-".repeat(51)).append("\n");
        for (LineItem item : items)
        {
            text.append(item.format()).append("\n");
        }
        text.append(thickLine);
        text.append(String.format("%nAMOUNT DUE: $%.2f%n", getAmountDue()));

        return text.toString();
    }
}
