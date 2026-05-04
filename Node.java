// The Node class for the Binary Tree. It contains a letter if a leaf node, and a count. It also holds the pointers for 'left' and 'right' nodes
class Node{
	String _letter;
	int _cnt;
	public Node left, right;

	public Node(){}
	public Node(String letter, int count){
		_letter = letter;
		_cnt = count;
	}

	// Get the letter
	public String getLetter(){return _letter; }

	// Get the letter count
	public int getCount(){return _cnt; }
	// Set the letter count
	public void setCount(int count){ _cnt = count;}
}