package org.example.PolicyMode;

// 具体策略类：支付宝支付
class AlipayStrategy implements PaymentStrategy {
    private String email;

    public AlipayStrategy(String email) {
        this.email = email;
    }

    @Override
    public void pay(double amount) {
        System.out.println("使用支付宝支付：" + amount + "元");
        System.out.println("支付宝账户：" + email);
    }
}
