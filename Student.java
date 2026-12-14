package Session10_ex1;

public class Student {
    // buoc 1:Khai bao cac thuoc tinh cua 1 sinh vien
    private String name;
    private int age;
    private double gpa;

    // buoc 2: tao Contructor ( ham khoi tao ) de gan gia tri khi tao sinh vien moi
    public Student(String name, int age, double gpa) {
        this.name = name;
        this.age = age;
        this.gpa = gpa;
    }
    // buoc 3: ghi de phuong thuc toString() de dinh dang chu khi in doi tuong ra man hinh


    @Override
    public String toString() {
        return ("Ten:"+name+",Tuoi:"+age+",Diem trung binh:"+gpa);
    }
}
