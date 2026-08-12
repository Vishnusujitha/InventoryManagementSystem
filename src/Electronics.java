public class Electronics extends Item{
    public int getWarrenty() {
        return warrenty;
    }

    public void setWarrenty(int warrenty) {
        this.warrenty = warrenty;
    }

    private int warrenty;

    public Electronics(String id, String name, double price, int quantity, int warrenty) {
        super(id, name, price, quantity);
        this.warrenty = warrenty;
    }
}
