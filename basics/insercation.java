public class insercation {
    public static void main(String[] args) {
        
        int[] arr={2,4,5,7,1,9};
        for(int i=1;i<arr.length-1;i++){
        int j=i-1;
        int current =arr[i];
        while(j>=0 && current<arr[j] ){
            arr[j+1]=arr[j];
            j--;
        }
        arr[j+1]=current;
        }

        
        for(int i=0;i<=arr.length-1;i++){
            System.out.println(arr[i]+" ");
        }
    }
    
}
