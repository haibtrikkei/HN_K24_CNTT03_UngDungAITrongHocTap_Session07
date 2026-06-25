package vidu_1;

import java.io.IOException;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Đường dẫn tương đối tính từ thư mục gốc của project
        String csvFilePath = "src/main/java/data/products.csv";
        
        System.out.println("=== ĐỌC DỮ LIỆU TỪ FILE CSV ===");
        System.out.println("Đường dẫn file: " + csvFilePath);
        
        try {
            List<ProductDTO> products = ProductConverter.readProductsFromCsv(csvFilePath);
            
            System.out.println("\nĐọc thành công! Danh sách sản phẩm (" + products.size() + " sản phẩm):");
            System.out.println("====================================================================================================");
            for (ProductDTO p : products) {
                System.out.printf("Mã: %-6s | Tên: %-35s | NSX: %-18s | Năm SX: %d | HSD: %s | SL: %-3d | Giá: %,.0f VNĐ%n",
                        p.getId(), p.getName(), p.getManufacturer(), p.getManufacturingYear(), 
                        p.getExpirationDate(), p.getQuantity(), p.getPrice());
            }
            System.out.println("====================================================================================================");
            
        } catch (IOException e) {
            System.err.println("Đã xảy ra lỗi khi đọc file CSV: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
