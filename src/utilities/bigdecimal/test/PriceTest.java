package utilities.bigdecimal.test;

import utilities.bigdecimal.domain.PriceCalculator;

import java.math.BigDecimal;

//1. crie variáveis para os dados: o preço `"19.90"`, a quantidade `3` e o desconto `"10"`; // variaveis com double mesmo? nao especificou
//2. chame o `total` com o preço e a quantidade, e guarde o resultado; nao tenho nenhum metodo total, so se eu calcular as variaveis acima
//3. chame o `applyDiscount` com esse total e o desconto, e guarde;
//4. imprima os dois:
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
