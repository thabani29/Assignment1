package Question2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
public class DivisibleByFive {

		public static void main(String[] args) {
			List<Integer> numbers = new ArrayList<>(Arrays.asList(1,4,5,20,30,6));
			System.out.println("The numbers that are divisible by 5 are: ");
			numbers.stream()
			.filter(n -> n % 5 == 0)
			.forEach(System.out::println);
			
	}
}
