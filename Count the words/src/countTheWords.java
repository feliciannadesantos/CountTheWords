import java.util.Scanner;
public class countTheWords
	{
		static Scanner userStringInput = new Scanner(System.in);
		public static void main(String[] args)
			{
				System.out.println("Enter sentence.");
				String sentence = userStringInput.nextLine();
				String[] words = sentence.split(" ");
				
				
				System.out.println("There are " + words.length + " words in the sentence");
			}

	}
