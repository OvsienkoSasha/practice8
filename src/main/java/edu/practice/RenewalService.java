package edu.practice;

public class RenewalService {
    private final PriceList priceList;
    private final EmailSender emailSender;

    public RenewalService(PriceList priceList, EmailSender emailSender) {
        this.priceList = priceList;
        this.emailSender = emailSender;
    }

    public double renew(String email, int months) {
        double total = new Subscription(priceList.monthlyPrice()).price(months);
        emailSender.send(email, "Квитанція: " + total + " грн");
        return total;
    }
}
