package sigmaDSA;

public class rainWaterTrap {
    public static void water(int arr[]) {
        int n = arr.length;
        int left = 0, right = n - 1;
        int leftMax = 0, rightMax = 0;
        int area = 0;

        while (left <= right) {
            if (arr[left] <= arr[right]) {
                if (arr[left] >= leftMax) {
                    leftMax = arr[left];
                } else {
                    area += leftMax - arr[left];
                }
                left++;
            } else {
                if (arr[right] >= rightMax) {
                    rightMax = arr[right];
                } else {
                    area += rightMax - arr[right];
                }
                right--;
            }
        }
        System.out.println(area);
    }
    public static void main(String[] args) {
int block[] = {7,0,5,6,3,8,1};
 water(block);
    }
}
