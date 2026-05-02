package Q1;

public class Q1 {
    public static void main(String[] args) {

        double A = 2, B = 3, C = 4;
        double X = 5, Y = 6;
        double r = 7;


        double resultA = Math.sqrt(Math.pow(B, 2) + 4 * A * C);
        System.out.println("a: " + resultA);


        double resultB = Math.sqrt(X + 4 * Math.pow(Y, 3));
        System.out.println("b: " + resultB);


        double resultC = Math.cbrt(X * Y);
        System.out.println("c: " + resultC);


        double area = Math.PI * Math.pow(r, 2);
        System.out.println("d: " + area);
    }
}