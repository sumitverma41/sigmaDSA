package sigmaDSA;
import java.util.*;




public class treeDiffMethods {
    static class node{
        int data;
        node left;
        node right;
        node(int data){
            this.data=data;
            this.left=null;
            this.right = null;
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
        public static void traversePreorder(node n){
            node temp = n;
            if(temp==null){
                System.out.print(-1+",");
                return;
            }
            System.out.print(temp.data+",");
            traversePreorder(temp.left);
            traversePreorder(temp.right);
            //for inorder ->sout is in mid and for post order sout is in last

        }
           static Queue<node> q = new LinkedList<>();

        public static void levelOrederTraverse(node n){
            if(n == null){
                return;
            }
            q.add(n);
            q.add(null);
            while(!q.isEmpty()){
                node currNode = q.remove();
                if(currNode==null){
                    System.out.println();
                    if(q.isEmpty()){
                        break;
                    }
                    else{
                        q.add(null);
                    }
                }else{
                    System.out.print(currNode.data+" ");
                    if(currNode.left!=null){
                        q.add(currNode.left);
                    }
                    if(currNode.right!=null){
                        q.add(currNode.right);

                    }
                }
            }


        }

        static int lheight=0;
        static int rheight=0;
        public static int maxHeight(node n){
            if(n==null){
                return 0;
            }

                lheight=maxHeight(n.left);
                rheight=maxHeight(n.right);

            return Integer.max(lheight,rheight)+1;

        }
        static int lcount=0;
        static int rcount=0;
        public static int countNode(node n){
            if (n==null) return 0;
            lcount = countNode(n.left);
            rcount = countNode(n.right);
            return lcount+rcount+1;
        }
        public static int sumNode(node n){
            if(n==null) return 0;
            int lsum  = sumNode(n.left);
            int rsum  = sumNode(n.right);
            return lsum+rsum+n.data;
        }

//Diameter
        //Approach 1
        public static int diameter2(node n){
        if(n==null) return 0;
        int leftDia = diameter2(n.left);
        int lheight = maxHeight(n.left);
        int rightDia = diameter2(n.right);
        int rheight = maxHeight(n.right);
        int selfDia = lheight+rheight+1;
//diaheter through itself ,here 1 id for including its own node
        return Math.max(selfDia,Math.max(lheight,rheight));

        }

        public static void nthlevelTraverse(node n,int k,int level){

            if(n==null){
                return;
            }
            if(k==level){
                System.out.print(n.data+",");
                return;
            }
            nthlevelTraverse(n.left,k,level+1);
            nthlevelTraverse(n.right,k,level+1);

        }
    }

    //Diameter
//    Approach2
    static class  DiaInfo{
        int dia;
        int hei;
        public DiaInfo(int dia,int hei){
            this.dia = dia;
            this.hei=hei;
        }
        public static DiaInfo diameter(node n){
            if(n==null){
                return new DiaInfo(0,0);
            }
            DiaInfo leftInfo = diameter(n.left);
            DiaInfo rightInfo = diameter(n.right);
            int dia = Math.max(Math.max(leftInfo.dia,rightInfo.dia),leftInfo.hei+rightInfo.hei+1);
            int hei = Math.max(rightInfo.hei,leftInfo.hei)+1;
            return new DiaInfo(dia,hei);
        }

    }



    public static void main(String[] args) {
        int data[]={1,2,4,-1,-1,5,-1,-1,3,-1,6,-1,-1};
        tree newTree = new tree();
      node  root = newTree.add(data);
        System.out.println(root.data);
//        System.out.println(root.left.data);
//        System.out.println(root.left.left.left);
        System.out.print("pre order traversal->");
      newTree.traversePreorder(root);
        System.out.println();
      newTree.levelOrederTraverse(root);
        System.out.println();

        //max heightof tree
        System.out.println("Max height of tree is "+newTree.maxHeight(root));

        //count of nodes
        System.out.println();
        System.out.println("Totalcount of node is "+newTree.countNode(root));

        //sum of nodes
        System.out.println();
        System.out.println("Sum of all nodes is "+newTree.sumNode(root));

        //Diameter of tree is
        System.out.println();
        System.out.println("Diameter of node bt approach '1' "+newTree.diameter2(root));

        System.out.println();
        System.out.println("Diameter by approach '2' "+DiaInfo.diameter(root).dia);

        //nth level Traversal
        System.out.println("kth order traversel value is:-");
        newTree.nthlevelTraverse(root,2,1);
    }


}


