import java.util.*;


// Encodes & Decodes the text using Hoffman encoding. In the class it creates a frequency hashmap, Binary Tree, & encoded Binary Map.
class Hoffman{
	HashMap<String, Integer> _freq;
	Node _root;
	String _text;

	// From the text it creates a letter frequency HashMap & Creates the Binary Tree
	public Hoffman(String text){
		_text = text;
		// Create the letter frequency HashMap
		_freq = GetFreq(text);
		// Creates the binary Tree from the frequency HashMap. Higher frequencies have a higher order in the tree
		_root = CreateTree.Create(_freq, text);
	}

	// Encodes the text into a binary format.
	public String encode(){
		// Creates a HashMap for all letters in the tree with the coresponding binary for that letter
		HashMap<String, String> encodeMap = createEncodeDict(_root);
		// Encodes the text to binary using a HashMap
		String encoded = "";
		for(int i=0; i<_text.length(); i++)
			// Get the binary code from the HashMap for the given letter.
			encoded += encodeMap.get(String.valueOf(_text.charAt(i)));
		return encoded;
	}

	// Decodes the encoded text using the text encoding, and the Binary Tree
	public static String decode(String encoding, Node root){
		///// Convert string text into a string array of characters. Then, reverse the list so items are fast to remove
		ArrayList<String> encode = new ArrayList<>();
		// Convert string text into a string array of characters.
		for(int i=0; i<encoding.length(); i++)
			encode.add(String.valueOf(encoding.charAt(i)));
		// Reverse the list so items are fast to remove
		Collections.reverse(encode);
		///// Decode the text
		String text = "";
		try {
			// Loop until there is no more encoding to decode
			while (encode.size() > 0){
				// Concat each letter from the encoding
				text += decode(encode, root);
			}
		// Error with Encoding, text not found
		} catch (Exception e) {
			return "[Not Found]";
		}
		return text;
	}

	// A Recursive function to trace through the binary tree to find the letters of the encoding
	static String decode(ArrayList<String> encode, Node node)
	throws Exception{
		// Error in encoding there should be a node here
		if (node == null) 
			throw new Exception();
		// Found the letter: return it recursively
		else if (node.getLetter() != null)
			return node.getLetter();
		// Error: there should be a letter at this node
		else if (encode.size() == 0) 
			throw new Exception();
		// Get the next binary value & remove it. Remove it from the end since the encoding is reversed
		int last = encode.size() - 1;
		String e = encode.get(last);
		encode.remove(last);
		// If binary value is "0" trace left of the tree until letter is found
		if (e.equals("0"))
			return decode(encode, node.left);
		// else binary values is "1" trace right of the tree until letter is found
		else
			return decode(encode, node.right);
	}

	// Create a HashMap with each letter in the tree with its coresponding binary value
	static HashMap<String, String> createEncodeDict(Node root){
		HashMap<String, String> map = new HashMap<>();
		// Recurse through the tree to find each letter with its coresponding binary value
		createEncodeDict(root, map, "");
		return map;
	}

	// Recursive function to add letters to the HashMap with its corrisponding binary value
	static void createEncodeDict(Node node, HashMap<String, String> map, String encoding){
		// Nothing in this direction of the tree
		if (node == null) return;
		// If leaf node with letter: add to HashMap the letter with its binary encoding
		else if (node.getLetter() != null){
			map.put(node.getLetter(), encoding);
			return;
		}
		// Trace left down the tree adding "0" to encoding text
		createEncodeDict(node.left, map, encoding + "0");
		// Trace right down the tree adding "1" to encoding text
		createEncodeDict(node.right, map, encoding + "1");
	}

	// Returns a HashMap for each letter: have the frequency of the letter
	static HashMap<String, Integer> GetFreq(String text){
		HashMap<String, Integer> freq = new HashMap<>();
		// Loop each character in text
		for(int i=0; i<text.length(); i++)
			{
				// Convert the character to string
				String c = String.valueOf(text.charAt(i));
				// Get prev frequency of the letter, if no letter default zero
				int cnt = freq.getOrDefault(c, 0);
				// Add to HashMap incrementing the frequency
				freq.put(c, cnt + 1);
			}
		return freq;
	}

	// Get the Binary Tree
	public Node getTree(){return _root;}
}