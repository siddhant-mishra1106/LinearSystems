import java.util.Scanner;

class Expression { // 3x 5 7p 2/3p

    Fraction constant;
    String variable;
    
/**
 * Creates a new Expression with a given constant term and variable term.
 * @param constant the numeric (Fraction) constant term in the form of a/b
 * @param variable the variable term, typically in the form "a/bx"
 */
    public Expression(Fraction constant, String variable) {
        this.constant = constant; 
        this.variable = variable;
    }

/**
 * Returns and sets the constant term of this Expression.
 * @return the constant Fraction
 */
    public Fraction getConstant() {
        return constant;
    }
    public void setConstant(Fraction constant) {
        this.constant = constant;
    }

/**
 * Returns and sets the variable term of this Expression.
 * @return the variable String
 */ 
    public String getVariable() {
        return variable;
    }
    public void setVariable(String variable) {
        this.variable = variable;
    }

/**
 * Converts this Expression into a readable algebraic string.
 * Formats the expression as "ax + b" or "ax - b" depending on sign.
 * @return the formatted expression
 */
    public String toString(){
        if(this.constant.num > 0){
            return variable + " + " + constant;
        }
        else{
            return variable + " - " + constant.multiply(new Fraction(-1,1 ));
        }
    }
    public static void testToString(){
        Expression test = new Expression(new Fraction(4,5), "2x");
        System.out.println(test);
    }

/**
 * Parses an algebraic expression string and adds all constants and variable
 * terms into this Expression object. Supports "+" and "-" operations.
 * @param expression an expression such as "3x - 4 + 2x + 7"
 * @return this Expression after combining its like terms "5x + 3"
 */

    Expression combineLikeTerms(String expression){
        Scanner terms = new Scanner(expression);
        String operation = "+";
        while(terms.hasNext()){
            String a = terms.next();
            if(a.contains("x")){ 
                if (operation.equals("+")){
                    addVariable(a);
                }
                else{
                    subtractVariable(a);
                }
            }
            else if(a.equals("+")){
                operation = "+";
            }
            else if(a.equals("-")){
                operation = "-";
            }
            else{
                if (operation.equals("+")){
                    addConstant(a);
                }
                else{
                    subtractConstant(a);
                }
            }
        }
        return this;
    }

    public static void testCombineLikeTerms(String expression){
        Expression zero = new Expression(new Fraction(0, 1), "0x");
        Expression result = zero.combineLikeTerms(expression);
        System.out.println(result);
    }

    /**
 * Adds two Constant Fractions (1/2 + 3/4)
 * @param another a String representing a numeric constant. 
 * @return this Constant after addition (5/4)
 */
    public Expression addConstant(String another){
        Fraction a = Fraction.valueOf(another);
        this.constant = this.constant.add(a);
        return this;
    }
    public static void testAddConstant(Fraction one, Fraction two){
        System.out.println(one.add(two));
    }

        /**
 * Adds two Constant Fractions (1/2 - 3/4)
 * @param another a String representing a numeric constant. 
 * @return this Constant after subtraction (-1/4)
 */
    public Expression subtractConstant(String another){
        Fraction a = Fraction.valueOf(another);
        this.constant = this.constant.subtract(a);
        return this;
    }
    public static void testSubtractConstant(Fraction one, Fraction two){
        System.out.println(one.subtract(two));
    }

    /**
 * Combines two Variable String (2x + 3x)
 * @param another a String representing a numeric constant.
 * @return this Variable after addition (5x)
 */

    public Expression addVariable(String another){
        Fraction variable1;
        Fraction variable2;
        if(this.variable.equals( "x")){
            variable1 = new Fraction(1.0);
        }
        else{
            variable1 = Fraction.valueOf(this.variable.substring(0, this.variable.indexOf("x")));
        }

        if(another.equals("x")){
            variable2 = new Fraction(1.0);
        }
        else {
            variable2 = Fraction.valueOf(another.substring(0, another.indexOf("x")));
        }

        variable1 = variable1.add(variable2);
        this.variable = variable1.toString() + "x";
        return this;
    }
    public static void testAddVariable(String one, String two){
        System.out.println(Fraction.valueOf(one.substring(0,one.indexOf("x"))).add(Fraction.valueOf(two.substring(0,two.indexOf("x")))));
    }
    /**
 * Combines two Variable String (2x - 3x)
 * @param another a String representing a numeric constant.
 * @return this Variable after addition (-1x)
 */
    public Expression subtractVariable(String another){
        Fraction variable1;
        Fraction variable2;
        if(this.variable.equals( "x")){
            variable1 = new Fraction(1.0);
        }
        else{
            variable1 = Fraction.valueOf(this.variable.substring(0, this.variable.indexOf("x")));
        }

        if(another.equals("x")){
            variable2 = new Fraction(1.0);
        }
        else {
            variable2 = Fraction.valueOf(another.substring(0, another.indexOf("x")));
        }

        variable1 = variable1.subtract(variable2);
        this.variable = variable1.toString() + "x";
        return this;
    }
    public static void testSubtractVariable(String one, String two){
        System.out.println(Fraction.valueOf(one.substring(0,one.indexOf("x"))).subtract(Fraction.valueOf(two.substring(0,two.indexOf("x")))));
    }

/**
 * Simplifies an equation by moving all of the terms into one side
 * @param another the Right side Expression to subtract from left side Expression (4x + 5 = 2x + 9)
 * @return a new Expression representing the simplified result (2x - 4)
 */
    Expression simplify(Expression another){
        Fraction finalConstant;
        String finalVariable;
        Fraction finalCoefficient;

        finalConstant = another.constant.subtract(this.constant);

        finalCoefficient = Fraction.valueOf(this.variable.substring(0,this.variable.indexOf("x"))).subtract(Fraction.valueOf(another.variable.substring(0,another.variable.indexOf("x"))));
        finalVariable = finalCoefficient.toString() + "x";
        return new Expression(finalConstant, finalVariable);
    }
    public static void testSimplify(Expression one, Expression two){
        System.out.println(one.simplify(two));
    }

    /**
 * Solves a simplified Expression of the form ax +/- b by moving all known values to one side.
 * @param another the simplified Expression containing "ax +/- b"
 * @return a Fraction representing the value of x (+/- b/a)
 */
    static Fraction finalAnswer(Expression another){
        Fraction coEfficient;
        Fraction Answer;

        coEfficient = Fraction.valueOf(another.variable.substring(0, another.variable.indexOf("x")));

        Answer = another.constant.divide(coEfficient);

        return Answer;
    }
    public static void testFinalAnswer(Expression one){
        System.out.println(finalAnswer(one));
    }
    /**
 * Solves a linear equation given as a string.
 * The equation is split at "=", both sides are simplified and solved for x
 * @param equation a string equation such as "2x + 5 = 11"
 * @return a formatted string containing the solution, e.g. "x = 3"
 */
    public static String calculate(String equation){
        String expression1 = equation.substring(0, equation.indexOf("="));
        String expression2 = equation.substring(equation.indexOf("=") + 1);
        Expression first = new Expression(Fraction.valueOf("0/1"), "0x");
        Expression second = new Expression(Fraction.valueOf("0/1"), "0x");
        Expression simplified = new Expression(Fraction.valueOf("0/1"), "0x");

        first = first.combineLikeTerms(expression1);
        second = second.combineLikeTerms(expression2);
        simplified = first.simplify(second);

        return "x = " + finalAnswer(simplified);
    }
    public static void testCalculate(String equation){
        System.out.println(calculate(equation));
    }
}

