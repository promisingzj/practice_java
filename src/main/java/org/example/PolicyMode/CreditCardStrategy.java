package org.example.PolicyMode;

// 具体策略类：信用卡支付
class CreditCardStrategy implements PaymentStrategy {
    private String cardNumber;
    private String cvv;
    private String expiryDate;

    public CreditCardStrategy(String cardNumber, String cvv, String expiryDate) {
        this.cardNumber = cardNumber;
        this.cvv = cvv;
        this.expiryDate = expiryDate;
    }

    @Override
    public void pay(double amount) {
        System.out.println("使用信用卡支付：" + amount + "元");
        System.out.println("卡号：" + cardNumber);
        System.out.println("验证信息：" + cvv + "，有效期：" + expiryDate);
    }
}
