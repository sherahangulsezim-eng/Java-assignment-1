package store;

public class Customer {
    private String name;
    private double money;
    private int bonus;

    // Бос конструктор
    public Customer() {
        this.name = "Guest";
        this.money = 0.0;
        this.bonus = 0;
    }

    // Параметрлі конструктор
    public Customer(String name, double money, int bonus) {
        this.name = name;
        this.money = money;
        this.bonus = bonus;
    }

    // Getters және Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getMoney() {
        return money;
    }

    public void setMoney(double money) {
        if (money >= 0) {
            this.money = money;
        }
    }

    public int getBonus() {
        return bonus;
    }

    public void setBonus(int bonus) {
        this.bonus = bonus;
    }

    // Мән қайтаратын әдіс (ақшасы жете ме, соны тексереді)
    public boolean hasEnoughMoney(double cost) {
        return money >= cost;
    }

    // Күйді өзгертетін әдіс (шотқа ақша қосады)
    public void addMoney(double amount) {
        if (amount > 0) {
            money = money + amount;
        }
    }

    public void showInfo() {
        System.out.println("Customer: " + name + ", Money: $" + money + ", Bonus: " + bonus);
    }
}
