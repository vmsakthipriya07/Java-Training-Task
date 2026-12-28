package Day12Task;
import java.util.Scanner;
public class SmartWater{
    static int calculateRefill(int water, int refill) {
        int space = 100 - water;
        if (refill > space) {
            return space;
        }
        else {
            return refill;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int water = sc.nextInt();
        int days = sc.nextInt();
        int consumption = sc.nextInt();
        int threshold = sc.nextInt();
        int refill = sc.nextInt();
        int count = 0;
        for (int i = 1; i <= days; i++) {
            water = water - consumption;
            if (water <= threshold) {
                int addedWater = calculateRefill(water, refill);
                water = water + addedWater;
                count++;
            }
        }
        System.out.println(water);
        System.out.println(count);
        sc.close();
    }
}

