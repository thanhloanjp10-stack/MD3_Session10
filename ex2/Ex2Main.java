package Session10_ex2;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Ex2Main {
    public static void main(String[] args) {
        // BƯỚC 1: Khai báo Scanner và HashMap (Lúc nãy bạn bị thiếu 2 dòng này)
        Scanner scanner = new Scanner(System.in);
        Map<String, Ex2Book> bookMap = new HashMap<>();

        // BƯỚC 2: Vòng lặp hiển thị Menu liên tục
        while (true) {
            System.out.println("************* MENU QUẢN LÝ SÁCH *************");
            System.out.println("1. Thêm sách");
            System.out.println("2. Tìm kiếm sách");
            System.out.println("3. Hiển thị danh sách sách");
            System.out.println("4. Thoát");
            System.out.println("Lựa chọn của bạn:");

            int choice = 0;
            try {
                // Đọc lựa chọn dưới dạng chữ rồi ép sang số nguyên
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập số từ 1 đến 4 !");
                continue;
            }

            // BƯỚC 3: Điều hướng chức năng theo lựa chọn
            switch (choice) {
                case 1:
                    addBook(scanner, bookMap);
                    break;
                case 2:
                    searchBook(scanner, bookMap);
                    break;
                case 3:
                    displayBooks(bookMap);
                    break;
                case 4:
                    System.out.println("Thoát chương trình.");
                    scanner.close();
                    return;
                default:
                    System.out.println("Lựa chọn không hợp lệ, vui lòng chọn lại!");
            }
        }
    }

    // CHỨC NĂNG 1: Thêm sách vào HashMap
    public static void addBook(Scanner scanner, Map<String, Ex2Book> bookMap) {
        String title = "";
        String author = "";
        int year = 0;

        while (true) {
            try {
                System.out.println("Nhập tên sách:");
                title = scanner.nextLine().trim();
                if (title.isEmpty()) {
                    throw new IllegalArgumentException("Vui lòng ko để trống !");
                }
                break;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        while (true) {
            try {
                System.out.println("Nhập tác giả:");
                author = scanner.nextLine().trim();
                if (author.isEmpty()) {
                    throw new IllegalArgumentException("Vui lòng ko để trống !");
                }
                break;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        while (true) {
            try {
                System.out.println("Nhập năm xuất bản:");
                String yearInput = scanner.nextLine().trim();
                if (yearInput.isEmpty()) {
                    throw new IllegalArgumentException("Vui lòng ko bỏ trống !");
                }
                year = Integer.parseInt(yearInput);
                if (year < 0) {
                    throw new IllegalArgumentException("Vui lòng nhập số nguyên >= 0 !");
                }
                break;
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập số nguyên >= 0 !");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        bookMap.put(title, new Ex2Book(title, author, year));
        System.out.println("Sách đã được thêm thành công.");
    }

    // CHỨC NĂNG 2: Tìm kiếm sách theo tên
    public static void searchBook(Scanner scanner, Map<String, Ex2Book> bookMap) {
        System.out.print("Nhập tên sách để tìm kiếm: ");
        String searchName = scanner.nextLine().trim();

        Ex2Book foundBook = null;
        for (Map.Entry<String, Ex2Book> entry : bookMap.entrySet()) {
            if (entry.getKey().equalsIgnoreCase(searchName)) {
                foundBook = entry.getValue();
                break;
            }
        }

        if (foundBook != null) {
            System.out.println("Thông tin sách tìm thấy: " + foundBook);
        } else {
            System.out.println("Không tìm thấy sách!");
        }
    }

    // CHỨC NĂNG 3: Hiển thị danh sách sách
    public static void displayBooks(Map<String, Ex2Book> bookMap) {
        if (bookMap.isEmpty()) {
            System.out.println("Danh sách sách trống!");
        } else {
            System.out.println("Danh sách sách:");
            for (Ex2Book book : bookMap.values()) {
                System.out.println(book);
            }
        }
    }
}
