import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //TEMPERATURE CONVERTER PROGRAM

        Scanner scanner = new Scanner(System.in);

        double temp;
        double newTemp;
        String unit;

        System.out.print("Enter the temperature : ");
        temp = scanner.nextDouble();

        System.out.print("Convert to Celsius or Fahrenheit ? (C or F): ");
        scanner.nextLine();
        unit = scanner.nextLine().toUpperCase();

        newTemp = (unit.equals("C"))?(temp-32)*5/9 :(temp*9/5)+32;
        String newTemperature = newTemp + "\u00B0";
        System.out.printf("%s %s",newTemperature,unit);

        scanner.close();

    }
}
