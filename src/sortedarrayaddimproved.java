import java.util.Arrays;
public class sortedarrayaddimproved {
    public static void main(String [] args){
        int [] arr1={1,2,3};
        int [] arr2={2,5,6};
        mergesortedarray(arr1,arr2);
    }
    public static void mergesortedarray(int [] arr1, int [] arr2){
        int n=arr1.length + arr2.length;
        int [] arr=new int[n];
        int index=0;
        int left=0;
        int right=0;
        while(left<arr1.length && right<arr2.length){
            if(arr1[left]<arr2[right]){
                arr[index]=arr1[left];
                left++;
                index++;
            }else{
                arr[index]=arr2[right];
                right++;
                index++;
            }
        }
        while(left<arr1.length){
            arr[index]=arr1[left];
            index++;
            left++;
        }
        while(right<arr2.length){
            arr[index]=arr2[right];
            right++;
            index++;
        }
        System.out.println(Arrays.toString(arr));
    }
}
