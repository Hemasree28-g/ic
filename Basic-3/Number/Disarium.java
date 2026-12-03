public class Disarium {
    public static void main(String[] args) {

        int num = 135;
        int temp = num;

        int count = 0;
        int sum = 0;

        while (temp > 0) {
            count++;
            temp = temp / 10;
        }

        temp = num;

        while (temp > 0) {

            int digit = temp % 10;

            int power = 1;

            for (int i = 1; i <= count; i++) {
                power = power * digit;
            }

            sum = sum + power;

            count--;
            temp = temp / 10;
        }

        if (sum == num) {
            System.out.println(num + " is a Disarium Number");
        } else {
            System.out.println(num + " is not a Disarium Number");
        }
    }
}