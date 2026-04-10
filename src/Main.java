import java.util.Random;

class Task2 {
    public static void main(String[] args) {

        Random random = new Random();

        int[] numbers = new int[10];

        numbers[0] = random.nextInt(100) + 1;
        numbers[1] = random.nextInt(100) + 1;
        numbers[2] = random.nextInt(100) + 1;
        numbers[3] = random.nextInt(100) + 1;
        numbers[4] = random.nextInt(100) + 1;
        numbers[5] = random.nextInt(100) + 1;
        numbers[6] = random.nextInt(100) + 1;
        numbers[7] = random.nextInt(100) + 1;
        numbers[8] = random.nextInt(100) + 1;
        numbers[9] = random.nextInt(100) + 1;

        System.out.println("The array contains:");
        for (int num : numbers) {
            System.out.println(num);
        }

        int min = numbers[0];
        int max = numbers[0];

        for (int i = 0; i < numbers.length; i++) {

            if (numbers[i] < min) {
                min = numbers[i];
            }

            if (numbers[i] > max) {
                max = numbers[i];
            }

        }

        System.out.println("The smallest number is: " + min);
        System.out.println("The biggest number is: " + max);

    }
}