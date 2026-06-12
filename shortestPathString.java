package sigmaDSA;
import java.util.*;
public class shortestPathString {
    public static void upper(String str){
        StringBuilder sb = new StringBuilder("");
        sb.append(Character.toUpperCase(str.charAt(0)));
        for(int i = 1;i<str.length();i++){
            if(str.charAt(i)== ' '&&i<str.length()-1){

                sb.append(' ');
                i++;
                sb.append(Character.toUpperCase(str.charAt(i)));
            }
            else{
                sb.append(str.charAt(i));
            }
        }
        System.out.println(sb.toString());
    }
    public static double shortPath(String str){
        int x=0;
        int y=0;
        double path;
        for(int i=0;i<str.length();i++ ){
            char dir = str.charAt(i);
            if(dir=='E'){
                x++;
            }
           else if(dir=='W'){
                x--;
            }
           else if(dir=='N'){
               y++;
            }
           else if(dir=='S'){
               y--;
            }
           else{
                System.out.println("write right direction");
                return -1;
            }

        }
        path=  Math.sqrt((x*x)+(y*y));
        return path;
    }
    public static void main(String[] args) {
String path = "EWNS";
        System.out.println(shortPath(path));
        String str = "i am not good. so lonely.";
        upper(str);
    }
}
