//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

Student student1 = new Student("souhayb",23,12);
student1.DisplayInfo();

        Product product1 = new Product(123,"airPods",120);
        product1.DisplayProduct();

        Rectangle r = new Rectangle(12,123);
        r.Display();

        BankAccount b = new BankAccount("2",120);
        b.withdraw(20);

        Car car = new Car("wmw","kawazaki",2004);
        car.DisplayCar();

        Circle circle = new Circle(12);
        circle.DisplayMesuers();

        Movie m = new Movie("prince of persia" , 9);
        m.displayRating();

        Employee em = new Employee("souhayb" , 12000);
        em.DisplaySalary();

        Book book = new Book("eat that frog" , "james bones" , 120);
        book.displayBooks();
        Book book2 = new Book("one million" , "carlos dany" , 120);
        book2.displayBooks();

        Book book3 = new Book("effortless english" , "robin hood" , 120);
        book3.displayBooks();

        Temperature t = new Temperature(20);
        t.display();


    }
}