import java.util.*;

public class arr_insertionSort {

    public static void insertionSort(int arr[]){
        // int temp;
        for(int i=1;i<arr.length;i++){
            
            if(arr[i]<arr[i-1]){
                // temp=arr[i-1];
            }
        }

    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of array:");
        int n=sc.nextInt();
        int arr[]= new int[n];
        System.out.println("Enter the array elements in increasing order:");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        // insertionSort(arr);
        sc.close();
        Arrays.sort(arr);
        for (int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
}
