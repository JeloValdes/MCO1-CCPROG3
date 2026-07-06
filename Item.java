public class Item {
private int quantity;
private int calories;
private int price;
private String name;


public Item(int quantity, int calories, int price, String name){
    this.quantity = quantity;
    this.calories = calories;
    this.price = price;
    this.name = name;
}

public int getQuantity(){
    return this.quantity;
}

public int getCalories() {
    return this.calories;
}

public int getPrice(){
    return this.price;
}

public String getName(){
        return this.name;
    }


public void setQuantity(int quantity){
    this.quantity = quantity;
}

public void setCalories(int calories){
    this.calories = calories;
}

public void setPrice(int price){
    this.price = price;
}

public void deductQuantity(int quantity){
    this.quantity -= quantity;
}

public void addQuantity(int quantity){
    this.quantity += quantity;
}




}
