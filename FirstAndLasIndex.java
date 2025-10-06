public class FirstAndLasIndex {
    
    static void findIndex(int n,int arr[],int x){
        int first=-1;
        int last=-1;
        for(int i=0;i<n;i++){
            if(arr[i]==x){
                first=i;
                break;
            }
        }
        for(int i=n-1;i>0;i--){
            if(arr[i]==x){
                last=i;
                break;
            }
        }
        System.out.print(first+" ");
        System.out.print(last+" ");

    }

    public static void main(String[] args){
        int n=9;
        int arr[]={1,3,5,5,5,5,67,123,125};
        int x=5;
        findIndex(n, arr, x);
    }
}
