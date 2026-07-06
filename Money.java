public class Money {
    private int Qty = 0;
    private int value;

    public Money(int Qty, int value){
        this.Qty = Qty;
        this.value = value;
    }
    public Money(int value){
        this.value = value;
    }

    public void setQty(int qty) {
        this.Qty = qty;
    }

    public void addQty(int qty) {
        this.Qty += qty;
    }

    public void setValue(int value) {
        this.value = value;
    }

    public int getValue() {
        return this.value;
    }

    public int getQty() {
        return this.Qty;
    }
    public void deductQty(int qty) {
        this.Qty -= qty;
    }

}


