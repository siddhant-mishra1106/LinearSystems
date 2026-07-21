import java.util.Scanner;

class StartPage {
    public static void main(String[] args) {
        while (true){ 
            Scanner input = new Scanner(System.in);
            System.out.println("Pick an Option between 1, 2, and 3:\n 1. Quiz\n 2. Calculator\n 3. Exit");
            int chosenOption = input.nextInt();

            Expression zero = new Expression( Fraction.valueOf("0/1"), "0x");

            if(chosenOption == 1){
                System.out.println("Pick an Option between 1, 2, and 3:\n 1. Easy\n 2. Medium\n 3. Hard");
                int difficulty = input.nextInt();
                if(difficulty == 1){
                    String attempt = input.nextLine();
                    while(! attempt.equals( "EXIT")){
                        System.out.println(Quiz.checker(Quiz.generateEasyQuestion()));
                        System.out.println("Answer yes for another question or EXIT to leave");
                        attempt = input.nextLine();
                    }
                }
                else if(difficulty == 2){
                    String attempt = input.nextLine();
                    while(! attempt.equals( "EXIT")){
                        System.out.println(Quiz.checker(Quiz.generateMediumQuestion()));
                        System.out.println("Answer yes for another question or EXIT to leave");
                        attempt = input.nextLine();
                    }
                }
                else if(difficulty == 3){
                    String attempt = input.nextLine();
                    while(! attempt.equals( "EXIT")){
                        System.out.println(Quiz.checker(Quiz.generateHardQuestion()));
                        System.out.println("Answer yes for another question or EXIT to leave");
                        attempt = input.nextLine();
                    }
                }
            }
            else if (chosenOption == 2){
                input = new Scanner(System.in);
                System.out.println("Enter a linear equation or EXIT to leave");
                String equation = input.nextLine();
                while(! equation.equals( "EXIT")){
                    System.out.println(zero.calculate(equation));
                    System.out.println("Enter another linear equation or EXIT to leave");
                    equation = input.nextLine();
                }
            }
            else{
                System.out.println("Thank You.");
                break;
            }
        }
    }
}
