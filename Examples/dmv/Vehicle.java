public class Vehicle {
    private String make, model, color;;
    private int year;
    private double price;
    private static int count = 0;
    private int id;

    public Vehicle(String make, String model, String color, int year, double price)
    {
        this.make = make;
        this.model = model;
        this.color = color;
        this.year = year;
        this.price = price;
        count++;
        this.id = count;
    }

    public String getMake(){
        return make;
    }
    public void setMake(String make){
        this.make = make;
    }

    public String getModel(){
        return model;
    }
    public void setModel(String model){
        this.model = model;
    }

    public String getColor(){
        return color;
    }
    public void setColor(String color){
        this.color = color; 
    }

    public int getYear(){
        return year;
    }
    public void setYear(int year){
        this.year = year;
    }
    public double getPrice(){
        return price;
    }
    public void setPrice(double price){
        this.price = price;
    }

    public int getId(){
        return id;
    }

    public void setId(int id){
        this.id = id;
    }

    public static int getCount(){
        return count;
    }

    public double calculateTax(){
        return price * 0.07;
    }
    public double calculateRegistrationFee(){
        return 100 + (year - 2000) * 10; //registration fee is $100 plus $10 for each year after 2000
    }

}
