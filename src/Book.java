import java.awt.*;

public class Book{
    String title;
    String author;
    double price;
    boolean inStock;
    String genre;
    int pageCount;
    String langauge;
    double rating;
    int publishYear;

    Book(String title, String author, double price, boolean inStock, String genre, int pageCount, String langauge, double rating, int publishYear){
        this.title = title;
        this.author = author;
        this.price = price;
        this.inStock = inStock;
        this.genre = genre;
        this.pageCount = pageCount;
        this.langauge = langauge;
        this.rating = rating;
        this.publishYear = publishYear;
    }
    void printInfo(){
        System.out.println("---Thông tin sách---");
        System.out.println("Name : " + title);
        System.out.println("Author : " + author);
        System.out.println("Price : " + price + "VND");
        System.out.println("In Stock : " + (inStock ? "Yes" : "No"));
        System.out.println("Genre : " + genre);
        System.out.println("Page Count : " + pageCount);
        System.out.println("Language : " + langauge);
        System.out.println("Rate : " + rating + "/5.0");
        System.out.println("Year : " + publishYear);
        System.out.println("--------------------");
    }
    //giam gia theo %
    void applyDiscount(double percent){
        double discount = price * percent;
        price = price - discount;
        System.out.println("Dropped Price " + percent + "% => New Prices " + price + "VND");
    }
    //kiem tra xuat ban <2000
    boolean isClassic(){
        return publishYear < 2000;
    }
    //tom tat
    void printSummary(){
        System.out.println("[" + publishYear + "] \"" + title + "\" - " + author + " | " + price + " VND | " + rating);
    }
    //them danh gia
    void updateRating(double newRating){
        if(newRating < 0 || newRating > 5){
            System.out.println("Invalid Rating!(0-5)");
            return;
        }
        rating = (rating + newRating) /2;
        System.out.printf("Updated : %.2f/5.0%n", rating);
    }
    //main
    public static void main(String[] args){
        Book b1 = new Book("Lập trình C#", "Nguyễn Văn A", 130000, true,
                "Công nghệ", 230, "Tiếng Việt", 4.8, 1999);
        Book b2 = new Book("Tự Kỷ", "Nguyễn Văn B", 250000, true,
                "Tâm lý", 300, "Tiếng Việt", 5.0, 2021);
        //in
        b1.printInfo();
        b2.printInfo();

        //Sale 10%
        System.out.println("\n---Sale 10%---");
        b1.applyDiscount(10);
        b2.applyDiscount(10);

        //Kt book
        System.out.println("\n---Book < 2000---");
        System.out.println(b1.title + ": " + (b1.isClassic() ? "Yes" : "No"));
        System.out.println(b2.title + ": " + (b2.isClassic() ? "Yes" : "No"));

        //Tomtat
        System.out.println("\n---Tóm Tắt---");
        b1.printSummary();
        b2.printSummary();

        //UpdateRating
        System.out.println("\n---Cập Nhật Đánh Giá---");
        b1.updateRating(4.0);
        b2.updateRating(4.5);
    }
}
