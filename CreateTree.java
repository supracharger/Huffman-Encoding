import java.util.*;

// static class creates the Binary Tree for the Hoffman encoding. Higher frequencies letters have a higher priority in the tree than lesser frequencies letters.
class CreateTree{
	// Creates the Binary Tree for Hoffman encoding using the frequency HashMap, & the 'text' to check the Tree has the right counts.
	public static Node Create(HashMap<String, Integer> freqs, String text){
		// Create a Priority Que in ASC order of letter frequencies
		ArrayList<Map.Entry<String, Integer>> que = createPriorityQue(freqs);
		// Create level & nextLevel to BFS through the tree
		ArrayList<Node> level, nextLevel;
		level = new ArrayList<>();
		nextLevel = new ArrayList<>();
		// Create a basic tree with a root node and left & right connector nodes
		Node root = new Node();
		root.left = new Node();
		root.right = new Node();
		// Add nodes to 'level' to BFS through the tree
		level.add(root.left);
		level.add(root.right);
		int n = que.size() - 1;		// index starting at the highest freq
		int li = 0;					// index to level for BFS
		// Loop while there are values in the que & the the freq > 1
		while (n >=0 && que.get(n).getValue() > 1){
			Node node = level.get(li);	// Get the next node
			// Get the next que entry with freq>1
			Map.Entry<String, Integer> entry = que.get(n);
			// Add the freq>1 letter to make it a higher priority
			node.left = new Node(entry.getKey(), entry.getValue());
			// Just add a connector node to the right of the node
			node.right = new Node();
			// Include the connector node to connect to
			nextLevel.add(node.right);
			n--;	// dec to next highest que entry
			li++;	// inc to next node in level
			// If there are no more nodes in level
			if (li >= level.size()){
				li = 0;					// Rest
				level = nextLevel;		// Move to next level
				nextLevel = new ArrayList<>();
			}
		}
		//// Add as many nodes as you can in the level, giving room for next level if need be. These que entries now have a freq==1
		// Loop until no more que entries
		while (n >= 0){
			//Number of nodes that currently could be added on next level
			int nodesAvail = nextLevel.size() * 2;
			// Number of Que Entries
			int entriesLeft = n + 1;
			// 
			int nodesNow = Math.max((level.size()-li-1) * 2, 0);
			if (li < level.size())
				nodesNow += (level.get(li).left==null) ? 2 : 1;
			// Number of connecting Nodes that need to be on this level to make the smallest tree possible
			int connectNodes = (int)Math.ceil(Math.max(entriesLeft-nodesAvail-nodesNow, 0) / 2.0);
			// Add each connecting node calculated to the level
			for(int i=0; i<connectNodes; i++){
				// If no more nodes in level: stop adding
				if (li >= level.size()) break;
				Node node = new Node();		// Connecting node
				nextLevel.add(node);		// Add child node to next level
				// if left node==null add node to node.left
				if (level.get(li).left == null)
					level.get(li).left = node;
				// Only right node can be added, add to node.right & inc to next node on level
				else{
					level.get(li).right = node;
					li++;		// inc to next node on level
				}
			}
			// loop while there are que entries left, & we are still on level
			while (n >= 0 && li < level.size()){
				// Get next que entry
				Map.Entry<String, Integer> entry = que.get(n);
				// Create leaf node for letter and count
				Node node = new Node(entry.getKey(), entry.getValue());
				// Move to next que entry
				n--;
				// if left node==null add note to node.left
				if (level.get(li).left == null)
					level.get(li).left = node;
				// Only right node can be added, add to node.right & inc to next node on level
				else{
					level.get(li).right = node;
					li++;
				}
			}
			// Get Ready for next Layer
			level = nextLevel;
			nextLevel = new ArrayList<>();
			li = 0;		// Reset
		}
		// Update the Counts for the tree
		int count = updateCount(root);
		// if tree count does not equal text.length(): tree was not calc properly: Display error
		if (count != text.length())
			System.out.printf("ERROR!: TreeCount(%d)!=text(%d) for: %s", count, text.length(), text);
		// Return root of Binary Tree
		return root;
	}

	// Recursive function to update the counts on the connecting nodes
	static int updateCount(Node node){
		// If no node: return count== 0
		if (node == null) return 0;
		// If there is a letter of the node: return the frequency of that letter
		else if (node.getLetter() != null)
			return node.getCount();
		// Recursively get the count of the left nodes
		int cnt = updateCount(node.left);
		// Recursively get the count of the right nodes
		cnt += updateCount(node.right);
		// Set the count to the connecting node for left and right branches
		node.setCount(cnt);
		// Return the count of the branches
		return cnt;
	}

	// Create Priority que of letter frequencies. Sort by frequencies in ASC order.
	static ArrayList<Map.Entry<String, Integer>> createPriorityQue(HashMap<String, Integer> freqs){
		// Create Que in HashMap
		ArrayList<Map.Entry<String, Integer>> que = new ArrayList<>(freqs.entrySet());
		// Sort by letter frequencies in ASC order.
		Collections.sort(que, new Comparator<Map.Entry<String, Integer>> (){
			public int compare(Map.Entry<String, Integer> o1, Map.Entry<String, Integer> o2){
				return o1.getValue().compareTo(o2.getValue());
			}
		});
		// Return the priority Que
		return que;
	}
}