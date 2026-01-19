package ntp;

import java.util.List;


interface PaymentMethod {
    void pay(double amount);
}

class KrediKarti implements PaymentMethod {
    @Override
    public void pay(double amount) {
        System.out.println("Kredi Kartı ile " + amount + " TL ödeme alındı.");
    }
}

class Nakit implements PaymentMethod {
    @Override
    public void pay(double amount) {
        System.out.println("Nakit olarak " + amount + " TL tahsil edildi.");
    }
}

class Havale implements PaymentMethod {
    @Override
    public void pay(double amount) {
        System.out.println("Banka havalesi ile " + amount + " TL hesabımıza ulaştı.");
    }
}


class Order {

    private Customer customer;
    private List<Product> products;
    private double totalAmount;
    private PaymentMethod paymentMethod;

    public Order(Customer customer, PaymentMethod paymentMethod) {
        this.customer = customer;
        this.paymentMethod = paymentMethod;


        this.products = customer.getCart().getUrunler();
        this.totalAmount = customer.getCart().calculateTotal();
    }

    public void processOrder() {

        if (products.isEmpty()) {
            System.out.println("Sepetiniz boş, sipariş oluşturulamadı.");
            return;
        }

        paymentMethod.pay(totalAmount);
        generateInvoice();
    }

    public void generateInvoice() {
        System.out.println("FATURA");
        System.out.println("Müşteri Adı : " + customer.getAd());
        System.out.println("Satın Alınan Ürünler:");

        for (Product p : products) {
            System.out.println("- " + p.getIsim() + " : " + p.getPrice() + " TL");
        }
        System.out.println("TOPLAM TUTAR  : " + totalAmount + " TL");
        System.out.println("Ödeme Yöntemi : " + paymentMethod.getClass());

    }
}