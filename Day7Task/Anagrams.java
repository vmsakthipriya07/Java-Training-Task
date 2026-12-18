import java.util.Arrays;
public class Anagrams {
    public static void main(String[] args) {
        String s1 = "Dormitory";
        String s2 = "Dirty room";
        s1 = s1.toLowerCase().replace(" ", "");
        s2 = s2.toLowerCase().replace(" ", "");
        char[] a = s1.toCharArray();
        char[] b = s2.toCharArray();
        Arrays.sort(a);
        Arrays.sort(b);
        if (Arrays.equals(a, b)) {
            System.out.println("Both sentences are Anagrams");
        } else {
            System.out.println("Both sentences are not Anagrams");
        }
    }
}
