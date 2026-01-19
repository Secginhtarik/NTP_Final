package ntp;

import java.util.ArrayList;
import java.util.List;

abstract class Product {

    private int id;
    private String isim;
    private double fiyat;

    public Product(int id, String isim, double price) {
        this.id = id;
        this.isim = isim;
        this.fiyat = price;
    }


    public String getIsim() {
        return isim; }

    public double getPrice() {
        return fiyat; }


    @Override
    public String toString() {
        return isim + " (" + fiyat + " TL)";
    }
}

        class Elektronik extends Product {
            public Elektronik(int id, String name, double price) {
                 super(id, name, price);
        }
    }

        class Kitap extends Product {
            public Kitap(int id, String name, double price) {
                 super(id, name, price);
    }
}



        class Giyim extends Product {
            public Giyim(int id, String name, double price) {
                super(id, name, price);
            }
        }
        class Customer {
            private String ad;
            private ShoppingCart cart;

public Customer(String ad) {
            this.ad = ad;
            this.cart = new ShoppingCart();
        }

        public ShoppingCart getCart() {
            return cart; }

        public String getAd() {
            return ad; }
    }

class ShoppingCart {

        private List<Product> urunler = new ArrayList<>();


        public void addProduct(Product product) {
            urunler.add(product);
            System.out.println(product.getIsim() + " sepete eklendi.");
        }


        public double calculateTotal() {

            double total = 0;

            for (Product p : urunler) {
                total += p.getPrice();
            }
            return total;
        }


        public List<Product> getUrunler() {
            return urunler;
        }
    }


