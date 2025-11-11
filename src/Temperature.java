public class Temperature {
    double celsius;

    public Temperature(double celsius){
        this.celsius = celsius;
    }

    double toFahrenheit(){
        double toFahrenheit = 32 + (celsius * 9/5);
        return  toFahrenheit;
    }

   void display(){
       System.out.println("celsuse to fagranheit is : " + toFahrenheit());
   }
}
