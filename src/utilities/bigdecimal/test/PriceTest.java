package utilities.bigdecimal.test;

import utilities.bigdecimal.domain.PriceCalculator;

import java.math.BigDecimal;

public class PriceTest {
    public static void main(String[] args) {

        String price = "19.90";
        int quantity = 3;
        String discount = "10";

        BigDecimal purchaseTotal = PriceCalculator.total(price, quantity);
        System.out.println("Total: " + purchaseTotal);
        BigDecimal totalWithDiscount = PriceCalculator.applyDiscount(purchaseTotal, discount);
        System.out.println("With discount: " + totalWithDiscount);
    }

}
