import java.util.Scanner;

class Quiz{
    /**
 * Generates a random Fraction with a numerator between -9 and -1 or 1 and 10,
 * and a denominator between 1 and 10.
 *
 * @return a randomly generated Fraction object with a non-zero numerator and non-zero denominator
 */
    public static Fraction randomFractionValue(){
    double choosingPositiveOrNegative = Math.random();
    Fraction Number;
    if(choosingPositiveOrNegative > 0.5){
        Number = new Fraction((int)(Math.random() * 10) + 1, (int)(Math.random() * 10) + 1);
    }
    else{
        Number = new Fraction(((int)(Math.random() * 10)) - 10, (int)(Math.random() * 10) + 1);
    }
    return Number;
    }
    public static void testRandomFractionValue(){
        System.out.println(randomFractionValue());
    }
    /**
 * Generates a random Fraction with a numerator between -9 and -1 or 1 and 10,
 * and a denominator of 1.
 *
 * @return a randomly generated Fraction object with a non-zero numerator and on as the denominator
 */
    public static Fraction randomWholeValue(){
    double choosingPositiveOrNegative = Math.random();
    Fraction Number;
    if(choosingPositiveOrNegative > 0.5){
        Number = new Fraction((int)(Math.random() * 10) + 1, 1);
    }
    else{
        Number = new Fraction(((int)(Math.random() * 10)) - 10, 1);
    }
    return Number;
    }
    public static void testRandomWholeValue(){
        System.out.println(randomWholeValue());
    }

    /**
 * Generates and displays an easy linear equation (Format: ax = b)
 * 
 * @return The equation (eg. 3x = 15)
 */
    public static String generateEasyQuestion(){
        Scanner input = new Scanner(System.in);
        Fraction coEfficient = randomWholeValue();
        Fraction constantInt = randomWholeValue();

        String variableString = coEfficient.toString() + "x";
        String equation = variableString + " = " + constantInt.toString();
        return equation;
    }
    public static void testGenerateEasyQuestion(){
        System.out.println(generateEasyQuestion());
    }
    /**
 * Generates and displays an medium linear equation (Format: a/bx = c/d)
 * 
 * @return The equation (eg. 1/2x = 4/7)
 */
    public static String generateMediumQuestion(){
        Scanner input = new Scanner(System.in);
        Fraction coEfficient = randomFractionValue();
        Fraction constantInt = randomFractionValue();

        String variableString = coEfficient.toString() + "x";
        String equation = variableString + " = " + constantInt.toString();
        return equation;
    }
    public static void testGenerateMediumQuestion(){
        System.out.println(generateMediumQuestion());
    }
    /**
 * Generates and displays an hard linear equation, in the format of "a/bx + c/d = y/z"
 * 
 * @return The equation (eg. 2/3x - 1/4 = 3/5)
 */
    public static String generateHardQuestion(){
        Scanner input = new Scanner(System.in);
        Fraction coEfficient = randomFractionValue();
        Fraction constantFrac1 = randomFractionValue();
        Fraction constantFrac2 = randomFractionValue();
        
        String variableString = coEfficient.toString() + "x";
        Expression leftSide = new Expression(constantFrac1, variableString);

        String equation = leftSide.toString() + " = " + constantFrac2.toString();
        return equation;
    }
    public static void testGenerateHardQuestion(){
        System.out.println(generateHardQuestion());
    }
    /**
 * Analyzes and solves an equation, and uses the
 * 
 * @param equation represents the randomly generated equation
 * @return "Correct" if the user's answer is right, otherwise "Incorrect"
 */
    public static String checker(String equation){
        System.out.println(equation);
        Expression zero = new Expression(Fraction.valueOf("0/1"), "0x");
        String answer = zero.calculate(equation);
        Scanner input = new Scanner(System.in);
        String attempt = input.nextLine();

        if (attempt.equals(answer)){
            return "Correct";
        }
        else {
            return "Incorrect";
        }
    }
    public static void testChecker(String equation){
        System.out.println(checker(equation));
    }
}
