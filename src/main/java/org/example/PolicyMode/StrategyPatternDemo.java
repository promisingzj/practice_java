package org.example.PolicyMode;

// 主类
public class StrategyPatternDemo {
    public static void main(String[] args) {
        ShoppingCart cart = new ShoppingCart();

        // 使用信用卡支付
        cart.setPaymentStrategy(new CreditCardStrategy("1234567890123456", "123", "12/25"));
        cart.checkout(1000.0);

        System.out.println("------------------------");

        // 使用支付宝支付
        cart.setPaymentStrategy(new AlipayStrategy("example@example.com"));
        cart.checkout(500.0);

        System.out.println("------------------------");

        // 使用微信支付
        cart.setPaymentStrategy(new WechatPayStrategy());
        cart.checkout(300.0);
    }
}    