import java.util.Scanner;
class Product {
    private int id, stock;
    private String name;
    private double price;
    Product(int id, String name, double price, int stock) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }
    int getId() {
        return id;
    }
    void display() {
        System.out.println(id+" "+name+" "+price+" "+stock);
    }
}
public class Ecommerce {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Product[] p = {
            new Product(1,"Laptop",50000,10),
            new Product(2,"Mobile",20000,15),
            new Product(3,"Shirt",1000,20)
        };
        Product[] cart = new Product[10];
        int count = 0;
        System.out.print("Enter Product Count: ");
        int n = sc.nextInt();
        if(n <= 0 || n > 10) {
            System.out.println("Invalid Selection");
        }
        else {
            for(int i=0; i<n; i++) {
                System.out.print("Enter Product ID: ");
                int id = sc.nextInt();
                boolean found = false;
                for(int j=0; j<3; j++) {
                    if(p[j].getId() == id) {
                        cart[count] = p[j];
                        count++;
                        found = true;
                        System.out.println("Added to Cart");
                        break;
                    }
                }
                if(!found) {
                    System.out.println("Product Not Found");
                }
            }
            System.out.println("\nYour Cart:");
            if(count == 0) {
                System.out.println("Cart Empty");
            }
            for(int i=0; i<count; i++) {
                cart[i].display();
            }
        }
        sc.close();
    }
}
