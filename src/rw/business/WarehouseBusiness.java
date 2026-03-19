package rw.business;

import rw.entity.Product;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;
import java.util.stream.Collectors;

public class WarehouseBusiness {
    private static final WarehouseBusiness INSTANCE = new WarehouseBusiness();
    private final List<Product> products;

    private WarehouseBusiness() {
        this.products = new ArrayList<Product>();
    }

    public static WarehouseBusiness getInstance() {
        return INSTANCE;
    }

    //Kiem tra ton tai
    public boolean isProductIdExists(String productId) {
        String normalizedId = Product.normalizeProductId(productId);
        return products.stream()
                .anyMatch(product -> product.getProductId().equalsIgnoreCase(normalizedId));
    }

    public void displayProducts() {
        displayProductTable(products, "Danh sách sản phẩm đang rỗng.");
    }

    //thêm sẩn phẩm
    public boolean addProduct(Product product) {
        if (product == null || isProductIdExists(product.getProductId())) {
            return false;
        }
        return products.add(product);
    }

    // cập nhập theo id
    public boolean updateProductById(String productId, Scanner sc) {
        Optional<Product> optionalProduct = findProductById(productId);
        if (!optionalProduct.isPresent()) {
            return false;
        }
        Product product = optionalProduct.get();
        System.out.println("Nhấn Enter để giữ nguyên thông tin cũ.");
        updateProductName(product, sc);
        updatePrice(product, sc);
        updateQuantity(product, sc);
        updateCategory(product, sc);
        return true;
    }

    //xoá theo id
    public boolean deleteProductById(String productId) {
        Optional<Product> optionalProduct = findProductById(productId);
        if (!optionalProduct.isPresent()) {
            return false;
        }
        return products.remove(optionalProduct.get());
    }

    //Tìm kiếm
    public void searchProductByName(String keyword) {
        String normalizedKeyword = keyword == null ? "" : keyword.trim().toLowerCase();
        List<Product> result = products.stream().filter(product -> product.getProductName() != null && product.getProductName().toLowerCase().contains(normalizedKeyword)).collect(Collectors.toList());
        if (result.isEmpty()) {
            System.out.println("Không tìm thấy sản phẩm phù hợp.");
            return;
        }
        displayProductTable(result, "Không tìm thấy sản phẩm phù hợp.");
        System.out.println("Tổng số sản phẩm tìm thấy: " + result.size());
        System.out.println("Tổng số lượng tồn kho tìm thấy: " + result.stream().mapToInt(Product::getQuantity).sum());
    }

    //Lấy danh sách sắp hết hàng
    public void displayLowStockProducts() {
        List<Product> lowStockProducts = products.stream()
                .filter(product -> product.getQuantity() < 5)
                .collect(Collectors.toList());
        displayProductTable(lowStockProducts, "Không có sản phẩm nào sắp hết hàng.");
    }

    //Sắp xếp
    public void sortProductsByPriceAsc() {
        if (products.isEmpty()) {
            System.out.println("Danh sách sản phẩm đang rỗng.");
            return;
        }
        List<Product> sortedProducts = products.stream().sorted(Comparator.comparingDouble(Product::getPrice)).collect(Collectors.toList());
        products.clear();
        products.addAll(sortedProducts);
        System.out.println("Danh sách sản phẩm sau khi sắp xếp theo giá tăng dần:");
        displayProducts();
    }

    //Tìm theo id
    private Optional<Product> findProductById(String productId) {
        String normalizedId = Product.normalizeProductId(productId);
        return products.stream()
                .filter(product -> product.getProductId().equalsIgnoreCase(normalizedId))
                .findFirst();
    }

    //Bảng
    private void displayProductTable(List<Product> productList, String emptyMessage) {
        if (productList.isEmpty()) {
            System.out.println(emptyMessage);
            return;
        }
        printTableBorder();
        System.out.printf("| %-8s | %-25s | %-12s | %-10s | %-20s |%n", "Mã SP", "Tên sản phẩm", "Giá nhập", "Tồn kho", "Danh mục");
        printTableBorder();
        productList.stream().forEach(Product::displayData);
        printTableBorder();
    }

    private void printTableBorder() {
        System.out.println("+----------+---------------------------+--------------+------------+----------------------+");
    }

    //Cập nhập tên
    private void updateProductName(Product product, Scanner sc) {
        while (true) {
            System.out.printf("Nhập tên sản phẩm mới [%s]: ", product.getProductName());
            String input = sc.nextLine().trim();
            if (input.isEmpty()) {
                return;
            }
            product.setProductName(input);
            return;
        }
    }

    //cập nhap giá
    private void updatePrice(Product product, Scanner sc) {
        while (true) {
            System.out.printf("Nhập giá nhập mới [%.2f]: ", product.getPrice());
            String input = sc.nextLine().trim();
            if (input.isEmpty()) {
                return;
            }
            try {
                double newPrice = Double.parseDouble(input);
                if (newPrice > 0) {
                    product.setPrice(newPrice);
                    return;
                }
            } catch (NumberFormatException ignored) {
            }
            System.out.println("Giá nhập phải là số lớn hơn 0.");
        }
    }

    //Cập nhập số lượng
    private void updateQuantity(Product product, Scanner sc) {
        while (true) {
            System.out.printf("Nhập số lượng tồn kho mới [%d]: ", product.getQuantity());
            String input = sc.nextLine().trim();
            if (input.isEmpty()) {
                return;
            }
            try {
                int newQuantity = Integer.parseInt(input);
                if (newQuantity >= 0) {
                    product.setQuantity(newQuantity);
                    return;
                }
            } catch (NumberFormatException ignored) {
            }
            System.out.println("Số lượng tồn kho phải là số nguyên không âm.");
        }
    }

    //Cập nhập danh mục
    private void updateCategory(Product product, Scanner sc) {
        while (true) {
            System.out.printf("Nhập danh mục mới [%s]: ", product.getCategory());
            String input = sc.nextLine().trim();
            if (input.isEmpty()) {
                return;
            }
            product.setCategory(input);
            return;
        }
    }
}
