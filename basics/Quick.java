public class Quick {


    public static void  Quicksort(int[] arr,int low ,int high){


        if(low<high){
            int pivot=partation(arr,low,high);
            Quicksort(arr, low, pivot-1);
            Quicksort(arr, pivot+1, high);
        }
    }
    private static int partation(int[] arr, int low, int high) {
    
        int pivot=arr[high];
        int i=low-1;

        for(int j=low;j<high;j++){
            if(arr[j]<pivot){
                i++;
                int temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
            }


        }

        i++;
        int temp=arr[i];
        arr[i]=arr[high];
        arr[high]=temp;
        return i;


    }
    public static void main(String[] args) {
        int[] arr={8,7,6,4,3};
        Quicksort(arr, 0, arr.length-1);

        for(int i=0;i<=arr.length-1;i++){
            System.out.println(arr[i]+" ");
        }
   

    }
    
}
