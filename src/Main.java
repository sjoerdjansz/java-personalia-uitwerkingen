import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    static Scanner scanner = new Scanner(System.in);
    static String name;
    static int age;
    static String email;
    static String address;
    static String phone;
    static double height;
    static double weight;
    static LocalDate birthday;


    public static void main(String[] args) {

        scanner.useLocale(Locale.forLanguageTag("en-EN"));

        printMenu();

        setName();
        setAge();
        setEmail();
        setAddress();
        setPhone();
        setHeight();
        setWeight();
        setBirthday();

        printProfile();
        System.out.println("Afsluiten. Tot ziens!");
    }

    private static void printMenu() {
        System.out.println("======================================");
        System.out.println("Welkom bij de profiel app");
        System.out.println("Deze app zal het volgende uitvoeren:");
        System.out.println(" 1  - Vul naam in");
        System.out.println(" 2  - Vul leeftijd in");
        System.out.println(" 3  - Vul email in");
        System.out.println(" 4  - Geef adres op");
        System.out.println(" 5  - Vul je telefoonnummer in");
        System.out.println(" 6  - Geef je lengte door");
        System.out.println(" 7  - Geef je gewicht door");
        System.out.println(" 8  - Vul je geboortedatum in");
    }

    private static void printProfile() {
        System.out.println();
        System.out.println("----- PROFIEL -----");
        System.out.println("Naam: " + name);
        System.out.println("Leeftijd " + age);
        System.out.println("Email " + email);
        System.out.println("Address " + address);
        System.out.println("Telefoon " + phone);
        System.out.println("Lengte " + height);
        System.out.println("Gewicht " + weight);
        System.out.println("Geboortedatum " + birthday);

        calculateBMI(height, weight);
        System.out.println("-------------------");
    }

    private static void setName() {
        System.out.print("Voer je volledige naam in: ");
        name = scanner.nextLine().trim();
        System.out.println("Naam opgeslagen: " + name);
    }


    private static void setAge() {
        System.out.println("Hoe oud ben je?");
        age = scanner.nextInt();
        scanner.nextLine();
        System.out.println("Leeftijd opgeslagen: " + age);
    }

    private static void setEmail() {
        System.out.println("Wat is je email adres?");
        email = scanner.nextLine().trim();
        System.out.println("Email opgeslagen: " + email);
    }

    private static void setAddress() {
        System.out.println("Wat is je adres?");
        address = scanner.nextLine().trim();
        System.out.println("Adresgegevens opgeslagen: " + address);
    }

    private static void setPhone() {
        System.out.println("Wat is je telefoonnummer?");
        phone = scanner.nextLine().trim();
        System.out.println("Nummer opgeslagen: " + phone);
    }

    private static void setHeight() {
        System.out.println("Wat is je lengte (bijv: 1.86)?");
        height = scanner.nextDouble();
        scanner.nextLine();
        System.out.println("Lengte: " + height);
    }

    private static void setWeight() {
        System.out.println("Wat is je gewicht?");
        weight = scanner.nextDouble();
        scanner.nextLine();
        System.out.println("Gewicht: " + weight);
    }

    private static void setBirthday() {
        System.out.println("Wat is je geboortedatum (01-06-1990 of 01/06/1990)?");

        String userInput = scanner.nextLine().replace("/", "-");

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

        birthday = LocalDate.parse(userInput, formatter);
        System.out.println("Geboortedatum: " + birthday);
    }

    private static void calculateBMI(double height, double weight) {
        double bmi = weight / (height * height);
        System.out.println("Je BMI is " + bmi);
    }


}
