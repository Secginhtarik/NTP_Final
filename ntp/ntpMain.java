package ntp;

public class ntpMain {

    public static void main(String[] args) {

        Product laptop = new Elektronik(101, "MacBook Pro", 45000);
        Product kitap = new Kitap(201, "Java ile Nesne Yönelimli Programlama", 350);
        Product tshirt = new Giyim(301, "Polo Yaka Tişört", 600);
        Product kulaklik = new Elektronik(102, "Bluetooth Kulaklık", 1200);


        Customer musteri1 = new Customer("Tarik");

        musteri1.getCart().addProduct(laptop);
        musteri1.getCart().addProduct(kitap);
        musteri1.getCart().addProduct(tshirt);
        musteri1.getCart().addProduct(kulaklik);

        System.out.println("Sepet Ara Toplam: " + musteri1.getCart().calculateTotal() + " TL");

        PaymentMethod odemeYontemi = new KrediKarti();

        Order siparis1 = new Order(musteri1, odemeYontemi);

        siparis1.processOrder();

        Customer musteri2 = new Customer("Eren");
        musteri2.getCart().addProduct(new Kitap(205, "Sefiller", 250));
        musteri2.getCart().addProduct(new Giyim(305, "Kot Pantolon", 900));

        Order siparis2 = new Order(musteri2, new Nakit());
        siparis2.processOrder();
    }
}