package Session10_ex2;

public class Ex2Book {
    // khai bao cac thuoc tinh cua sach
   private String title;
   private String author;
   private int year;
   // tao contructor( ham khoi tao) de gan du lieu khi tao sach moi
   public Ex2Book(String title, String author, int year) {
       this.title = title;
       this.author = author;
       this.year = year;
   }
   // ham getter de lay ten sach ra khi can
   public String getTitle() {
       return title;
   }
   // ghi de ham toString()
    @Override
    public String toString() {
        return ("Ten sach:"+title+",Ten tac gia:"+author+",Nam xua ban:"+year);
    }
}
