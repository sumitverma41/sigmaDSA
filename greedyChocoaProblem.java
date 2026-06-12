package sigmaDSA;

import java.util.Arrays;
import java.util.Comparator;

public class greedyChocoaProblem {
    public static void main(String[] args) {
        Integer hori[]={4,1,2};
        Integer vert[]= {2,1,3,1,4};
        int h = 0, v = 0;
        int hp = 1, vp = 1;
        int totalCost = 0;
        Arrays.sort(hori, Comparator.reverseOrder());
        Arrays.sort(vert, Comparator.reverseOrder());

        while (h < hori.length && v < vert.length) {
            if (hori[h] >= vert[v]) {
                totalCost += hori[h] * vp;
                hp++;
                h++;
            } else {
                totalCost += vert[v] * hp;
                vp++;
                v++;
            }
        }

        while (h < hori.length) {
            totalCost += hori[h] * vp;
            h++;
        }

        while (v < vert.length) {
            totalCost += vert[v] * hp;
            v++;
        }

        System.out.println("Total minimum cost = " + totalCost);
    }
}
