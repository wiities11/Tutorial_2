import java.util.ArrayList;
import java.util.Scanner;

public class highttolow {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> numbers = new ArrayList<>();

        while (true) {
            System.out.print("Enter the number : ");
            String input = sc.nextLine();

            if (input.isEmpty()) {
                break;
            }

            numbers.add(Integer.parseInt(input));
        }

        boolean swapped;

        for (int i = 0; i < numbers.size() - 1; i++) {
            swapped = false;

            for (int j = 0; j < numbers.size() - 1 - i; j++) {
                if (numbers.get(j) < numbers.get(j + 1)) {
                    int temp = numbers.get(j);
                    numbers.set(j, numbers.get(j + 1));
                    numbers.set(j + 1, temp);
                    swapped = true;
                }
            }

            if (!swapped) {
                break;
            }
        }

        System.out.println("Sorted Array is: " + numbers);
    }
}

