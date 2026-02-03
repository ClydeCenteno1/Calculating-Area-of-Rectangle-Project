import java.util.Scanner;
public class Main {
    public static void main (String[] args){

        // Calculating Area of Rectangle

        double width = 0;
        double length = 0;
        double area = 0;

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter Width: ");
        width = scanner.nextDouble();

        System.out.print("Enter Length: ");
        length = scanner.nextDouble();

        area = width * length;

        System.out.println("The area of the Rectangle is: "+area+"cm²");

        scanner.close();

    }
}
