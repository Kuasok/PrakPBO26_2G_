package sesi2;

public class RentalCounter {
    private Vehicle[] items = new Vehicle[10];
    private int count = 0;
    private PaymentMethod payment;

    public RentalCounter(PaymentMethod payment) {
        this.payment = payment;
    }

    public void addVehicle(Vehicle item) {
        items[count] = item;
        count++;
    }

    public int getCount() {
        return count;
    }

    public Vehicle getItem(int index) {
        return items[index];
    }

    public int getTotalCost() {
        int total = 0;
        for (int i = 0; i < count; i++) {
            total += items[i].calculateCost();
        }
        return total;
    }

    public int checkout() {
        return payment.charge(getTotalCost());
    }

    public int getMemberDiscount(Vehicle item) {
        int fee = item.calculateCost();
        return fee * item.getMemberDiscountPercent() / 100;
    }
}
