package pl.ffWorkApp.money;

import java.math.BigDecimal;

public class MoneyTest {
    static void main(String[] args) {
        testMoneyCreation();
        testMoneyRounding();
        testNegativeAmount();
        testAddingMoney();
        testSubtractingMoney();
        testSubtractingMoreThanAmount();
        testMultiplyingWithBigDecimal();
        testMultiplyingWithDouble();
        testApplyingDiscount();
        testIllegalDiscount();
        testComparingMoney();
    }

    private static void testComparingMoney() {
        System.out.println("\n* Comparing Money Objects Test *");
        Money a = Money.of("1000");
        Money b = Money.of("2000");
        Money c = Money.of("2000");
        System.out.println(a + " compareTo " + b + " = " + a.compareTo(b));
        System.out.println(b + " compareTo " + c + " = " + b.compareTo(c));
        System.out.println(c + " compareTo " + a + " = " + c.compareTo(a));
        System.out.println(a + " equals " + b + " = " + a.equals(b));
        System.out.println(b + " equals " + c + " = " + b.equals(c));
        System.out.println("HashCode test: " + b.hashCode() + " == " + c.hashCode());
    }

    private static void testIllegalDiscount() {
        System.out.println("\n* Applying Illegal Discount Test *");
        Money amount = Money.of("1000");
        BigDecimal illegalDiscount = new BigDecimal("200");
        try {
            amount.applyDiscount(illegalDiscount);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void testApplyingDiscount() {
        System.out.println("\n* Applying Discount Test *");
        Money amount = Money.of("1000");
        BigDecimal discount = new BigDecimal("25");
        Money result = amount.applyDiscount(discount);
        System.out.println(amount + " with " + discount + "% discount = " + result);
    }

    private static void testMultiplyingWithDouble() {
        System.out.println("\n* Multiplying Money With Double Test *");
        Money amount = Money.of("100");
        double multiplier = 3.0;
        Money result = amount.multiply(multiplier);
        System.out.println(amount + " * " + multiplier + " = " + result);
    }

    private static void testMultiplyingWithBigDecimal() {
        System.out.println("\n* Multiplying Money With BigDecimal Test *");
        Money amount = Money.of("100");
        BigDecimal multiplier = new BigDecimal("100");
        Money result = amount.multiply(multiplier);
        System.out.println(amount + " * " + multiplier + " = " + result);
    }

    private static void testSubtractingMoreThanAmount() {
        System.out.println("\n* Subtracting More Than Amount Test *");
        Money a = Money.of("100");
        Money b = Money.of("200");
        try {
            a.subtract(b);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void testSubtractingMoney() {
        System.out.println("\n* Subtracting Money Test *");
        Money a = Money.of("200");
        Money b = Money.of("100");
        Money result = a.subtract(b);
        System.out.println(a + " - " + b + " = " + result);
    }

    private static void testAddingMoney() {
        System.out.println("\n* Adding Money Test *");
        Money a = Money.of("100");
        Money b = Money.of("200");
        Money result = a.add(b);
        System.out.println(a + " + " + b + " = " + result);
    }

    private static void testNegativeAmount() {
        System.out.println("\n* Negative Amount Test *");
        try {
            Money.of("-50");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void testMoneyRounding() {
        System.out.println("\n* Money Rounding Test *");
        Money rounded = Money.of("123.456");
        System.out.println("Rounded amount: " + rounded);
    }

    private static void testMoneyCreation() {
        System.out.println("\n* Money Creation Test *");
        Money money = Money.of("299.99");
        System.out.println("Created amount: " + money);
    }
}