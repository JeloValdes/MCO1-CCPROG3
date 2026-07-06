import java.util.*;

public class VendingMachine {
private ArrayList<Item> items = new ArrayList<>();
private int[] bills = {0,0,0,0,0,0,0,0,0};
private Money[] money = new Money[9];
private int[] denominations = {1,5,10,20,50,100,200,500,1000};

    private Scanner scanner;
    private Input input;

    public VendingMachine(Scanner scanner) {
        this.scanner = scanner;
        this.input = new Input(scanner);

        for (int i = 0; i < money.length; i++) {
            money[i] = new Money(this.denominations[i]);
        }

    }


public void maintenance(){
    int sysEnd = 0;
    int choice = 0;
    int choice2 = 0;
    int sysEnd2 = 0;
    int sysEnd3 = 0;
    String itemName;
    int itemPrice = 0;
    int itemQuantity = 0;
    int itemCalories = 0;
    int j = 0;
    int k = 0;
    int moneyOption = 0;
    int itemIndex = -1;
    int itemIndex2 = -1;
    int sysEnd4 = 0;
    int choice3 = -1;
    int sysEnd5 = 0;
    int same;
    int collectAmount1,collectAmount2,collectAmount3,collectAmount4,
            collectAmount5,collectAmount6,collectAmount7,collectAmount8,collectAmount9;
    String restockItem;
    String removeItem;
    int restockQty = -1;
    int collectQty;
    sysEnd = -1;
    while(sysEnd != 1){
        choice = -1;
        System.out.println("What do you wish to do maintenance on?");
        System.out.println("Stock / Restocking [1]");
        System.out.println("Collect / Replenish Money [2]");
        System.out.println("Exit [3]");
        System.out.println("Fill with Default Items [4]");
        choice = input.receive(1,4);
        if(choice == 1){ // STOCK/RESTOCKING
        int i = 0;
        sysEnd2 = 0;
        while(sysEnd2 != 1){
            choice2 = -1;
            System.out.println("CURRENT STOCK: ");
            for(i=0;i<this.items.size();i++){ // DISPLAYS CURRENT STOCK
                System.out.println("Item Name: " + this.items.get(i).getName() + " QTY: "
                        + this.items.get(i).getQuantity() + " Price: " + this.items.get(i).getPrice() + " Calories: "
                        + this.items.get(i).getCalories());}
            System.out.println("ADD NEW ITEM [1]");
            System.out.println("RESTOCK EXISTING ITEM [2]");
            System.out.println("REMOVE ITEM [3]");
            System.out.println("BACK [4]");

            choice2 = input.receive(1,4);
            if(choice2 == 1){                              // ADD NEW ITEM
                System.out.println("Enter item name: ");
                itemName = scanner.nextLine().trim();
                same = 0;
                for (int m = 0; m < items.size(); m++) {
                    if (items.get(m).getName().equalsIgnoreCase(itemName)) {
                        same = 1;
                    }
                }
                if (same == 0) {
                    System.out.println("Enter item price: ");
                    itemPrice = input.receiveNonNegative();
                    System.out.println("Enter item quantity: ");
                    itemQuantity = input.receive(1, 10); // 10 MAX CAPACITY PER SLOT
                    System.out.println("Enter item calories: ");
                    itemCalories = input.receiveNonNegative();
                    if (this.items.size() >= 20) {
                        System.out.println("Error, vending machine is full! Max capacity: 20");
                    } else {
                        this.items.add(new Item(itemQuantity, itemCalories, itemPrice, itemName));
                        System.out.println("Item successfully added!");
                    }
                }else{
                    System.out.println("Item already in the machine! Press restock if you wish to replenish items.");
                }
            } else if (choice2 == 2) { // RESTOCKING ITEM
                System.out.print("Enter item to restock: ");
                restockItem = scanner.nextLine().trim();
                itemIndex = -1;
                for ( j = 0; j < items.size(); j++) {
                    if (items.get(j).getName().equalsIgnoreCase(restockItem)) {
                        itemIndex = j;
                        break;
                    }
                }
                if (itemIndex != -1) {
                    System.out.print("Enter quantity: ");
                    restockQty = input.receivePositive();
                    if(items.get(itemIndex).getQuantity() + restockQty > 10){
                        System.out.println("Slots cannot store more than 10 items!");

                    }else {
                        items.get(itemIndex).addQuantity(restockQty);
                        System.out.println("Item successfully restocked with " + restockQty + " pieces");
                    }
                } else {
                    System.out.println("Item not found.");
                }
            } else if (choice2 == 3) {
                System.out.println("Enter item to remove: ");
                removeItem = scanner.nextLine().trim();
                itemIndex2 = -1;
                for(k=0;k<this.items.size();k++){
                    if(this.items.get(k).getName().equalsIgnoreCase(removeItem)){
                        itemIndex2 = k;
                        break;
                    }
                }
                if(itemIndex2 != -1){
                    this.items.remove(itemIndex2);
                    System.out.println("The item " + removeItem + " has successfully been removed!");

                }else{
                    System.out.println("Item " + removeItem + " cannot be found.");
                }


            } else if (choice2 == 4) {
                sysEnd2 = 1;
            }


        }





        } else if (choice == 2) {
            sysEnd3 = 0;// COLLECT/REPLENISH MONEY
            while (sysEnd3 != 1) {
                moneyOption = -1;
                System.out.println("Do you wish to collect or replenish money?");
                System.out.println("Replenish Money [1]");
                System.out.println("Collect Money [2]");
                System.out.println("Exit [3]");
                moneyOption = input.receive(1, 3);
                if (moneyOption == 1) {
                    sysEnd4 = -1;// REPLENISH MONEY
                    while (sysEnd4 != 1) {
                        int moneyChoice = -1;
                        System.out.println("Select money to replenish: ");
                        System.out.println("1 Peso coins [1]");
                        System.out.println("5 Peso coins [2]");
                        System.out.println("10 Peso coins [3]");
                        System.out.println("20 Peso coins [4]");
                        System.out.println("50 Peso bills [5]");
                        System.out.println("100 Peso bills [6]");
                        System.out.println("200 Peso bills [7]");
                        System.out.println("500 Peso bills [8]");
                        System.out.println("1000 Peso bills [9]");
                        System.out.println("Back [0]");
                        moneyChoice = input.receive(0, 9);
                        if (moneyChoice > 0) {
                            System.out.println("Enter Quantity: ");
                            money[moneyChoice - 1].addQty(input.receivePositive());
                            System.out.println("Money Accepted!");
                        } else {
                            sysEnd4 = 1;
                        }


                    }


                } else if (moneyOption == 2) { // COLLECT MONEY
                    choice3 = -1;
                    sysEnd5 = -1;
                    while (sysEnd5 != 1) {
                        choice3 = -1;
                        System.out.println("Select money to collect: ");
                        for (int i = 0; i < 9; i++) {
                            System.out.print(money[i].getValue() + " Peso ");
                            if (money[i].getValue() > 20) {
                                System.out.print("bill/s ");
                            } else {
                                System.out.print("coin/s ");
                            }
                            System.out.print("qty : " + money[i].getQty());
                            System.out.print(" [" + (i + 1) + "]\n");
                        }
                        System.out.println("Exit [0]");
                        System.out.println("Input: ");
                        choice3 = input.receive(0, 9);
                        if (choice3 > 0) {
                            System.out.println("Enter Quantity to collect: ");
                            collectQty = input.receivePositive();
                            if (collectQty <= money[choice3 - 1].getQty()) {
                                money[choice3 - 1].deductQty(collectQty);
                                System.out.println("Collected.");
                            } else {
                                System.out.println("You cannot collect more than the available amount.");
                            }
                        } else {
                            sysEnd5 = 1;
                        }

                    }


                }else{
                    sysEnd3 = 1;
                }


            }
        } else if (choice == 4) {
            fillVending();
            System.out.println("Filled with Default items!");
        } else {
            sysEnd = 1;
        }


    }


}

public int vending(){
int i;
int k = 0;
int flag =0;
int sysEnd = 0;
int sysEnd2 = 0;
int sysEnd3 = 0;
int choice = 0;
int choice2 = -1;
int choice3 = 0;
int j = 0;
int sysEnd4 = -1;
int itempicked = -1;
int[] insertedCash = {0,0,0,0,0,0,0,0,0};
int[] cashNumber = {1,5,10,20,50,100,200,500,1000};
    sysEnd = -1;
    while (sysEnd != 1) {
       displayItems();
        System.out.println("Insert Cash [1]");
        System.out.println("Get Change [2]");
        System.out.println("Select Item [3]");
        System.out.println("Back [4]");
        choice = input.receive(1,4);
        if (choice == 1){
            sysEnd2 = 0;
            while(sysEnd2 != 1) { // accepting money loop
                choice2 = -1;
                System.out.println("Insert 1 Peso Coin [1]");
                System.out.println("Insert 5 Peso Coin [2]");
                System.out.println("Insert 10 Peso Coin [3]");
                System.out.println("Insert 20 Peso Coin [4]");
                System.out.println("Insert 50 Peso Bill [5]");
                System.out.println("Insert 100 Peso Bill [6]");
                System.out.println("Insert 200 Peso Bill [7]");
                System.out.println("Insert 500 Peso Bill [8]");
                System.out.println("Insert 1000 Peso Bill [9]");
                System.out.println("Exit [0]");
                System.out.println("Input: ");
                choice2 = input.receive(0,9);

                if(choice2 > 0){
                    insertedCash[choice2 - 1] += 1;
                    System.out.println("Cash accepted!");

                }else{
                    sysEnd2 = 1;
                }


            }
        } else if (choice == 2) {
            sysEnd3 = 0;
            while(sysEnd3 != 1) {
                System.out.println("Do you wish to dispense the inserted money?");
                System.out.println("Confirm [1]");
                System.out.println("Back [2]");
                choice3 = input.receive(1, 2);
                if (choice3 == 1) {
                    System.out.println("Dispensed Cash: ");
                    for (j = 0; j < insertedCash.length; j++) {
                        if (insertedCash[j] > 0) {
                            System.out.print("/ " + cashNumber[j]);
                            if (cashNumber[j] > 20) {
                                System.out.print(" Peso Bills");
                            } else {
                                System.out.print(" Peso Coin/s");
                            }
                            System.out.print(" / QTY: " + insertedCash[j] + "\n");
                        }
                        insertedCash[j] = 0;
                    }



                }else{
                    sysEnd3 = 1;
                }
            }
        } else if (choice == 3) {
        sysEnd4 = -1;

        while (sysEnd4 != 1) {
            System.out.println("Enter item number: ");
            itempicked = input.receive(1, this.items.size());

            Item selectedItem = this.items.get(itempicked - 1);

            int price = selectedItem.getPrice();
            int insertedTotal = sumMoney(insertedCash);
            int changeAmount = insertedTotal - price;

            if (selectedItem.getQuantity() <= 0) {
                System.out.println("Sorry, this item is out of stock.");
                sysEnd4 = 1;
            } else if (insertedTotal < price) {
                System.out.println("Not enough cash inserted.");
                System.out.println("Item price: Php " + price);
                System.out.println("Inserted cash: Php " + insertedTotal);
                System.out.println("Please insert more cash.");
                sysEnd4 = 1;
            } else {
                int[] changePlan = findChange(changeAmount);

                if (changePlan == null) {
                    System.out.println("Sorry, the machine does not have enough change.");
                    System.out.println("Please insert exact amount or get your inserted cash back.");
                    sysEnd4 = 1;
                } else {
                    System.out.println("Purchased " + selectedItem.getName() + " for Php " + price);

                    // Use your actual method name here.
                    // Example:
                    selectedItem.deductQuantity(1);

                    addInsertedCashToMachine(insertedCash);
                    deductChangeFromMachine(changePlan);
                    clearInsertedCash(insertedCash);

                    printChange(changePlan);

                    sysEnd4 = 1;
                }
            }
        }
    } else if (choice == 4) {
            sysEnd = 1;
            return 1;
        }


    }






return -1;
}


public void fillVending(){
    this.items.add(new Item(5,100,20,"Kitkat"));
    this.items.add(new Item(3,50,10,"Pochi"));
    this.items.add(new Item(6,200,60,"Hershey's"));
    this.items.add(new Item(1,130,80,"Protein Bar"));
    this.items.add(new Item(4,110,15,"Snickers"));
    this.items.add(new Item(5,90,15,"Skittles"));
    this.items.add(new Item(7,140,25,"Oreo"));
    this.items.add(new Item(3,160,35,"Doritos"));
    this.items.add(new Item(4,150,30,"Lay's"));
    this.items.add(new Item(2,120,20,"M&M's"));
    this.items.add(new Item(6,80,10,"Pretzels"));
    this.items.add(new Item(5,180,40,"Pringles"));
    this.items.add(new Item(4,100,20,"Twix"));
    this.items.add(new Item(3,70,15,"Ritz Crackers"));
    this.items.add(new Item(2,300,90,"Granola Bar"));
    this.items.add(new Item(8,60,10,"Gummy Bears"));
    this.items.add(new Item(5,220,50,"Cheetos"));
    this.items.add(new Item(4,190,45,"KitKat Chunky"));
    this.items.add(new Item(3,50,10,"Mentos"));

}

    private String shortenName(String name, int maxLength) {
        if (name.length() <= maxLength) {
            return name;
        }
        return name.substring(0, maxLength - 3) + "...";
    }

    private void displayItems() {
        System.out.println();
        System.out.println("======================================================================");
        System.out.println("                        VENDING MACHINE ITEMS");
        System.out.println("======================================================================");

        if (this.items.isEmpty()) {
            System.out.println("No items available.");
            System.out.println("======================================================================");
            System.out.println();
            return;
        }

        System.out.printf("%-6s %-24s %-12s %-12s %-10s%n",
                "No.", "Item Name", "Price", "Calories", "Qty");
        System.out.println("----------------------------------------------------------------------");

        for (int i = 0; i < this.items.size(); i++) {
            Item item = this.items.get(i);

            System.out.printf("[%-3d] %-24s Php %-8d %-12d %-10d%n",
                    (i + 1),
                    shortenName(item.getName(), 24),
                    item.getPrice(),
                    item.getCalories(),
                    item.getQuantity());
        }

        System.out.println("======================================================================");
        System.out.println();
    }

    private int sumMoney(int[] inserted){
        int[] cashNumber = {1,5,10,20,50,100,200,500,1000};
        int total = 0;
        int i;

        for(i=0;i<inserted.length;i++){
            total += inserted[i] * cashNumber[i];
        }


        return  total;
    }

    private void deductByBill(int[] insertedCash, int itemPrice) {
        int[] cashNumber = {1, 5, 10, 20, 50, 100, 200, 500, 1000};

        int totalInserted = sumMoney(insertedCash);
        int change = totalInserted - itemPrice;

        for (int i = 0; i < insertedCash.length; i++) {
            insertedCash[i] = 0;
        }

        for (int i = cashNumber.length - 1; i >= 0; i--) {
            if (change >= cashNumber[i]) {
                insertedCash[i] = change / cashNumber[i];
                change = change % cashNumber[i];
            }
        }



    }

    private int[] findChange(int changeAmount) {
        int[] availableQty = new int[money.length];

        for (int i = 0; i < money.length; i++) {
            availableQty[i] = money[i].getQty();
        }

        int[] changePlan = new int[money.length];

        if (findChangeHelper(changeAmount, money.length - 1, availableQty, changePlan)) {
            return changePlan;
        }

        return null;
    }

    private boolean findChangeHelper(int amount, int index, int[] availableQty, int[] changePlan) {
        if (amount == 0) {
            return true;
        }

        if (index < 0) {
            return false;
        }

        int denomination = denominations[index];
        int maxNeeded = amount / denomination;
        int maxCanUse = Math.min(maxNeeded, availableQty[index]);

        for (int qty = maxCanUse; qty >= 0; qty--) {
            changePlan[index] = qty;

            int remainingAmount = amount - (qty * denomination);

            if (findChangeHelper(remainingAmount, index - 1, availableQty, changePlan)) {
                return true;
            }
        }

        changePlan[index] = 0;
        return false;
    }

    private void addInsertedCashToMachine(int[] insertedCash) {
        for (int i = 0; i < insertedCash.length; i++) {
            if (insertedCash[i] > 0) {
                money[i].addQty(insertedCash[i]);
            }
        }
    }

    private void deductChangeFromMachine(int[] changePlan) {
        for (int i = 0; i < changePlan.length; i++) {
            if (changePlan[i] > 0) {
                money[i].deductQty(changePlan[i]);
            }
        }
    }

    private void clearInsertedCash(int[] insertedCash) {
        for (int i = 0; i < insertedCash.length; i++) {
            insertedCash[i] = 0;
        }
    }

    private void printChange(int[] changePlan) {
        System.out.println("Dispensed Change:");

        boolean hasChange = false;

        for (int i = changePlan.length - 1; i >= 0; i--) {
            if (changePlan[i] > 0) {
                hasChange = true;

                System.out.print(denominations[i] + " Peso ");

                if (denominations[i] > 20) {
                    System.out.print("Bill/s");
                } else {
                    System.out.print("Coin/s");
                }

                System.out.println(" - QTY: " + changePlan[i]);
            }
        }

        if (!hasChange) {
            System.out.println("No change needed.");
        }
    }



}
