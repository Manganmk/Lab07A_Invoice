import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProductTest
{
    static final double DELTA = 0.001;

    @Test
    void constructor()
    {
        Product p = new Product("Toaster", 29.95);
        assertEquals("Toaster", p.getDescription());
        assertEquals(29.95, p.getPrice(), DELTA);
    }

    @Test
    void constructorRejectsNegativePrice()
    {
        assertThrows(IllegalArgumentException.class, () -> new Product("Bad", -1.0));
    }
}
