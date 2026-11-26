//Find the sum of the first K elements
public class prefixSumadd {
    public static void main(String[] args) {
        int [] arr = {1,2,3,4,5,6,7,8,9};
        int k = 3;
        int sum = 0;
        for(int i = 0; i< k; i++){
            sum = sum + arr[i];
        }
        System.out.println(sum);
    }
}