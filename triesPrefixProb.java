package sigmaDSA;

public class triesPrefixProb {
    static class Node {
        Node children[] = new Node[26];
        boolean eow = false; // ewo ko eow (End of Word) likhna zyada standard hai
        int freq; // Default 0 rahega

        Node() {
            // Java automatically elements ko null set karta hai, loop ki need nahi hai
            freq = 0;
        }
    }

    static Node root = new Node();

    // Insert function ko Node class ke bahar ya static tarike se sahi se handle karein
    static void insert(String str) {
        Node curr = root;
        for (int i = 0; i < str.length(); i++) {
            int idx = str.charAt(i) - 'a';
            if (curr.children[idx] == null) {
                curr.children[idx] = new Node();
            }
            curr.children[idx].freq++; // Har visit par frequency badhao
            curr = curr.children[idx];
        }
        curr.eow = true;
    }

    static String findUniquePrefix(String word) {
        Node curr = root;
        StringBuilder ans = new StringBuilder();

        for (int i = 0; i < word.length(); i++) {
            int index = word.charAt(i) - 'a';

            // Safety check: agar prefix exist hi na kare
            if (curr.children[index] == null) {
                return "";
            }

            ans.append(word.charAt(i));
            curr = curr.children[index];

            // Jaise hi frequency 1 milti hai, wahi unique prefix hai!
            if (curr.freq == 1) {
                return ans.toString();
            }
        }
        return ans.toString();
    }

    public static void main(String[] args) {
        String arr[] = {"zebra", "dog", "duck", "dove"};

        // Root ki freq manage karne ke liye reset (optional par safe)
        root.freq = 0;

        for (int i = 0; i < arr.length; i++) {
            insert(arr[i]);
        }

        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i] + " -> " + findUniquePrefix(arr[i]));
        }
    }
}