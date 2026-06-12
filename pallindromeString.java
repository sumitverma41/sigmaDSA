package sigmaDSA;

public class pallindromeString {
    public static boolean pallin(String str){
        boolean isPallin=true;
        for(int i=0;i<str.length()/2;i++){
            if(str.charAt(i)!=str.charAt(str.length()-i-1)){
                isPallin=false;
            }

        }
        return isPallin;
    }

    public static void main(String[] args) {
        String str= "racecar";
        System.out.println(pallin(str));
    }
}
