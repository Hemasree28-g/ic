package set2;
public class Task6 {
    public static void main(String[] args) {
        String s = "swiss";
        int[] freq = new int[256];
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i)]++;
        }
        char result = '\0';
        for (int i = 0; i < s.length(); i++) {
            if (freq[s.charAt(i)] == 1) {
                result = s.charAt(i);
                break;
            }
        }
        if (result != '\0') {
            System.out.println("First Non-Repeating: " + result);
        } else {
            System.out.println("No Non-Repeating Character");
        }
    }
}
