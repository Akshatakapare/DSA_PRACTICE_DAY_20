public class FirstRepeatingElement {
    
    static int findRepeatingElement(int n,int arr[]){
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(arr[i]==arr[j]){
                    return i+1;
                }
            }
        }
        return -1;
    }

    public static void main(String[]args){
        int n=7;
        int arr[]={1,5,3,4,3,5,6};
        System.out.println(findRepeatingElement(n,arr));
    }
}
