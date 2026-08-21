public class commercialVehicle extends Vehicle {
    
    private String make, model, color, licencePlate;
    private int year;
    private double price;
    private static int count = 0;
    private int id;
    

    public commercialVehicle(String make, String model, String color, int year, double price)
    {
        super(make, model, color, year, price);
        this.id = count;
        this.licencePlate = makeLicencePlate(); 
    }


    public String makeLicencePlate(){
        String plate= "";
        for(int i = 0; i<6; i++){
            int num = (int)(Math.random()*10);
            char letter = (char)(Math.random()*26 + 'A');
            if(Math.random() < 0.5){
                plate += num;
            }
            else{
                plate += letter;
            }
        }
        
        return plate;
    }

    public String getLicencePlate(){
        return licencePlate;
    }
    public void setLicencePlate(String licencePlate){
        this.licencePlate = licencePlate;
    }

    @Override
    public double calculateTax() {
        return getPrice() * 0.15;
    }

    @Override
    public double calculateRegistrationFee() {
        return getPrice() * 0.05; //registration fee is 5% of the price
    }

}



