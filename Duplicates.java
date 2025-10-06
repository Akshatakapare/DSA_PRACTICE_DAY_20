import java.util.*;
public class Duplicates {

    static int []duplicateElements(int arr[],int n){
        Map<Integer,Integer>freqMap=new HashMap<Integer,Integer>();

        for(int num:arr){
            freqMap.put(num,freqMap.getOrDefault(num,0 )+1);
        }

        for(Map.Entry<Integer,Integer>entry:freqMap.entrySet()){
            if(entry.getValue()>1){
                System.out.print(entry.getKey()+" ");
            }
        }

        return new int[]{-1};

    }
    public static void main(String[]args){
        int n=5;
        int arr[]={2,3,1,2,3};
        System.out.println(duplicateElements(arr, n));
    }
}



