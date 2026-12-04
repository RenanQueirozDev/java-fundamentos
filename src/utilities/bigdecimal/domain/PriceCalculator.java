package utilities.bigdecimal.domain;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class PriceCalculator {

   public static BigDecimal total(String unitPrice, int quantity) {
       BigDecimal price = new BigDecimal(unitPrice);
       BigDecimal units = BigDecimal.valueOf(quantity);
       BigDecimal total = price.multiply(units);
       return  total;
   }

   public static BigDecimal applyDiscount(BigDecimal amount, String percent) {
       BigDecimal percentual = new BigDecimal(percent);
       BigDecimal hundred = BigDecimal.valueOf(100);
       BigDecimal amountTimesPercent = amount.multiply(percentual);
       BigDecimal discount = amountTimesPercent.divide(hundred);
       BigDecimal discounted = amount.subtract(discount);
       BigDecimal rounded = discounted.setScale(2, RoundingMode.HALF_UP);
       return rounded;
   }
}
