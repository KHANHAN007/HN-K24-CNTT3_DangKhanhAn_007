package rw.presentation;

import rw.business.WarehouseBusiness;
import rw.entity.Product;

import java.util.Scanner;

public class WarehouseManagement {
    private static final Scanner SCANNER = new Scanner(System.in);
    private static final WarehouseBusiness WAREHOUSE_BUSINESS = WarehouseBusiness.getInstance();

    public static void main(String[] args) {
        while (true) {
            displayMenu();
            int choice = readMenuChoice();

            switch (choice) {
                case 1:
                    WAREHOUSE_BUSINESS.displayProducts();
                    break;
                case 2:
                    addProducts();
                    break;
                case 3:
                    updateProduct();
                    break;
                case 4:
                    deleteProduct();
                    break;
                case 5:
                    searchProduct();
                    break;
                case 6:
                    WAREHOUSE_BUSINESS.displayLowStockProducts();
                    break;
                case 7:
                    WAREHOUSE_BUSINESS.sortProductsByPriceAsc();
                    break;
                case 8:
                    System.out.println("Đã thoát chương trình.");
                    return;
                default:
                    System.out.println("Lựa chọn không hợp lệ. Vui lòng chọn từ 1 đến 8.");
            }
        }
    }

    //Phương thức in menu
    private static void displayMenu() {
        System.out.println("\n******************** MENU QUẢN LÝ KHO ********************");
        System.out.println("1. Hiển thị danh sách sản phẩm.");
        System.out.println("2. Thêm mới sản phẩm.");
        System.out.println("3. Cập nhập thông tin sản phẩm theo mã.");
        System.out.println("4. Xoá sản phẩm theo mã.");
        System.out.println("5. Tìm kiếm sản phẩm theo tên.");
        System.out.println("6. Cảnh báo sản phẩm sắp hết hàng (Quantity < 5).");
        System.out.println("7. Sắp xếp sản phẩm theo giá tăng dần.");
        System.out.println("8. Thoát.");
        System.out.print("Lựa chọn của bạn: ");
    }

    //Phương thức đọc lựa chọn
    private static int readMenuChoice() {
        while (true) {
            String input = SCANNER.nextLine().trim();
            try {
                int choice = Integer.parseInt(input);
                if (choice >= 1 && choice <= 8) {
                    return choice;
                }
            } catch (NumberFormatException ignored) {
            }
            System.out.print("Vui lòng nhập lựa chọn từ 1 đến 8: ");
        }
    }

    //Phương thức thêm sản phẩm
    private static void addProducts() {
        String continueChoice;
        int count = 0;
        System.out.println("Bạn đang thêm sản phẩm thứ " + ++count + ".");
        do {
            Product product = new Product();
            product.inputData(SCANNER);
            if (WAREHOUSE_BUSINESS.addProduct(product)) {
                System.out.println("Thêm sản phẩm thành công.");
            } else {
                System.out.println("Mã sản phẩm đã tồn tại");
            }
            continueChoice = readYesNoChoice("Bạn có muốn tiếp tục thêm không? (Y/N): ");
            if("Y".equalsIgnoreCase(continueChoice)){
                System.out.println("\nBạn đang thêm sản phẩm thứ " + ++count + ".");
            }
        } while ("Y".equalsIgnoreCase(continueChoice));
    }

    //Phương thức cập nhập sản phẩm
    private static void updateProduct() {
        System.out.print("Nhập mã sản phẩm cần cập nhật: ");
        String productId = Product.normalizeProductId(SCANNER.nextLine());
        if (WAREHOUSE_BUSINESS.updateProductById(productId, SCANNER)) {
            System.out.println("Cập nhật sản phẩm thành công.");
        } else {
            System.out.println("Mã sản phầm không tồn tại");
        }
    }

    //Phương thức xoá
    private static void deleteProduct() {
        System.out.print("Nhập mã sản phẩm cần xoá: ");
        String productId = Product.normalizeProductId(SCANNER.nextLine());
        if (WAREHOUSE_BUSINESS.deleteProductById(productId)) {
            System.out.println("Xoá sản phẩm thành công.");
        } else {
            System.out.println("Mã sản phầm không tồn tại");
        }
    }

    //Phương thức tìm kiếm
    private static void searchProduct() {
        String keyword = Product.readRequiredString(SCANNER, "Nhập tên sản phẩm cần tìm: ", "Từ khoá tìm kiếm không được để trống.");
        WAREHOUSE_BUSINESS.searchProductByName(keyword);
    }

    //Phương thức Yes or No
    private static String readYesNoChoice(String message) {
        while (true) {
            System.out.print(message);
            String choice = SCANNER.nextLine().trim().toUpperCase();
            if ("Y".equals(choice) || "N".equals(choice)) {
                return choice;
            }
            System.out.println("Vui lòng nhập Y hoặc N.");
        }
    }
}
