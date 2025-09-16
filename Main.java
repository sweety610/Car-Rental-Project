import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Car {

    private String carId;
    private String brand;
    private String model;
    private double basePricePerDay;
    private boolean isAvailable;

    public Car(String carId , String brand, String model, double basePricePerDay){
        this.carId=carId;
        this.brand=brand;
        this.model=model;
        this.basePricePerDay=basePricePerDay;
        this.isAvailable=true;
    }

    public String getcarId(){
        return carId;
    }

    public String getbrand(){
        return brand;
    }
    public String getmodel(){
        return model;
    }
    public double calculatePrice(int rentalDays){
        return basePricePerDay*rentalDays;
    }
    public boolean isAvailable(){
        return isAvailable;
    }
    public void rent(){
        isAvailable=false; // jodi kau car rent kore thake tahole sei car ta isAvailable = false hoy jabe;
    }
    public void returnCar(){
        isAvailable=true; // jodi kau car return kore tahole se car ta available true hoy jabe
    }
}

class Customer {
    private String customerId;
    private String name;

    public Customer(String customerId, String name){
        this.customerId=customerId;
        this.name=name;
    }

    public String getCustomerId(){
        return customerId;
    }
    public String getName(){
        return name;
    }
}

class Rental{
    private Car car;
    private Customer customer;
    private int days;

    public Rental(Car car, Customer customer, int days){
        this.car=car;
        this.customer=customer;
        this.days=days;
    }
    public Car getCar(){
        return car;
    }
    public Customer getCustomer(){
        return customer;
    }

    public int getDays(){
        return days;
    }
  }


 class CarRentalSystem{  
    private List<Car>cars; //cars → Car class-এর সাথে linked (কারণ list-এর ভেতরে Car object রাখা হবে)
    private List<Customer>customers; //customers → Customer class-এর সাথে linked
    private List<Rental>rentals; //প্রতিটা Rental object এর ভেতরে একটা Car আর একটা Customer এর reference থাকবে।
                                  //আর Rental class → Car এবং Customer এর সাথে linked

    public CarRentalSystem(){
        cars=new ArrayList<>();
        customers=new ArrayList<>();
        rentals=new ArrayList<>();
    }
    
    public void addCar(Car car) {
        cars.add(car);
    }
    public void addCustomer(Customer customer){
        customers.add(customer);
    }
    public void rentCar(Car car, Customer customer, int days){
        if(car.isAvailable())//jodi isAvailable method true return kore tahole amara rent method a jabe ebong rent method  sei avaialbe car kay false kore dabe karonn car ta ake ekhon amara rent kore niay chi
        {
            car.rent();
            rentals.add(new Rental(car, customer, days));
        }
        else{
            System.out.println("Car is not available for rent.");
        }
    }

    public void returnCar(Car car){
        Rental rentalToRemove=null;
        for(Rental rental : rentals){
            if( rental.getCar()==car ){
                rentalToRemove=rental;
                break;
            }
        }
        if(rentalToRemove !=null){
             car.returnCar();
            rentals.remove(rentalToRemove);
            System.out.println("Car return successfully.");
        }
        else{
            System.out.println("Car was not return");
        }
    }
     
    public void menu(){
        Scanner sc=new Scanner(System.in);

        while(true){
            System.out.println("==== Car Rental System =====");
            System.out.println("1. Rent a car");
            System.out.println("2. Return a car");
            System.err.println("3.Exit");
            System.out.println("Enter your choice: ");

            int choice=sc.nextInt();
            sc.nextLine();

            if(choice==1){
                System.out.println("\n==Rent a Car==\n");
                System.out.print("Enter your name: ");
                String customerName=sc.nextLine();

                System.out.print("\nAvailable Cars:");
                for(Car car : cars ){
                    if(car.isAvailable()){
                        System.out.println(car.getcarId()+" - "+car.getbrand()+" - "+car.getmodel());
                    }
                }
                System.err.print("\nEnter the car ID you want to rent: ");
                String carId=sc.nextLine();

                System.out.println("Enetr the number of days for rental: ");
                int rentalDays=sc.nextInt();
                sc.nextLine();

                Customer newCustomer= new Customer("CUS" +(customers.size()+1),customerName );
                addCustomer(newCustomer);

                Car selectedCar=null;
                for(Car car : cars)
                {
                    if(car.getcarId().equals(carId) && car.isAvailable()){
                        selectedCar=car;
                        break;
                    }
                }

                if(selectedCar !=null){
                    double totalprice=selectedCar.calculatePrice(rentalDays);
                    System.out.println("\n=== Rental Information ===\n");
                    System.out.println("Customer ID: "+newCustomer.getCustomerId());
                    System.out.println("Customer Name: "+newCustomer.getName());
                    System.out.println("Car: "+selectedCar.getbrand()+" "+selectedCar.getmodel());
                    System.out.println("Rental Days: "+rentalDays);
                    System.out.printf("Total Price: $%.2f%n", totalprice);

                    System.err.print("\nConfirm rental (Y/N): ");
                    String confirm=sc.nextLine();

                    if(confirm.equalsIgnoreCase("Y")){
                        rentCar(selectedCar, newCustomer, rentalDays);
                        System.out.println("\n Car rented successsfully. ");
                    }
                    else{
                        System.out.println("\nRental canceled. ");
                    }
                }
                else{
                    System.out.println("\nInvalid car selection or car not available for rent.");
                }
            }
            else if (choice==2){
                System.out.println("\n===Return a Car===\n");
                System.out.println("Enter the car ID you want to return: ");
                String carId=sc.nextLine();

                Car carToReturn=null;
                for(Car car:cars){
                    if(car.getcarId().equals(carId) && !car.isAvailable()){
                        carToReturn=car;
                        break;
                    }
                }

                if(carToReturn !=null){
                    Customer customer=null;
                    for(Rental rental : rentals) {
                        if(rental.getCar()==carToReturn) {
                            customer = rental.getCustomer();
                            break;
                        }
                    }

                    if(customer !=null){
                        returnCar(carToReturn);
                        System.out.println("Car returned successfully by  "+ customer.getName());
                    }
                    else{
                        System.out.println("Car was not return or rental information is missing. ");
                    }
                }else{
                    System.out.println("Inval;id car ID or car is not rented");
                }
            }else if(choice==3){
                break;
            }else{
                System.out.println("Invalid choice . pleasen enter a valid option.");
            }

        }
        System.out.println("Thank You forusing the car Rental System!");
    }

}

public class Main{
    public static void main(String[] args) {
        CarRentalSystem rentalSystem= new CarRentalSystem();

        Car car1=new Car("C001", "Toyota", "Camry", 60.0);
        Car car2=new Car("C002", "Honda", "Accord", 70.0);
        Car car3=new Car("C003", "Mahindra", "Thar", 150.0);

        rentalSystem.addCar(car1);
        rentalSystem.addCar(car2);
        rentalSystem.addCar(car3);

        rentalSystem.menu();
    }
}
