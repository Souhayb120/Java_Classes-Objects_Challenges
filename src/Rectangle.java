public class Rectangle {
    int length;
    int width;

    public Rectangle(int length , int width){
        this.length = length;
        this.width = width;
    }

    int CalculateArea(){
        int area = length * width;
        return area;
    }

    void Display(){
        System.out.println("Width is : " + width);
        System.out.println("length is : " + length);
        System.out.println("Area of Rectangel is : " + CalculateArea());
    }
}
