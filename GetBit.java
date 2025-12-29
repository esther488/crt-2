class GetBit{
    public static void main(String[]args){
        int n=10;
        int i=2;
        if ((n&(1<<i))!=0){
            System.out.println("bit is 1");
        }
        else{
            System.out.println("bit is 0");
        }
    }
}