package itaca.play.util;

import itaca.play.content.Gender;

import java.util.Scanner;

public class ScannerUtils {

    public static Scanner scanner = new Scanner(System.in);

    public static String capturText(String message){
        System.out.println(message + ": ");
        return scanner.nextLine();
    }

    public static int capturNumber(String message){

        System.out.println(message + ": ");

        while(!scanner.hasNextInt()){
            System.out.println("Dato no aceptado. " + message + ": ");
            scanner.next();
        }

        int data = scanner.nextInt();
        scanner.nextLine();
        return data;
    }

    public static double capturDouble(String message){

        System.out.println(message + ": ");

        while(!scanner.hasNextDouble()) {
            System.out.println("Dato no aceptado. " + message + ": ");
            scanner.next();
        }

        double data = scanner.nextDouble();
        scanner.nextLine();
        return data;
    }

    public static Gender captureGender(String message) {
        while (true) {
            System.out.println(message + "... Options:");
            for (Gender gender : Gender.values()){
                System.out.println(gender.name());
            }

            System.out.println("What do you want to search?...");
            String input = capturText(message);

            try{
                return Gender.valueOf(input.toUpperCase());
            } catch (IllegalArgumentException e) {
                System.out.println("Data not accepted. " + input + ": ");
            }
        }
    }
}
