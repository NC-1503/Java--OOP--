public class Rectangle {
    double width;
    double height;

    Rectangle(double width, double height){
        this.width = width;
        this.height = height;
    }
    //Dt
    double area(){
        return width*height;
    }
    //Cv
    double perimeter(){
        return 2 * (width + height);
    }
    //Ktr Hv
    boolean isSquare(){
        return width == height;
    }
    //main
    public static void main(String[] args){
        Rectangle[] rects = {
                new Rectangle(4.0,4.0),
                new Rectangle(7.0,4.0),
        };
        for (int i = 0; i < rects.length; i++){
            System.out.println("---Hình " + (i+1) + "---");
            System.out.println("Chiều rông : " + rects[i].width);
            System.out.println("Chiều cao : " + rects[i].height);
            System.out.println("Diện tích : " + rects[i].area());
            System.out.println("Chu vi : " + rects[i].perimeter());
            System.out.println("Hình dạng : " + (rects[i].isSquare() ? "Hình vuông" : "Hình chữ nhật"));
            System.out.println();
        }
    }
}

