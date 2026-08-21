public class slides {
    @SuppressWarnings("unused")
    public static void main(String[] args) {

       int x = 5;           //is a literaal
       int y =  10;         //is a literal

       int sum =  x+y;      // is NOT a literal, it is an expression
    
       String myString = "This is a string literal";  //is a literal

       String esc1 =  "This is a string literal with an escape character \" ";  
       //escape character is used to include a double quote in the string  
       String esc2 =  "This is a string literal with an escape character \\ ";  
       //escape character is used to include a backslash in the string
       String esc3 =  "This is a string literal with an escape character \n ";  
       // escape character is used to include a new line in the string

       

       System.out.println(esc1);
       
    }
}

