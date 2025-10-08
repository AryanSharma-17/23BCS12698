import java.util.*;

public class SumOfIntegersAutoboxing {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> numbers = new ArrayList<>();
        System.out.println("Enter integers separated by space:");
        String input = sc.nextLine();
        String[] parts = input.split(" ");
        for (String part : parts) {
            int num = Integer.parseInt(part);
            numbers.add(num);
        }
        int sum = 0;
        for (Integer number : numbers) {
            sum += number;
        }
        System.out.println("Sum of entered integers: " + sum);
        sc.close();
    }
}
