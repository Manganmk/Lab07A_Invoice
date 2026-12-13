import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InvoiceTest
{
    static final double DELTA = 0.001;

    Invoice invoice;

    @BeforeEach
    void setUp()
    {
        Address sams = new Address("Sam's Small Appliances", "100 Main Street", "Anytown", "CA", "98765");
        invoice = new Invoice(sams);
    }

    @Test
    void newInvoiceIsEmpty()
    {
        assertEquals(0, invoice.getItemCount());
        assertEquals(0.0, invoice.getAmountDue(), DELTA);
    }

    @Test
    void add()
    {
        invoice.add(new Product("Toaster", 29.95), 3);
        assertEquals(1, invoice.getItemCount());
        assertEquals("Toaster", invoice.getItem(0).getProduct().getDescription());
        assertEquals(3, invoice.getItem(0).getQuantity());
    }

    @Test
    void getAmountDueMatchesSample()
    {
        invoice.add(new Product("Toaster", 29.95), 3);
        invoice.add(new Product("Hair Dryer", 24.95), 1);
        invoice.add(new Product("Car Vacuum", 19.99), 2);
        assertEquals(154.78, invoice.getAmountDue(), DELTA);
    }

    @Test
    void setBillingAddress()
    {
        Address other = new Address("Bob's Shop", "1 Oak St", "Cincinnati", "OH", "45221");
        invoice.setBillingAddress(other);
        assertSame(other, invoice.getBillingAddress());
    }

    @Test
    void format()
    {
        invoice.add(new Product("Toaster", 29.95), 3);
        String text = invoice.format();
        assertTrue(text.contains("I N V O I C E"));
        assertTrue(text.contains("Sam's Small Appliances"));
        assertTrue(text.contains("Anytown, CA 98765"));
        assertTrue(text.contains("Toaster"));
        assertTrue(text.contains("AMOUNT DUE: $89.85"));
    }
}
