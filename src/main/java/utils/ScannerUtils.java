package utils;

import java.util.List;
import java.util.Scanner;

public class ScannerUtils {
    private static Scanner  scanner;

    public synchronized static Scanner getInstance() {
        if(scanner == null){
            scanner =  new Scanner(System.in);
        }
        return  scanner;
    }

    public static void closeScanner(){
        scanner.close();
    }

    public static String getString(String words){
        System.out.print(words);
        while(!scanner.hasNextLine()){
            System.out.print(words);
            scanner.nextLine();
    }
        return scanner.nextLine();
    }

    public static long getLong(String words){
        System.out.print(words);
        while(!scanner.hasNextLong()){
            System.out.print(words);
            scanner.nextLine();
        }
        return scanner.nextLong();
    }

    public static double getDouble(String words){
        System.out.print(words);
        while(!scanner.hasNextDouble()){
            System.out.print(words);
            scanner.nextLine();
        }
        return scanner.nextDouble();
    }

    public static String chooseString(String words, List<String> list){
        System.out.print(words);
        String result = scanner.nextLine();
        while(!list.contains(result)){
            System.out.print(words);
            result = scanner.nextLine();
        }
        return result;
    }

    public static void consumeLine() {
        if (scanner.hasNextLine()) {
            scanner.nextLine();
        }
    }

}

