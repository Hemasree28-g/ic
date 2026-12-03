public class Smithnumber {

    public static void main(String[] args) {

        int num = 666;
        int temp = num;

        int digitSum = 0;
        int factorSum = 0;

        while (temp > 0) {
            digitSum = digitSum + temp % 10;
            temp = temp / 10;
        }

        temp = num;

        for (int i = 2; i <= temp; i++) {

            while (temp % i == 0) {

                int n = i;

                while (n > 0) {
                    factorSum = factorSum + n % 10;
                    n = n / 10;
                }

                temp = temp / i;
            }
        }

        if (digitSum == factorSum && num > 1) {
            System.out.println(num + " is a Smith Number");
        } else {
            System.out.println(num + " is not a Smith Number");
        }
    }
}