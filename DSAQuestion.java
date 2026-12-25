class DSAQuestions {
    static void display(int arr[]){
       for(int i=0; i<arr.length; i++){
        System.out.print(arr[i] +" ");
       }
    
        System.out.println();
}
static void reverseSubArray(int arr[], int left, int right)
{
    while(left<right)
    {
        int temp = arr[left];
        arr[left] = arr[right];
        arr[right] = temp;
        left++;
        right--;
    }
}
public static void main(String[] args) 
{
    int arr[] ={1,2,3,4,5,6,8};
    display(arr);
    reverseSubArray(arr,1,5);
    display(arr);
}
}


