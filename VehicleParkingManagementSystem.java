import java.util.*;
import java.io.*;
import java.time.*;
import java.time.format.DateTimeFormatter;

interface Parking {
    
}

abstract class Vehicle implements Parking {
    String number;
    int hour;

    Vehicle(String number, int hour) {
        this.number = number;
        this.hour = hour;
    }
}

class Bike extends Vehicle {
    Bike(String number, int hour) {
        super(number, hour);
    }
}

class Car extends Vehicle {
    Car(String number, int hour) {
        super(number, hour);
    }  
}

class Bus extends Vehicle {
    Bus(String number, int hour) {
        super(number, hour);
    }
}

public class v22{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.println("entry (or) exit");
            String choice=sc.nextLine();
            if(choice.equalsIgnoreCase("entry")){
            // System.out.print("Enter file name to save receipt: ");
            String filename = "TICKET.txt";
            File file = new File(filename);

            if (file.createNewFile()) {
                System.out.println("File created: " + file.getName());
            } else {
                System.out.println("File already exists!");
            }
        while (true) {
            System.out.print("Enter vehicle number: ");
            String number = sc.nextLine();
            if(number.length()>10 && number.length()<10){
                System.out.println("Not a valid number");
                break;
            }else{
                System.out.print("Enter customer name: ");
            String name = sc.nextLine();

            System.out.println("Choose vehicle type:1. Bike ,2. Car, 3. Bus :");
            int type = sc.nextInt();

            System.out.print("Enter parking hours: Ex : 1-hours  give 1");
            int hours = sc.nextInt();

            Vehicle vehicle;
            String vtype;
            double charge;

            if (type == 1) {
                vehicle = new Bike(number, hours);
                vtype = "Bike";
                charge =10*hours;
            } else if (type == 2) {
                vehicle = new Car(number, hours);
                vtype = "Car";
                   charge =20*hours;
            } else if (type == 3) {
                vehicle = new Bus(number, hours);
                vtype = "Bus";
                charge =30*hours;
            } else {
                System.out.println("Invalid vehicle type.");
                return;
            }
            
            LocalDateTime now = LocalDateTime.now();
            DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd hh:mm a");
            String formattedDateTime = now.format(dtf);
            
            FileWriter fw = new FileWriter(filename, true);
            fw.write("\n|---------- Welcome to The Blitz Parking System ----------|\n");
            fw.write("Date & Time     : " + formattedDateTime + "\n");
            fw.write("Vehicle Number  : " + number + "\n");
            fw.write("Customer Name   : " + name + "\n");
            fw.write("Vehicle Type    : " + vtype + "\n");
            fw.write("Parking Hours   : " + hours + " hour(s)\n");
            fw.write("Parking Charge  : ₹" +  charge + "\n");
            fw.write("|--------------------- THANK YOU ------------------------|\n");
            fw.close();
            
            FileWriter io = new FileWriter("input-output-log.txt", true);
            io.write(String.format("%-10s",name) +String.format("%-18s",number)+String.format("%-25s",formattedDateTime)+ " - ENTRY \n"); 
            io.close();
            
            System.out.println("\nParking successful! Receipt saved to: " + filename+"\nParking Log Updated!");
            System.out.print("Do you want add another parking? : (Yes/No)");
            sc.nextLine();
            String extra=sc.nextLine();
            if(extra.equalsIgnoreCase("yes")){
                continue;
            }else if(extra.equalsIgnoreCase("no")){
                break;
            }else{
                System.out.println("not valid");
            }
            }
            
        }
    }else if(choice.equalsIgnoreCase("exit")){
        String filename = "input-output-log.txt";
        File file = new File(filename);
        
        if (file.createNewFile()) {
            System.out.println("File created: " + file.getName());
        } else {
            System.out.println("File already exists!");
        }
        System.out.print("Enter vehicle number: ");
        String number = sc.nextLine();
        if(number.length()>10 && number.length()<10){
                System.out.println("Not a valid number");
            }else{
        
        System.out.print("Enter customer name: ");
        String name = sc.nextLine();
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd hh:mm a");
        String formattedDateTime = now.format(dtf);
        
        FileWriter fw = new FileWriter(filename, true);
        fw.write(String.format("%-10s",name) +String.format("%-18s",number)+String.format("%-25s",formattedDateTime)+ " - EXIT \n"); 
        fw.close();
        
        System.out.println("Parking Log Updated!");
            }
        
    }
            

        } catch (Exception e) {
            System.out.println("Parking Failed: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}