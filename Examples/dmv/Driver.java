public class Driver {
    private String fName, lName, street, city, state, eyeColor, hairColor, restrictions, endorsements;
    private int zip, month, day, year, expYear, feet, inches, weight, idpt1, idpt2, idpt3;

    public Driver(String fName, String lName, String street, String city, String state, int zip, int month, int day, int year, int expYear, String eyeColor, String hairColor, int feet, int inches, int weight, String restrictions, String endorsements)
    {
        this.fName = fName;
        this.lName = lName;
        this.street = street;
        this.city = city;
        this.state = state;
        this.zip = zip;
        this.month = month;
        this.day = day;
        this.year = year;
        this.expYear = expYear;
        this.eyeColor = eyeColor;
        this.hairColor = hairColor;
        this.feet = feet;
        this.inches = inches;
        this.weight = weight;
        this.restrictions = restrictions;
        this.endorsements = endorsements;
    }

    public String getfName() {
        return fName;
    }

    public void setfName(String fName) {
        this.fName = fName;
    }

    public String getlName() {
        return lName;
    }

    public void setlName(String lName) {
        this.lName = lName;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getEyeColor() {
        return eyeColor;
    }

    public void setEyeColor(String eyeColor) {
        this.eyeColor = eyeColor;
    }

    public String getHairColor() {
        return hairColor;
    }

    public void setHairColor(String hairColor) {
        this.hairColor = hairColor;
    }

    public String getRestrictions() {
        return restrictions;
    }

    public void setRestrictions(String restrictions) {
        this.restrictions = restrictions;
    }

    public String getEndorsements() {
        return endorsements;
    }

    public void setEndorsements(String endorsements) {
        this.endorsements = endorsements;
    }

    public int getZip() {
        return zip;
    }

    public void setZip(int zip) {
        this.zip = zip;
    }

    public int getMonth() {
        return month;
    }

    public void setMonth(int month) {
        this.month = month;
    }

    public int getDay() {
        return day;
    }

    public void setDay(int day) {
        this.day = day;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public int getExpYear() {
        return expYear;
    }

    public void setExpYear(int expYear) {
        this.expYear = expYear;
    }

    public int getFeet() {
        return feet;
    }

    public void setFeet(int feet) {
        this.feet = feet;
    }

    public int getInches() {
        return inches;
    }

    public void setInches(int inches) {
        this.inches = inches;
    }

    public int getWeight() {
        return weight;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }

    public int getIdpt1() {
        return idpt1;
    }

    public void setIdpt1(int idpt1) {
        this.idpt1 = idpt1;
    }

    public int getIdpt2() {
        return idpt2;
    }

    public void setIdpt2(int idpt2) {
        this.idpt2 = idpt2;
    }

    public int getIdpt3() {
        return idpt3;
    }

    public void setIdpt3(int idpt3) {
        this.idpt3 = idpt3;
    }
    

}