interface Payment {
    void pay(double amount);
}

class UpiPayment implements Payment {
    @Override
    public void pay(double amount) {
        System.out.println("Paid using UPI: " + amount);
    }
}

class CreditCardPayment implements Payment {
    @Override
    public void pay(double amount) {
        System.out.println("Paid using Credit Card: " + amount);
    }
}

class NetBankingPayment implements Payment {
    @Override
    public void pay(double amount) {
        System.out.println("Paid using Net Banking: " + amount);
    }
}

public class Shopping {
    public static void main(String[] args) {
        Payment paymentMethod = new UpiPayment();
        paymentMethod.pay(1000.0);

        paymentMethod = new CreditCardPayment();
        paymentMethod.pay(2000.0);

        paymentMethod = new NetBankingPayment();
        paymentMethod.pay(1500.0);
    }

}