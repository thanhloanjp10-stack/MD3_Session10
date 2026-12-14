package Session10_ex1;

import java.util.ArrayList;
import java.util.Scanner;

public class StudentManagement {
    public static void main(String[] args) {
        // Buoc 1: khoi tao cong cu nhap lieu va danh sach luu tru
        Scanner scanner = new Scanner(System.in);
        // Buoc 2: tao danh dach chua cac sinh vien
        ArrayList<Student> studentList = new ArrayList<Student>();

        // Buoc 3: vong lap chinh de nhap nhieu sinh vien lien tiep
        while (true) {
            String name = "";
            int age = 0;
            double gpa = 0.0;
        // Buoc 3.1: Nhap va kiem tra ten
            while (true) {// dung true de lap di lap lai cho den khi dung moi break
                try {
                    System.out.println("Nhap ten sinh vien:");
                    name = scanner.nextLine().trim();// dung trim() de cat khoang trang thua 2 dau
                    // neu chuoi rong => chu dong nem loi throw de nhay xuong catch
                    if (name.isEmpty()) {
                        throw new IllegalArgumentException("Vui long khong de trong!");
                    }
                    break;
                } catch (IllegalArgumentException e) {
                    // hung loi chuoi rong va in thong bao
                    System.out.println(e.getMessage());
                }
        // Buoc 3.2: Nhap va kiem tra tuoi
                while (true) {
                    try {
                        System.out.println("Nhap tuoi sinh vien:");
                        String ageInput = scanner.nextLine().trim();
                        // kiem tra bo trong
                        if (ageInput.isEmpty()) {
                            throw new IllegalArgumentException("Vui long khong de trong!");
                        }
                        // Ep kieu du lieu tu chu sang so nguyen
                        // Neu go chu se hien loi NumberFormatException
                        age = Integer.parseInt(ageInput);
                        // kiem tra dieu kien tuoi ko duoc am
                        if (age < 0 ) {
                            throw new IllegalArgumentException("Vui long nhap so nguyen >=0 !");
                        }
                        break;
                    } catch (NumberFormatException e) {
                        // hung loi khi nguoi dung nhap chu hoac so thap phan
                        System.out.println(e.getMessage());
                    }
                }
        // Buoc 3.3: Nhap va kiem tra diem trung binh
        while (true) {
            try {
                System.out.println("Nhap diem trung binh cua sinh vien:");
                String gpaInput = scanner.nextLine().trim();
                // kiem tra bo trong
                if (gpaInput.isEmpty()) {
                    throw new IllegalArgumentException("Vui long khong de trong!");
                }
                // Ep kieu tu chu sang so thuc
                gpa = Double.parseDouble(gpaInput);

                // Kiem tra dieu kien diem >=0
                if (gpa < 0) {
                    throw new IllegalArgumentException("Vui long nhap so thuc >=0 !");
                }
                break;
            } catch (NumberFormatException e) {
                // hung loi bo trong hoac diem am
                System.out.println(e.getMessage());
            }
        }
        // Buoc 4: Tao doi tuong student hop le va luu vao ArrayList
                Student newStudent = new Student(name, age, gpa);
                studentList.add(newStudent);

        // Buooc 5: Hoi nguoi dung co muon nhap tiep ko
                System.out.println("Ban co muon them sinh vien khac?(y/n):");
                String choice = scanner.nextLine().trim();

                // Neu nguoi dung nhap khac "y"
                // khong phan biet hoa/ thuong thi dung vong lap chinh
                if (!choice.equalsIgnoreCase("y")) {
                    break;
                }
            }
        // Buoc 6: Duyet qua ArrayList va in toan bo danh sach sinh vien ra man hinh
            System.out.println("\nDanh sach sinh vien :");
            for (Student student : studentList) {
                // khi in bien Student, Java tu dong goi ham toString() o file Student.java
                System.out.println(student);
            }
            scanner.close();
        }
    }


}
