package sigmaDSA;

public class stockProfit {
    public static int stock(int stValue[]){
        int profit;
        int mxProfit=0;
        int minVal =Integer.MAX_VALUE;
        for(int i = 0;i<stValue.length;i++){
            if(minVal<stValue[i]){
               profit = stValue[i]-minVal;
               mxProfit=Integer.max(mxProfit,profit);
            }
            else{
                minVal = stValue[i];
            }


        }
        return mxProfit;
    }
    public static void main(String[] args) {
        int stockP[]={23,43,23,2,23,4,443};
        System.out.println(stock(stockP));
    }
}
