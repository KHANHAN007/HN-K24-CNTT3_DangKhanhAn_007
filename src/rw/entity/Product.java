package rw.entity;

import rw.business.WarehouseBusiness;
import java.util.Scanner;

public class Product {
    private static final String PRODUCT_ID_REGEX = "P\\d{3}";//regex
    private String productId;
    private String productName;
    private double price;
    private int quantity;
    private String category;

    public Product() {
    }

    public Product(String productId, String productName, double price, int quantity, String category) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
        this.category = category;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void inputData(Scanner sc) {
        this.productId = inputProductId(sc);
        this.productName = readRequiredString(sc, "Nhập tên sản phẩm: ", "Tên sản phẩm không được để trống.");
        this.price = readPositiveDouble(sc, "Nhập giá nhập: ");
        this.quantity = readNonNegativeInt(sc, "Nhập số lượng tồn kho: ");
        this.category = readRequiredString(sc, "Nhập danh mục sản phẩm: ", "Danh mục sản phẩm không được để trống.");
    }

    public void displayData() {
        System.out.printf("| %-8s | %-25s | %12.2f | %10d | %-20s |%n",
                safeValue(productId),
                safeValue(productName),
                price,
                quantity,
                safeValue(category));
    }

    //bỏ trắng
    public static String normalizeProductId(String productId) {
        return productId == null ? "" : productId.trim().toUpperCase();
    }

    //validate id nhỏ
    public static boolean isValidProductId(String productId) {
        return normalizeProductId(productId).matches(PRODUCT_ID_REGEX);
    }

    //validate string
    public static String readRequiredString(Scanner sc, String message, String errorMessage) {
        while (true) {
            System.out.print(message);
            String input = sc.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println(errorMessage);
        }
    }

    //validate double
    public static double readPositiveDouble(Scanner sc, String message) {
        while (true) {
            System.out.print(message);
            String input = sc.nextLine().trim();
            try {
                double value = Double.parseDouble(input);
                if (value > 0) {
                    return value;
                }
            } catch (NumberFormatException ignored) {
            }
            System.out.println("Giá nhập phải là số lớn hơn 0.");
        }
    }

    //Validate int
    public static int readNonNegativeInt(Scanner sc, String message) {
        while (true) {
            System.out.print(message);
            String input = sc.nextLine().trim();
            try {
                int value = Integer.parseInt(input);
                if (value >= 0) {
                    return value;
                }
            } catch (NumberFormatException ignored) {
            }
            System.out.println("Số lượng tồn kho phải là số nguyên không âm.");
        }
    }

    //validate id
    private String inputProductId(Scanner sc) {
        while (true) {
            System.out.print("Nhập mã sản phẩm: ");
            String input = normalizeProductId(sc.nextLine());
            if (!isValidProductId(input)) {
                System.out.println("Mã sản phẩm phải theo định dạng Pxxx, ví dụ P001.");
                continue;
            }
            if (WarehouseBusiness.getInstance().isProductIdExists(input)) {
                System.out.println("Mã sản phẩm đã tồn tại");
                continue;
            }
            return input;
        }
    }

    private String safeValue(String value) {
        return value == null ? "" : value;
    }
}
