package sigmaDSA;




public class triesUniqueSubstring {

    static class createTries {
        createTries child[] = new createTries[36];
        boolean eow = false;

        createTries() {
            for (int i = 0; i < child.length; i++) {
                child[i] = null;
            }
        }
    }
        public static createTries root = new createTries();
         public static void insert(String str){
            createTries curr = root;
            for(int i=0;i<str.length();i++){
                int idx = str.charAt(i)-'a';
                if(curr.child[idx]==null){
                    curr.child[idx] = new createTries();
                }
                curr = curr.child[idx];
            }
            curr.eow = true;

        }

        public static int countSubS(createTries ctr){
             if(ctr==null){
                 return 0;
             }
             int count =0;
             for(int i=0;i<26;i++){
                 if(ctr.child[i]!=null){
                     count+= countSubS(ctr.child[i]);
                 }
             }
             return count+1;
        }


    public static void main(String[] args) {
        String str = "ababa";
        for(int i=0;i<str.length();i++){
           insert(str.substring(i));
        }
        System.out.println(countSubS(root));
    }
}
