import java.util.Scanner;

/*	Author: Andrew Quaife
	Description: Encode Text using Hoffman Binary Encoding using a Binary Tree. Decode text to make sure it equals the encoded text. Also, displays the ASCII-7, ASCII-8, and Hoffman encoding size.
*/

class Main {
  public static void main(String[] args) {
	// Encode & Decode "Andrew" in Hoffman Encoding
	display("Andrew");
	// Encode & Decode "Hello world!" in Hoffman Encoding
    display("Hello world!");
	// Encode & Decode "Quaife" in Hoffman Encoding
	display("Quaife");

	// Scanner to read in text
	Scanner input = new Scanner(System.in);
	///// Try user inputted text to Hoffman Encoding & Decoding
	// Loop Forever
	while (true){
		System.out.print("\nTry your own text: ");
		display(input.nextLine());
	}
  }

	// Display the encoding, decoding, and sizes of the inputted text
	public static void display(String text){
		// Display the text
		System.out.println("\nText: " + text);
		// Encode using Hoffman Encoding
		Hoffman hoff = new Hoffman(text);
		String encoded = hoff.encode();
		// Display Encoding
		System.out.println("Encoded: " + encoded);
		// Decode the encoding with the Binary Tree
		String decoded = Hoffman.decode(encoded, hoff.getTree());
		// Display decoded text
		System.out.println("Decoded: " + decoded);
		// Display ASCII-7 size
		System.out.printf("ASCII-7 size: %d bits\n", text.length() * 7);
		// Display ASCII-8 size
		System.out.printf("ASCII-8 size: %d bits\n", text.length() * 8);
		// Display Hoffman Encoding size
		System.out.printf("Hoffman Encoding size: %d bits\n", encoded.length());
	}
}