class Searching{
    static void linearSearch(int arr[],int target)
    {
        for (int i=0; i<arr.length; i++)
        {
            if(arr[i] == target)
            {
                System.out.println("First Occurence:"+i);
                break;
            }
        }
        int lastoccurence = -1;
        for (int i=0; i<arr.length; i++)
        {
            if(arr[i] == target)
            {
                lastoccurence = i;
            }
        }
        System.out.println("Last Occurence:"+last occurence);
    }
    public static void main(String[] args){
        int arr[] = [2,5,6,8,1,3,2,5,2];
        int target=2;
        linearsearch(arr, target);
    }
}