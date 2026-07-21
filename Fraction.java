class Fraction {

    // encapsulation means to keep the attributes
    // only visible to the class

    int num; // only visible to the class
    int den;

    Fraction(int num, int den) {
        if (den == 0){
            throw new ArithmeticException("Denominator cannot be 0");
        }
        this.num = num / gcd(num, den);
        this.den = den / gcd(num, den);

        if(num * den < 0){
            this.num = -1 * Math.abs(this.num);
            this.den = Math.abs(this.den);
        }
        else{
            this.num = Math.abs(this.num);
            this.den = Math.abs(this.den);
        }
    }

    Fraction(String fracString){
        this.num = Fraction.valueOf(fracString).num;
        this.den = Fraction.valueOf(fracString).den;
    }

    Fraction (double decimal){
        String countingDecimals = String.valueOf(decimal);
        countingDecimals = countingDecimals.substring(countingDecimals.indexOf(".") + 1);
        int exponents = countingDecimals.length();
        double Numerator = decimal * Math.pow(10, exponents);
        this.num = new Fraction( (int)Numerator, (int)Math.pow(10, exponents)).num;
        this.den = new Fraction( (int)Numerator, (int)Math.pow(10, exponents)).den;
    }

// getter for private values
    int getNum(){
        return num;
    }
    int getDen(){
        return den;
    }
    
// setter sets the value of an attribute
    void setNum(int num){
        this.num = num;
    }
    void setDen(int den){
        this.den = den;
    }

    public String toString(){
        if(den == 1){
            return String.format("%d", num);
        }
        else{
        return String.format("%d/%d", num, den);
        }
    }
    

    static int gcd(int a, int b) throws IllegalArgumentException{
        if (a == 0 && b == 0){
            throw new IllegalArgumentException("Both cannot be zero");
        }
        else if (a == 0){
            return Math.abs(b);
        }
        else if (b == 0){
            return Math.abs(a);
        }
        int d = Math.min(Math.abs(a), Math.abs(b));
        // while (it isn't a factor of both)}
        while (! (a % d == 0 && b % d == 0)){
            d -= 1;
        }
        return d;
            // sutract 1
    }

    //arithmetics
    Fraction add(Fraction another){
        return new Fraction(this.num * another.den + this.den * another.num, den * another.den);
    }

    Fraction subtract(Fraction another){
        return add(new Fraction(-1 * another.num, another.den));
    }

    Fraction multiply(Fraction another){
        return new Fraction(num * another.num, den * another.den);
    }

    Fraction divide(Fraction another){
        return new Fraction(num * another.den, den * another.num);
    }

    Fraction reciprocal(){
        return new Fraction(den, num);
    }

    //formatting fractions
    static String wholeRegex(){
        return "[\\+\\-]*\\d+";
    }

    static String properFractionRegex(){
        return wholeRegex() + "/" + wholeRegex();
    }

    static String mixedFractionRegex(){
        return wholeRegex() + " " + properFractionRegex();
    }

    static String fractionRegex(){
        return String.format("((%s)|(%s)|(%s))", mixedFractionRegex(), properFractionRegex(), wholeRegex());  
    }

    static Fraction valueOf(String fracString){

        int i = 0;
        int j = 0;
        if (! fracString.contains("/")){
            i = Integer.valueOf(fracString);
            j = 1;
        }
        else{
        j = Integer.valueOf(fracString.substring(fracString.indexOf("/") + 1, fracString.length()));
        i = Integer.valueOf(fracString.substring(0,fracString.indexOf("/")));
        }
        // assume fracString can be made into a fraction
        // assume fracString looks like number/number
        return new Fraction(i, j);
    }

    // declare method throws an exception

    // using a method in your main program and you don't want your
    // program to crash put the code in a try catch
    public static void main(String[] args) {
        Fraction f = Fraction.valueOf("2/3");
        System.out.println(new Fraction((double)2/4));
        System.out.println(gcd(6, 9));

    }
}

// adding fractions
// 2 x + 7 = 6 x = 5
// 2x + 7 = 6x + 5
// 2/3x + 4/5 = 3/2x + 34/11
// 2/3x = 4/5x
// 2/3x = 6
// 7 + 4/3x = 9
// subtract
// multiply
// divide
