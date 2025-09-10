
package Main;

import addBike.addBike;
import java.util.Scanner;


public class Main {
    public static Scanner inp =new Scanner(System.in);
    
    public static void main(String[] args) {
        addBike add = new addBike();
        
        System.out.println("WELCOME TO MY SYSTEM!");
        System.out.println("1. Add bike");
        System.out.println("2. VIew add bike");
        System.out.println("3. update record");
        System.out.println("4. delete record");
        
        System.out.println("choose an option: ");
        int option = inp.nextInt();
        inp.nextLine();
        
        switch(option){
            
            case 1:
                add.insertBike();
                break;
        }
    }
}
