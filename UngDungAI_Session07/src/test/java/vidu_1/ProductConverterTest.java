package vidu_1;

import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class ProductConverterTest {

    @Test
    public void testReadProductsFromCsvSuccess() throws IOException {
        String testCsvPath = "src/main/java/data/products.csv";
        List<ProductDTO> products = ProductConverter.readProductsFromCsv(testCsvPath);

        assertNotNull(products);
        assertEquals(20, products.size());

        // Kiểm tra dòng đầu tiên (SP001,Sữa tươi tiệt trùng Vinamilk 1L,Vinamilk,2026,2026-12-25,150,35000)
        ProductDTO p1 = products.get(0);
        assertEquals("SP001", p1.getId());
        assertEquals("Sữa tươi tiệt trùng Vinamilk 1L", p1.getName());
        assertEquals("Vinamilk", p1.getManufacturer());
        assertEquals(2026, p1.getManufacturingYear());
        assertEquals(LocalDate.of(2026, 12, 25), p1.getExpirationDate());
        assertEquals(150, p1.getQuantity());
        assertEquals(35000.0, p1.getPrice());
    }

    @Test
    public void testReadProductsFromCsvFileNotFound() {
        String invalidPath = "src/main/java/data/non_existent.csv";
        assertThrows(IOException.class, () -> {
            ProductConverter.readProductsFromCsv(invalidPath);
        });
    }
}
