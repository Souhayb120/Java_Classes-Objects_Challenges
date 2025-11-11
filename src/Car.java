public class Car {
    String brand ;
    String model;
    int year;

    public  Car(){

    }

    public Car(String brand , String model , int year){
        this.brand = brand;
        this.model = model;
        this.year = year;
    }

void DisplayCar(){
    System.out.println(brand + " " + model + " " + year);
}
}
