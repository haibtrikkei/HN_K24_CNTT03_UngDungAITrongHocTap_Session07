package vidu_1;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

public class ProductDTOTest {

    @Test
    public void testConstructorAndGetters() {
        LocalDate date = LocalDate.of(2026, 12, 25);
        ProductDTO product = new ProductDTO("SP001", "Sữa tươi Vinamilk", "Vinamilk", 2026, date, 150, 35000);

        assertEquals("SP001", product.getId());
        assertEquals("Sữa tươi Vinamilk", product.getName());
        assertEquals("Vinamilk", product.getManufacturer());
        assertEquals(2026, product.getManufacturingYear());
        assertEquals(date, product.getExpirationDate());
        assertEquals(150, product.getQuantity());
        assertEquals(35000.0, product.getPrice());
    }

    @Test
    public void testSetters() {
        ProductDTO product = new ProductDTO();
        product.setId("SP002");
        product.setName("Mì Hảo Hảo");
        product.setManufacturer("Acecook");
        product.setManufacturingYear(2026);
        LocalDate date = LocalDate.of(2027, 2, 15);
        product.setExpirationDate(date);
        product.setQuantity(500);
        product.setPrice(4500.0);

        assertEquals("SP002", product.getId());
        assertEquals("Mì Hảo Hảo", product.getName());
        assertEquals("Acecook", product.getManufacturer());
        assertEquals(2026, product.getManufacturingYear());
        assertEquals(date, product.getExpirationDate());
        assertEquals(500, product.getQuantity());
        assertEquals(4500.0, product.getPrice());
    }

    @Test
    public void testEqualsAndHashCode() {
        LocalDate date = LocalDate.of(2026, 12, 25);
        ProductDTO p1 = new ProductDTO("SP001", "Sữa tươi Vinamilk", "Vinamilk", 2026, date, 150, 35000);
        ProductDTO p2 = new ProductDTO("SP001", "Sữa tươi Vinamilk", "Vinamilk", 2026, date, 150, 35000);
        ProductDTO p3 = new ProductDTO("SP002", "Mì Hảo Hảo", "Acecook", 2026, date, 500, 4500);

        assertEquals(p1, p2);
        assertNotEquals(p1, p3);
        assertEquals(p1.hashCode(), p2.hashCode());
    }

    @Test
    public void testToString() {
        LocalDate date = LocalDate.of(2026, 12, 25);
        ProductDTO product = new ProductDTO("SP001", "Sữa tươi Vinamilk", "Vinamilk", 2026, date, 150, 35000);
        String toStringStr = product.toString();
        
        assertTrue(toStringStr.contains("SP001"));
        assertTrue(toStringStr.contains("Sữa tươi Vinamilk"));
        assertTrue(toStringStr.contains("Vinamilk"));
    }
}
