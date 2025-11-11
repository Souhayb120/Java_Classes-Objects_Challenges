public class Circle {
    double raduice ;

    public Circle(double raduice){
        this.raduice = raduice;
    }

    double GetArea(){
        double p = 3.14;
        double r = raduice * raduice;
        double Area = p * r;
        return Area;
    }
    double getCircumference(){
        double p = 3.14;
        double r = raduice;
        double CircumFerence = 2 * (p * r);
        return CircumFerence;
    }

    void DisplayMesuers(){
        System.out.println("Area est : "  + GetArea() + " et Circumference est : " + getCircumference());
    }
}
