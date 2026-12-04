public class coins {

        private int q, d, n, p;

        public int quarters(int change){
            this.q = change/25;
            return change%25;
        }
        public int dimes(int change){
            this.d = change/10;
            return change%10;
        }
        public int nickels(int change){
            this.n = change/5;
            return change%5;
        }
        public int pennies(int change){
            this.p = change;
            return 0;
        }

        public void calculate(int change){
            change = quarters(change);
            change = dimes(change);
            change = nickels(change);
            pennies(change);

        }
    public String toString() {
        return "Quarters: " + q +
                "\nDimes: " + d +
                "\nNickels: " + n +
                "\nPennies: " + p;
    }



}
