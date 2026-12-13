package set1;
public class Task7 {
    public static void main(String[] args) {
        String s = "banana";
        int[] freq = new int[256];
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i)]++;
        }
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (freq[ch] != 0) {
                System.out.print(ch + "=" + freq[ch] + " ");
                freq[ch] = 0;
            }
        }
    }
}
