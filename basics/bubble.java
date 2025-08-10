public class bubble {
    public static void main(String[] args) {
        
        int[] num={2,4,5,1};
        int n=num.length;

        for(int i=0;i<n-1;i++){
            for(int j=0;j<n-i-1;j++){
                if(num[j]>num[j+1]){
                    int temp=num[j];
                    num[j]=num[j+1];
                    num[j+1]=temp;
                }
            }
        }

        for(int i=0;i<=n-1;i++){
            System.out.println(num[i]+" ");
        }
    }
    
}
