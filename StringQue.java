package sigmaDSA;

public class StringQue {
    public static  void compress(String str) {
        int count = 0;
        char c = str.charAt(0);
        StringBuilder sb = new StringBuilder("");
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == c) {
                count++;
            } else {
                if (count != 1) {
                    sb.append(str.charAt(i - 1));
                    sb.append(count);
                    count = 1;
                } else {
                    sb.append(str.charAt(i));

                }
                c = str.charAt(i);

            }
        }
            sb.append(c);
            if (count != 1) {
                sb.append(count);
            }
            System.out.println(sb);


    }
    public static void main(String[] args) {
String atr = "aaddvvvv";
        compress(atr);

    }
}
