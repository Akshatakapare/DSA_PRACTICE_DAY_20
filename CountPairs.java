public class CountPairs {

    static int countOfPairs(int arr[],int n,int k){
        int count=0;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(arr[i]+arr[j]==k){
                    count++;
                }
            }
        }
        return count;
    }
    public static void main(String[]args){
        int n=4;
        int arr[]={1,1,1,1};
        int k=2;
        System.out.println(countOfPairs(arr, n, k));

    }
}
