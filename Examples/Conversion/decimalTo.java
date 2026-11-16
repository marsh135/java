package Conversion;

public class decimalTo {
     public static String result(int num, int base){
        
        String digits = "0123456789ABCDEF";
        String answer = "";
        String reversed = "";
        if(num == 0){
            return "0";
        }
        while(num >0){
            int remainder = num % base;
            answer += digits.charAt(remainder);
            num = num /base;
        }
        
        for(int i = answer.length()-1; i>=0; i--){
            reversed += answer.charAt(i);
        }
        return reversed;

    }
}
