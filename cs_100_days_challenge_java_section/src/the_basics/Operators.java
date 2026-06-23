package the_basics;

public class Operators {
    static void main() {

        int a = 10;
        int b = 5;
        int sum = a + b; // =, + and ; are all operators
        int sub = a - b;
        int mul = a * b;
        int div = a / b;
        int mod = a % b; //အကြွင်း (remainder)


        System.out.println(sum);
        System.out.println(sub);
        System.out.println(mul);
        System.out.println(div);
        System.out.println(mod);

        int multiCalculation = 3 * 4 - 8 / 2 + 15 % 4;
        System.out.println(multiCalculation);

        int multiCalculation2 = (3 * 4 - 8) / 2 + 15 % 4;
        System.out.println(multiCalculation2);

        int c = 5;

        boolean comResult1 = a < b;
        boolean comResult2 = a > b;
        boolean comResult3 = a <= b;
        boolean comResult4 = c >= b;
        boolean comResult5 = c == b;
        boolean comResult6 = c != b;


        System.out.println(comResult1);
        System.out.println(comResult2);
        System.out.println(comResult3);
        System.out.println(comResult4);
        System.out.println(comResult5);
        System.out.println(comResult6);

        System.out.println("+++++++++++++++++++++++++++");
        boolean logicalResult1 = a > b && a < c;
        System.out.println(logicalResult1);

        boolean logicalResult2 = a > b || a < c;
        System.out.println(logicalResult2);

        System.out.println("+++++++++++++++++++++++++++");

        boolean logicalResult3 = a < b || a < c;
        System.out.println(logicalResult3);

        boolean logicalResult4 = a > b && a > c;
        System.out.println(logicalResult4);

        boolean preResult = a + b > b + c && b * c < a / b;
        System.out.println("preResult is =>" + preResult);

    }
}

//Operators
//Operator Precedence (priority?)

//Arithmetic Operators => + - * / % (in order => * / % + -
//Relational Operators (or) Comparison => < > <= >= == !=
//Logical Operators => && ||
//Assignment Operators => =

//Be careful of = and ==, = is for assigning a variable while == is for equation.

//Results of comparison will always be stored in Boolean variable.
