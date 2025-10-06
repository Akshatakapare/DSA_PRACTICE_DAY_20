import java.util.*;
public class Intersection {
    
    static int findIntersection(int n,int m,int a[],int b[] ){

        Set<Integer>setA=new HashSet<Integer>();
        Set<Integer>intersection=new HashSet<Integer>();

        for(int i:a){
            setA.add(i);
        }

        for(int j:b){
            if(setA.contains(j)){
                intersection.add(j);
            }
        }

        return intersection.size();


    }
    public static void main(String[]args){
        int n=5;
        int m=4;
        int a[]={89,24,75,11,23};
        int b[]={89,2,4,11};
        System.out.println(findIntersection(n, m, a, b));
    }
}
