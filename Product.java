package store;

public class Product {
    // 1. Private өрістер (сырттан ешкім тікелей өзгерте алмайды)
    private String name;
    private double price;
    private int quantity;
    private boolean inStock;

    // Static өріс (барлық тауарларды санайтын ортақ есептегіш)
    private static int count = 0;

    // 2. Бос конструктор (әдепкі мәндер береді)
    public Product() {
        this.name = "No name";
        this.price = 0.0;
        this.quantity = 0;
        this.inStock = false;
        count++; // Жаңа тауар ашылған сайын 1 қосылады
    }

    // 3. Параметрлі конструктор (деректерді бірден толтырады)
    public Product(String name, double price, int quantity, boolean inStock) {
        this.name = name;
        setPrice(price); // Бағаны тексеріп барып қояды
        this.quantity = quantity;
        this.inStock = inStock;
        count++;
    }

    // 4. Getters (мәнді оқу) және Setters (мәнді өзгерту)
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    // Валидациясы бар Setter (теріс баға қоюға болмайды)
    public void setPrice(double price) {
        if (price >= 0) {
            this.price = price;
        } else {
            System.out.println("Price cannot be negative!");
        }
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public boolean isInStock() {
        return inStock;
    }

    public void setInStock(boolean inStock) {
        this.inStock = inStock;
    }

    // 5. Мән қайтаратын әдіс (барлық тауардың жалпы құнын есептейді)
    public double getTotalPrice() {
        return price * quantity;
    }

    // 6. Күйді өзгертетін әдіс (бағаны 10 теңгеге/долларға арзандатады)
    public void reducePrice(double discount) {
        if (price >= discount) {
            price = price - discount;
        }
    }

    // 7. Static әдіс (неше тауар құрылғанын қайтарады)
    public static int getCount() {
        return count;
    }

    public void showInfo() {
        System.out.println(name + " - $" + price + " (Qty: " + quantity + ", In stock: " + inStock + ")");
    }
}
