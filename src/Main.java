import java.util.InputMismatchException;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        Scanner input = new Scanner(System.in);

        // 1. Write a Java program to print the sum (addition), multiply, subtract, divide and remainder of two numbers , takes two numbers as input
        System.out.println("Q 1:");

        try{

            System.out.println("Please Enter the First Number:");
            int firstNumber = input.nextInt();
            System.out.println("Please Enter the Second Number:");
            int secondNumber = input.nextInt();

            System.out.println(firstNumber+" + "+secondNumber+" = "+ (firstNumber+secondNumber));
            System.out.println(firstNumber+" - "+secondNumber+" = "+ (firstNumber-secondNumber));
            System.out.println(firstNumber+" X "+secondNumber+" = "+ (firstNumber*secondNumber));
            System.out.println(firstNumber+" / "+secondNumber+" = "+ (firstNumber/secondNumber));
            System.out.println(firstNumber+" mod "+secondNumber+" = "+ (firstNumber%secondNumber));


        }catch (InputMismatchException e){
            System.out.println(e.getMessage());
        }catch (ArithmeticException e){
            System.out.println(e.getMessage());
        }catch (Exception e ){
            System.out.println(e.getMessage());
        }


        //2. Write a Java program that takes a number as input and prints its multiplication table up to 10.
        System.out.println("Q 2:");

        try{

            System.out.println("Please Enter a Number to prints its multiplication table:");
            int multiNumber = input.nextInt();

            for(int i = 1;i<=10;i++){
                System.out.println(multiNumber+" X "+i+" = "+ (multiNumber*i));
            }

        }catch (InputMismatchException e){
            System.out.println(e.getMessage());
        }catch (ArithmeticException e){
            System.out.println(e.getMessage());
        } catch (Exception e){
            System.out.println(e.getMessage());
        }


        // 3. Write a Java program to print the area and perimeter of a circle.
        System.out.println("Q 3:");

        try{

            System.out.println("please Enter The Radius:");
            double radius = input.nextDouble();
            double thePI = 3.14;
            System.out.println("Perimeter is: "+ (2 * thePI * radius ));
            System.out.println("Area is: "+(thePI *(radius*radius)) );

        }catch (InputMismatchException e){
            System.out.println(e.getMessage());
        }catch (ArithmeticException e){
            System.out.println(e.getMessage());
        } catch (Exception e){
            System.out.println(e.getMessage());
        }


        // 4. Java program to find out the average of a set of integers
        System.out.println("Q 4:");

        try {

            System.out.println("Please Enter the count of Number:");
            int countNumber = input.nextInt();
            checkInputNotZero(countNumber);

            double average  = 0;
            for(int i =1;i<= countNumber;i++){
                System.out.println("Please Enter a Number:");
                int numbers = input.nextInt();
                average = average + numbers;
            }

            System.out.println("the Average is: "+(average/countNumber));

        }catch (InputMismatchException e){
            System.out.println(e.getMessage());
        }catch (ArithmeticException e){
            System.out.println(e.getMessage());
        } catch (Exception e){
            System.out.println(e.getMessage());
        }



        // 5. Write a Java program that accepts three integers as input, adds the first two integers together, and then determines whether the sum is equal to the third integer.
        System.out.println("Q 5:");

        try{

            System.out.println("Please Enter the First Number:");
            int number1 = input.nextInt();
            System.out.println("Please Enter the Second Number:");
            int number2 = input.nextInt();
            System.out.println("Please Enter the Third Number:");
            int number3 = input.nextInt();

            int sumOfTow = number1 + number2;
            boolean equal = (sumOfTow == number3);
            if (equal){
                System.out.println("the result is: "+ equal);
            }else{
                System.out.println("the result is: "+equal);
            }


        }catch (InputMismatchException e){
            System.out.println(e.getMessage());
        }catch (ArithmeticException e){
            System.out.println(e.getMessage());
        } catch (Exception e){
            System.out.println(e.getMessage());
        }



        // 6. Write a Java program to reverse a word.
        System.out.println("Q 6:");

        try {

            System.out.println("Please Enter a Word:");
            String word = input.nextLine();
            System.out.print("the Reverse Word: ");

            for(int i = word.length()-1;i>=0;i--){
                System.out.print(word.charAt(i));
            }

        }catch (InputMismatchException e){
            System.out.println(e.getMessage());
        }catch (StringIndexOutOfBoundsException e){
            System.out.println(e.getMessage());
        } catch (Exception e){
            System.out.println(e.getMessage());
        }



        // 7 - Java program to check whether the given number is even or odd
        System.out.println("Q 7:");

        try {

            System.out.println("Please Enter a Number:");
            int enterdNumber = input.nextInt();

            checkEvenOdd(enterdNumber);

        }catch (InputMismatchException e){
            System.out.println(e.getMessage());
        }catch (ArithmeticException e){
            System.out.println(e.getMessage());
        }catch (Exception e){
            System.out.println(e.getMessage());
        }



        // 8 - Java program to convert the temperature in Centigrade to Fahrenheit
        System.out.println("Q 8:");
        try {

            System.out.println("Please Enter Temperature in Centigrade:");
            double degreC  = input.nextDouble();
            double fahre = ( (degreC * (1.8) + 32 )); // f = (c*(9/5) + 32
            System.out.println("Temperature in Fahrenheit is: "+ fahre);

        }catch (InputMismatchException e){
            System.out.println(e.getMessage());
        }catch (Exception e){
            System.out.println(e.getMessage());
        }



        // 9.Write a Java program that takes a string and a number from the user,then prints the character in the given index.
        System.out.println("Q 9:");
        try {

            System.out.println("Please Enter a String: ");
            String userString = input.nextLine();
            System.out.println("Please Enter an index: ");
            int indexNumber = input.nextInt();
            System.out.println("the character in the given index is: "+userString.charAt(indexNumber));

        }catch (InputMismatchException e){
            System.out.println(e.getMessage());
        }catch (StringIndexOutOfBoundsException e){
            System.out.println(e.getMessage());
        }
        catch (Exception e){
            System.out.println(e.getMessage());
        }




        // 10. Write a Java program to print the area and perimeter of a rectangle.
        System.out.println("Q 10:");
        try {

            System.out.println("Please Enter the Width:");
            double width = input.nextDouble();
            System.out.println("Please Enter the Height:");
            double height = input.nextDouble();

            checkInputNotZero(width);
            checkInputNotZero(height);

            try {

                checkInputNegative(width);
                checkInputNegative(height);

            }catch (Exception e){
                System.out.println(e.getMessage());
            }


            System.out.println("Perimeter is: 2 X ( "+width+" + "+height+" )"+" = "+ (2 * (width + height ) ));
            System.out.println("Area is: "+width +" X "+height +" = "+(width*height));


        }catch (InputMismatchException e){
            System.out.println(e.getMessage());
        }catch (ArithmeticException e){
            System.out.println(e.getMessage());
        }
        catch (Exception e){
            System.out.println(e.getMessage());
        }



        // 11. Write a Java program to compare two numbers.
        System.out.println("Q 11:");


        try {

            System.out.println("please Input first integer: ");
            int inputFirstInteger = input.nextByte();
            System.out.println("please Input second integer: ");
            int inputSecondInteger = input.nextByte();


            if (inputFirstInteger != inputSecondInteger){
                System.out.println(inputFirstInteger + " != " + inputSecondInteger);
            }

            if (inputFirstInteger > inputSecondInteger){
                System.out.println(inputFirstInteger + " > " + inputSecondInteger);
            }else if (inputSecondInteger > inputFirstInteger){
                System.out.println(inputFirstInteger + " < "+ inputSecondInteger);
            }

            if (inputFirstInteger >= inputSecondInteger){
                System.out.println(inputFirstInteger + " >= " + inputSecondInteger);
            }else if (inputSecondInteger >= inputFirstInteger){
                System.out.println(inputFirstInteger + " <= "+ inputSecondInteger);
            }

        }catch (InputMismatchException e){
            System.out.println(e.getMessage());
        }catch (Exception e){
            System.out.println(e.getMessage());
        }





        // 12. Write a Java program to convert seconds to hours, minutes and seconds.
        System.out.println("Q 12:");

        try {

            System.out.println("Please Enter the Seconds: ");
            int inputSeconds = input.nextInt();
            checkInputNotZero(inputSeconds);

            int hours = inputSeconds / 3600;  // 1 one hour have 60 minutes and (60*60) = 3600 seconds
            int minutes = inputSeconds % 60; // 1 mint have 60 second
            int seconds = minutes % 60 ; //
            System.out.println("The output is :"+hours+":"+minutes+":"+seconds);

        }catch (InputMismatchException e){
            System.out.println(e.getMessage());
        }catch (ArithmeticException e){
            System.out.println(e.getMessage());
        }
        catch (Exception e){
            System.out.println(e.getMessage());
        }




        // 13. Write a Java program that accepts four integers from the user and prints equal if all four are equal, and not equal otherwise.
        System.out.println("Q 13:");

        try {

            System.out.println("Input first Number: ");
            int inputNumber1 = input.nextInt();

            System.out.println("Input second Number: ");
            int inputNumber2 = input.nextInt();

            System.out.println("Input third Number: ");
            int inputNumber3 = input.nextInt();

            System.out.println("Input fourth Number: ");
            int inputNumber4 = input.nextInt();

            checkEqualNumbers(inputNumber1,inputNumber2,inputNumber3,inputNumber4);


        }catch (InputMismatchException e){
            System.out.println(e.getMessage());
        } catch (Exception e){
            System.out.println(e.getMessage());
        }



        // 14. Write a Java program that reads an integer and check whether it is negative, zero, or positive.
        System.out.println("Q 14:");

        try {

            System.out.println("Please Enter a Number:");
            int dataNumber = input.nextInt();
            if(dataNumber == 0){
                System.out.println("Number is Zero");
            }else if (dataNumber > 0){
                System.out.println("Number is Positive");
            }else{
                System.out.println("Number is Negative");
            }

        }catch (InputMismatchException e){
            System.out.println(e.getMessage());
        } catch (Exception e){
            System.out.println(e.getMessage());
        }


        // 15.Write a program to enter the numbers till the user wants and at the end it should display the count of positive, negative and zeros entered (End loop use -1 , Don’t count -1).
        System.out.println("Q 15:");
        int userEnterNumber = 0;
        int counterZero = 0;
        int counterPositives = 0;
        int counterNegatives = 0;

        try {


            do{

                System.out.println("Please Enter a Number:(to Exit Enter -1)");
                userEnterNumber = input.nextInt();

                if(userEnterNumber > 0){
                    counterPositives++;
                }else if( userEnterNumber < 0 ){
                    if(userEnterNumber != -1){
                        counterNegatives++;
                    }
                    continue;
                }else{
                    counterZero++;
                }

            }while (userEnterNumber != -1);

        }catch (InputMismatchException e){
            System.out.println(e.getMessage());
        } catch (Exception e){
            System.out.println(e.getMessage());
        }


        System.out.println(counterZero + " Zero");
        System.out.println(counterPositives + " Positives");
        System.out.println(counterNegatives + " Negatives");


        // 16 - Write a program that prompts the user to input an integer and then outputs the number with the digits reversed.
        System.out.println("Q 16:");

        try {

            System.out.println("Please Enter a Digits:");
            int digitsNumber = input.nextInt();

            System.out.print("The Reversed Digits is: ");
            String reversed = Integer.toString(digitsNumber);

            for(int i = reversed.length()-1 ; i >= 0 ; i--){
                System.out.print(reversed.charAt(i));
            }
            System.out.println("\n");

        }catch (InputMismatchException e){
            System.out.println(e.getMessage());
        }catch (NumberFormatException e){
            System.out.println(e.getMessage());
        }catch (StringIndexOutOfBoundsException e){
            System.out.println(e.getMessage());
        }catch (Exception e){
            System.out.println(e.getMessage());
        }


        // 17 - Write a program to enter the numbers till the user wants and at the end the program should display the largest and smallest numbers entered.
        System.out.println("Q 17:");
        int userEnterNumbers = 1;
        int large = 0;
        int small = 1;

        try {

            do{

                System.out.println("Please Enter a Number:(to Exit Enter 0)");
                userEnterNumbers = input.nextInt();

                for(int i =0;userEnterNumbers != 0;i++ ){
                    if(userEnterNumbers>large){
                        large = userEnterNumbers;
                    }else if ( userEnterNumbers<small ){
                        small = userEnterNumbers;
                    }
                    break;
                }

            }while (userEnterNumbers != 0);

        }catch (InputMismatchException e){
            System.out.println(e.getMessage());
        } catch (Exception e){
            System.out.println(e.getMessage());
        }

        System.out.println("the large number is: "+large);
        System.out.println("the small number is: "+small);


        // 18 - Determine and print the number of times the character ‘a’ appears in the input entered by the user.
        System.out.println("Q 18:");

        try {

            System.out.println("Please Enter a string: ");
            String userInputString = input.nextLine();

            int countersA = 0;
            for(int i =0; i <=  userInputString.length()-1; i++){
                if(userInputString.charAt(i) == 'a'){
                    countersA++;
                }else{
                    continue;
                }
            }
            System.out.println("Number of a's: "+countersA );

        }catch (InputMismatchException e){
            System.out.println(e.getMessage());
        }catch (NullPointerException e){
            System.out.println(e.getMessage());
        }catch (StringIndexOutOfBoundsException e){
            System.out.println(e.getMessage());
        }catch(Exception e){
            System.out.println(e.getMessage());
        }





    }


    public static void checkInputNotZero (int userInput){

        try {
            if ( userInput == 0 ){
                throw new Exception("The Number can NOT be 0");
            }
        }catch (Exception e){
            System.out.println(e.getMessage());
        }

    }

    public static void checkInputNotZero (double userInput){

        try {
            if ( userInput == 0 ){
                throw new Exception("The Number can NOT be 0");
            }
        }catch (Exception e){
            System.out.println(e.getMessage());
        }

    }

    public static void checkInputNegative (double userInput) throws Exception{

            if ( userInput < 0 ){
                throw new Exception("The Number can NOT be Negative");
            }


    }


    public static void checkEqualNumbers (int userNum1, int userNum2, int userNum3, int userNum4)  {

        try {

            if((userNum1 == userNum2) && (userNum3 == userNum4) && (userNum1 == userNum3) && (userNum2 == userNum4)){
                System.out.println("Numbers are Equal");
            }else {
                throw new Exception("Numbers are NOT Equal!!");
            }

        }catch (Exception e){
            System.out.println(e.getMessage());
        }

    }


    public static void checkEvenOdd (int enterdNum){

        try {

            if (enterdNum %2 == 0){
                System.out.println("The Number is Even");
            }else if (enterdNum %2 == 1){
                System.out.println("The Number is Odd");
            }else{
                throw new Exception("Number is zero");
            }

        }catch (Exception e){
            System.out.println(e.getMessage());
        }

    }






}