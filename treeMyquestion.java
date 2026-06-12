package sigmaDSA;

public class treeMyquestion {
    static class node{
        int data;
        node left;
        node right;
        node(int data){
            this.data = data;
            this.left= null;
            this.right=null;
        }

    }
    static class tree {
        static int idx = -1;

        public static node add(int data[]) {
            idx++;
            if (data[idx] == -1) {
                return null;
            }
          node newNode = new node(data[idx]);
            newNode.left = add(data);
            newNode.right = add(data);
            return newNode;
        }
        static String s="";

        public static boolean path(node n ,int i){
            if(n==null){
                return false;
            }
            if(n.data==i){
                return true;
            }
           if(path(n.left,i)){
               s="l"+s;
               return true;
           }
           if(path(n.right,i)){
               s="r"+s;
               return true;
           }
            return false;
        }

        }
    public static void main(String[] args) {
        int data[]={1,2,4,-1,-1,5,-1,-1,3,-1,6,-1,-1};
       tree newTree = new tree();
        node roo = newTree.add(data);

newTree.s ="";
        newTree.path(roo,6);
        System.out.println(newTree.s);
    }
}
