package store;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Екі конструктормен тауар жасау
        Product p1 = new Product(); // Бос
        Product p2 = new Product("Phone", 500.0, 3, true); // Параметрлі

        // 2. Scanner арқылы пернетақтадан 1 тауар енгізу
        System.out.print("Enter product name: ");
        String name = scanner.nextLine();
        System.out.print("Enter price: ");
        double price = scanner.nextDouble();
        System.out.print("Enter quantity: ");
        int qty = scanner.nextInt();

        Product p3 = new Product(name, price, qty, true);

        // 3. Getter және Setter тексеру (өзгертуге дейін және кейін)
        System.out.println("\n--- Before Setter ---");
        p1.showInfo();

        p1.setName("Book");
        p1.setPrice(20.0);
        p1.setQuantity(10);
        p1.setInStock(true);

        System.out.println("--- After Setter ---");
        p1.showInfo();

        // 4. 3 тауардан тұратын массив және цикл (for)
        System.out.println("\n--- All Products in Array ---");
        Product[] products = {p1, p2, p3};

        for (int i = 0; i < products.length; i++) {
            products[i].reducePrice(5.0); // Әр тауардан 5 доллар түсіреміз
            products[i].showInfo();
            System.out.println("Total value: $" + products[i].getTotalPrice());
        }

        // 5. Customer және Order тексеру
        System.out.println("\n--- Customer & Order ---");
        Customer c1 = new Customer("Aibek", 100.0, 10);
        c1.addMoney(50.0);
        c1.showInfo();
        System.out.println("Can afford $120? " + c1.hasEnoughMoney(120.0));

        Order o1 = new Order(1, 120.0, false);
        System.out.println(o1.checkStatus());
        o1.payOrder();
        System.out.println(o1.checkStatus());

        // 6. Static әдісті шақыру
        System.out.println("\nTotal products created: " + Product.getCount());

        scanner.close();
    }
}
