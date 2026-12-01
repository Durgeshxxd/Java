interface DiscountStrategy {
    double applyDiscount(double price);
}

class StudentDiscount implements DiscountStrategy {
    public double applyDiscount(double price) {
        return price * 0.80;          // 20% off
    }
}

class FestivalDiscount implements DiscountStrategy {
    public double applyDiscount(double price) {
        return price * 0.70;          // 30% off
    }
}

class NoDiscount implements DiscountStrategy {
    public double applyDiscount(double price) {
        return price;                 // 0% off
    }
}

// Dependent class
class Checkout {
    private final DiscountStrategy discount;

    // Constructor Injection
    public Checkout(DiscountStrategy discount) {
        this.discount = discount;
    }

    public void pay(double price) {
        double finalPrice = discount.applyDiscount(price);
        System.out.println("Original: " + price + ", Final: " + finalPrice);
    }
}

public class LaunchShoppingLooseCoupling {
    public static void main(String[] args) {
        DiscountStrategy student = new StudentDiscount();
        Checkout c1 = new Checkout(student);
        c1.pay(1000);

        DiscountStrategy festival = new FestivalDiscount();
        Checkout c2 = new Checkout(festival);
        c2.pay(1000);

        DiscountStrategy none = new NoDiscount();
        Checkout c3 = new Checkout(none);
        c3.pay(1000);
    }
}