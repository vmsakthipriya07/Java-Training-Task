public class TextEditor{
    public static void main(String[] args) {
        String str = "Java is a powerful programming language";
        int i = str.length() - 1;
        while (i >= 0 && str.charAt(i) != ' ') {
            i--;
        }
        String result = str.substring(0, i);
        System.out.println(result);
    }
}
