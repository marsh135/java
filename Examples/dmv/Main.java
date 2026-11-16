public class Main {
    
    Vehicle[] vehicles = new Vehicle[10];
    public static void main(String[] args) {
        Main main = new Main();
        main.vehicles[0] = new personalVehicle("Toyota", "Camry", "Red", 2020, 20000);
        main.vehicles[1] = new commercialVehicle("Ford", "F-150", "Blue", 2019, 30000);
        main.vehicles[2] = new personalVehicle("Honda", "Civic", "Black", 2021, 22000);
        main.vehicles[3] = new commercialVehicle("Chevrolet", "Silverado", "White", 2018, 35000);
        main.vehicles[4] = new personalVehicle("Tesla", "Model 3", "Silver", 2022, 40000);
        main.vehicles[5] = new commercialVehicle("Ram", "1500", "Gray", 2017, 28000);
        main.vehicles[6] = new personalVehicle("Nissan", "Altima", "Green", 2020, 21000);
        main.vehicles[7] = new commercialVehicle("GMC", "Sierra", "Black", 2019, 32000);
        main.vehicles[8] = new personalVehicle("Subaru", "Outback", "Blue", 2021, 25000);
        main.vehicles[9] = new commercialVehicle("Toyota", "Tundra", "Red", 2018, 29000);

        for(Vehicle v : main.vehicles){
            System.out.println(v.getMake() + " " + v.getModel() + ": $" + v.getPrice());
            if(v instanceof commercialVehicle){
                System.out.println("Tax: $" + ((commercialVehicle)v).calculateTax());
                System.out.println("Registration Fee: $" + ((commercialVehicle)v).calculateRegistrationFee());
            }
            System.out.println();
        }
}

    public Main() {
    }

    public Main(Vehicle[] vehicles) {
        this.vehicles = vehicles;
    }

    public Vehicle[] getVehicles() {
        return vehicles;
    }

    public void setVehicles(Vehicle[] vehicles) {
        this.vehicles = vehicles;
    }
}
