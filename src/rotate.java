import java.util.Arrays;
public class rotate {
    public static void main(String[] args){
        int [] arr={6,21,4,11,7};
        leftrotate(arr);
    }
    static void leftrotate(int[] arr){
        int n=arr.length;
        for(int i=0;i<3;i++){
            int temp=arr[0];
            for(int j=0;j<n-1;j++){
                arr[j]=arr[j+1];
            }
            arr[n-1]=temp;
        }
        System.out.println(Arrays.toString(arr));
    }
}
