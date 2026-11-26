/*
// Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

class Solution {
    public Node cloneGraph(Node node) {
        Queue<Node> q = new LinkedList<>();
        HashMap<Node, Node> map = new HashMap<>();

        if(node==null){
            return null;
        }

        Node head = new Node(node.val);
        map.put(node, head);
        q.offer(node);

        while(!q.isEmpty()){
            Node curr = q.poll();

            for(Node neighbour: curr.neighbors){
                if(!map.containsKey(neighbour)){
                    map.put(neighbour, new Node(neighbour.val));
                    q.offer(neighbour);
                }

                map.get(curr).neighbors.add(map.get(neighbour));
            }
        }

        return head;
    }
}