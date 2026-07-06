import java.util.*;

public class Main {

public static void main(String[] args){
int sysEnd = 0;
int choice = 0;
int choice2 = 0;
int choice3 = 0;
int sysEnd2 = 0;
int sysEnd3 = 0;
Scanner scanner = new Scanner(System.in);
Input input = new Input(scanner);
VendingMachine vendingMachine = new VendingMachine(scanner);
while(sysEnd != 1){
    System.out.println("Create a regular vending machine [1]");
    System.out.println("EXIT Program [2]");
    System.out.println("Enter choice: ");
    choice = input.receive(1,2);
    if(choice == 2){
        sysEnd = 1;
    }else{
        VendingMachine vendingMachine1 = new VendingMachine(scanner);
        sysEnd2 = -1;
        while(sysEnd2 != 1){
        System.out.println("Access Vending Machine [1]");
        System.out.println("Enter Maintenance Mode [2]");
        System.out.println("EXIT[3]");
        System.out.println("Enter choice: ");
        choice2 = input.receive(1,3); // LEFT OFF HEREE. INTEGRATE ACCESS FOR MAINTENANCE MODE AND VENDING MACHINE ISNT WORKING AT ALL YET
        if(choice2 == 2){ // enter maintenance
            vendingMachine1.maintenance();
        } else if (choice2 == 1) {
            sysEnd3 = -1;
            while(sysEnd3 != 1) {
               sysEnd3 = vendingMachine1.vending();



            }

        } else if (choice2 == 3) {
            sysEnd2 = 1;
        }


        }




}




}


}
}
