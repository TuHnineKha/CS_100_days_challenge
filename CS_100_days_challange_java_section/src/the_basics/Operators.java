package the_basics;

public class Operators {
    static void main(String[] args) {
        int a = 10;
        int b = 5;
        int c = a + b;

        int sum = a + b;
        int sub = a - b;
        int mul = a * b;
        int div = a / b;
        int mod = a % b;

        System.out.println(sum);
        System.out.println(sub);
        System.out.println(mul);
        System.out.println(div);
        System.out.println(mod);

        System.out.println("+++++++++++++++++++++++++++++");
        int multiCalculation = 3 * 4 - 8 / 2 + 15 % 4;
        int multiCalculation2 = (3 * 4 - 8) / 2 + 15 % 4;
        System.out.println(multiCalculation);
        System.out.println(multiCalculation2);
        System.out.println("+++++++++++++++++++++++++++++");

        int d = 5;

        boolean comResult = a < b;
        boolean comResult2 = a > b;
        boolean comResult3 = a <= b;
        boolean comResult4 = d >= b;
        boolean comResult5 = d == b;
        boolean comResult6 = d != b;

        System.out.println(comResult);
        System.out.println(comResult2);
        System.out.println(comResult3);
        System.out.println(comResult4);
        System.out.println(comResult5);
        System.out.println(comResult6);
        System.out.println("+++++++++++++++++++++++++++++");

        boolean logicalResult1 = a > b && a < b;
        boolean logicalResult2 = a > b || a < b;
        System.out.println(logicalResult1);
        System.out.println(logicalResult2);
        System.out.println("+++++++++++++++++++++++++++++");

        boolean preResult = a + b > b + d && b * d < a / b;
        System.out.println("preResult is " + preResult);

//operators
//Operator Precedence

//Arithmetic Operators + - * / %
//Relational Operators (Or) Comparison Operation == != < > <= >=
//Logical Operators && ||
//Assignment Operators =
    }
}
