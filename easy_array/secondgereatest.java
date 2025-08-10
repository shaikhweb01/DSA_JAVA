package easy_array;

public class secondgereatest {
    public int getSecondLargest(int[] arr) {
        // Code Here
        int largest=Integer.MIN_VALUE;
        int secandLargest=Integer.MIN_VALUE;
        
        for(int i=0;i<arr.length;i++){
            if(arr[i]>largest){
                secandLargest=largest;
                largest=arr[i];
                
            }
            if(arr[i]>secandLargest && largest!=arr[i]){
                secandLargest=arr[i];
            }
        }
        
        if (secandLargest == Integer.MIN_VALUE) {
            return -1;
        }

        return secandLargest;
    }
    
}
