package store;

public class Order {
    private int id;
    private double price;
    private boolean paid;

    // Бос конструктор
    public Order() {
        this.id = 0;
        this.price = 0.0;
        this.paid = false;
    }

    // Параметрлі конструктор
    public Order(int id, double price, boolean paid) {
        this.id = id;
        this.price = price;
        this.paid = paid;
    }

    // Getters және Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price >= 0) {
            this.price = price;
        }
    }

    public boolean isPaid() {
        return paid;
    }

    public void setPaid(boolean paid) {
        this.paid = paid;
    }

    // Мән қайтаратын әдіс (төленгенін не төленбегенін айтады)
    public String checkStatus() {
        if (paid) {
            return "Order #" + id + " is PAID";
        } else {
            return "Order #" + id + " is NOT PAID";
        }
    }

    // Күйді өзгертетін әдіс (тапсырысты төленді деп белгілейді)
    public void payOrder() {
        this.paid = true;
        System.out.println("Order #" + id + " is now paid!");
    }
}
