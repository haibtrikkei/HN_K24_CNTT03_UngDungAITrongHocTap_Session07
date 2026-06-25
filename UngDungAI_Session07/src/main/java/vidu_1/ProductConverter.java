package vidu_1;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class ProductConverter {
    /**
     * Chuyển đổi dữ liệu từ file CSV sang danh sách các đối tượng ProductDTO.
     *
     * @param filePath Đường dẫn tới file CSV
     * @return Danh sách ProductDTO
     * @throws IOException Nếu xảy ra lỗi đọc file
     */
    public static List<ProductDTO> readProductsFromCsv(String filePath) throws IOException {
        List<ProductDTO> products = new ArrayList<>();
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            boolean isHeader = true;
            while ((line = br.readLine()) != null) {
                // Bỏ qua dòng tiêu đề đầu tiên
                if (isHeader) {
                    isHeader = false;
                    continue;
                }

                // Bỏ qua các dòng trống
                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] parts = line.split(",");
                if (parts.length >= 7) {
                    String id = parts[0].trim();
                    String name = parts[1].trim();
                    String manufacturer = parts[2].trim();
                    int manufacturingYear = Integer.parseInt(parts[3].trim());
                    LocalDate expirationDate = LocalDate.parse(parts[4].trim(), dateFormatter);
                    int quantity = Integer.parseInt(parts[5].trim());
                    double price = Double.parseDouble(parts[6].trim());

                    ProductDTO product = new ProductDTO(id, name, manufacturer, manufacturingYear, expirationDate, quantity, price);
                    products.add(product);
                }
            }
        }
        return products;
    }
}
