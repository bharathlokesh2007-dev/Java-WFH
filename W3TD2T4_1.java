class main{
    public static void main(String[] args)
    {
        int n = 17;
        boolean prime = true;
        for(int i = 2;i < n; i++)
        {
            if(n%i==0)
            {
                prime = false;
                break;
            }
        }
        System.out.println(prime? "prime":"Not prime");
    }
}
class main1
{
        public static void main(String[] args)
    {
        int n = 17;
        boolean prime = true;
        for(int i = 2;i*i< n; i++)
        {
            if(n%i==0)
            {
                prime = false;
                break;
            }
        }
        System.out.println(prime? "prime":"Not prime");
    }   
}