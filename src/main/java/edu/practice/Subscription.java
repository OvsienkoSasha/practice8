package edu.practice;

public class Subscription {
    private final int monthlyPrice;

    public Subscription() {
        this(199);
    }

    public Subscription(int monthlyPrice) {
        this.monthlyPrice = monthlyPrice;
    }

    public double price(int months) {
        if (months < 1 || months > 12) {
            throw new IllegalArgumentException("Кількість місяців має бути від 1 до 12: " + months);
        }
        double total = monthlyPrice * months;
        if (months >= 6) {
            total *= 0.90;
        }
        return total;
    }
}
