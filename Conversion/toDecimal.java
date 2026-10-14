package Conversion;

public class toDecimal {    
    public static int result(String num, int base){    
        String digits = "0123456789ABCDEF";
        int total = 0;   
        num = num.toUpperCase();
        for(int position = 0; position<num.length(); position++){
            char digit = num.charAt(position);
            int value = digits.indexOf(digit);

            if (value < 0 || value >= base) {
                throw new IllegalArgumentException(
                    "Invalid digit '" + digit + "' for base " + base
                );
            }
            total = total * base + value;
        }
        return total;
    }
}