class Recursion{
    static void counting(int n)
    {
        if(n==0) return;
        counting(n-1);
        System.out.println(n+" ");
    }
    public static void main(String[] args){
        int n = 10;
        counting(n);
    }
}