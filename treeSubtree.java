package sigmaDSA;

import java.util.ArrayList;

class node{
  int data;
     node left;
    node right;
    node(int data){
        this.data = data;
        this.left = null;
        this.right = null;

    }

}
class tree{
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

}


public class treeSubtree {
    public static boolean isIdentical(node tree,node subtree){
        if(tree==null&&subtree==null){
            return true;
        }
        else if(tree==null||subtree==null||tree.data!=subtree.data){
            return false;
        }
        if(!isIdentical(tree.left,subtree.left)){
            return false;
        }
        if(!isIdentical(tree.right,subtree.right)){
            return false;
        }
        return true;
        }
    public static boolean subtreeornot(node tree,node subtree){
        if(subtree==null){
            return false;
        }
        if(subtree.data == tree.data){
            if(isIdentical(tree,subtree)){
                return true;
            }
        }
        return subtreeornot(tree.left,subtree)||subtreeornot(tree.right,subtree);
    }
public static boolean path(node n ,int n1,ArrayList<node>list){
        if(n==null){
            return false;
        }
        list.add(n);
        if(n.data==n1){
            return true;
        }
        boolean foundLeft = path(n.left,n1,list);
        boolean foundRight =path(n.right,n1,list);
        if(foundLeft||foundRight){
            return true;
        }
        list.remove(list.size()-1);
        return false;

}
    public static node  minAncecteor(node n,int n1,int n2){
        ArrayList<node> list1 = new ArrayList<>();
        ArrayList<node>list2 = new ArrayList<>();

        path(n,n1,list1);
        path(n,n2,list2);
        int i =0 ;
        for(;i<list1.size()&&i<list2.size();i++){
            if(list1.get(i)!=list2.get(i)){
                break;
            }
        }
        return list1.get(i-1);
    }

    //1st ancestor approach 2;
    public static node ancestor2(node n , int n1,int n2){
        if(n==null){
            return null;
        }
        if(n.data==n1||n.data==n2){
            return n;
        }
        node leftlca = ancestor2(n.left,n1,n2);
        node rightlca = ancestor2(n.right,n1,n2);
        if(rightlca ==null){
            return leftlca;
        }
        if(leftlca==null){
            return rightlca;
        }
        return n;
    }



    public static void main(String[] args) {
        int data[]={1,2,4,-1,-1,5,-1,-1,3,-1,6,-1,-1};
       tree newTree = new tree();
        node root = newTree.add(data);

        node n = new node(2);
        n.left = new node(4);
        n.right = new node(5);

        System.out.println(subtreeornot(root,n));

        System.out.println(minAncecteor(root,4,6).data);
        //means 1st common ancestor of 4,2 is 1;

        //2nd approac
        System.out.println(ancestor2(root,4,6).data);
    }
}
