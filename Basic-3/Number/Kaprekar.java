public class Kaprekar{
    public static void main(String[] args) {

        int num = 45;
        int square = num * num;

        int temp = square;
        int count = 0;

        while (temp > 0) {
            count++;
            temp = temp / 10;
        }

        int divisor = (int) Math.pow(10, count / 2);

        int right = square % divisor;
        int left = square / divisor;

        if (left + right == num) {
            System.out.println(num + " is a Kaprekar Number");
        } else {
            System.out.println(num + " is not a Kaprekar Number");
        }
    }
}