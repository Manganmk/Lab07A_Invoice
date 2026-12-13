import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LineItemTest
{
    static final double DELTA = 0.001;

    @Test
    void constructor()
    {
        Product toaster = new Product("Toaster", 29.95);
        LineItem item = new LineItem(toaster, 3);
        assertSame(toaster, item.getProduct());
        assertEquals(3, item.getQuantity());
    }

    @Test
    void constructorRejectsZeroQuantity()
    {
        assertThrows(IllegalArgumentException.class,
                () -> new LineItem(new Product("Toaster", 29.95), 0));
    }

    @Test
    void getTotalPrice()
    {
        assertEquals(89.85, new LineItem(new Product("Toaster", 29.95), 3).getTotalPrice(), DELTA);
        assertEquals(24.95, new LineItem(new Product("Hair Dryer", 24.95), 1).getTotalPrice(), DELTA);
        assertEquals(39.98, new LineItem(new Product("Car Vacuum", 19.99), 2).getTotalPrice(), DELTA);
    }

    @Test
    void format()
    {
        LineItem item = new LineItem(new Product("Toaster", 29.95), 3);
        assertEquals("Toaster                       3    $29.95    $89.85", item.format());
    }
}
