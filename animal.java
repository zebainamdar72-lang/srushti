interface animal{
    public void dog();
    public void cat();
}
class an1 implements animal{
    public void dog()
        {
            System.out.println("Barks");
        }
    public void cat()
    {
        System.out.println("Meow");
    }
}
class j{
    public static void main(String args[])
    {
        an1 a=new an1();
        a.dog();
        a.cat();
    }
}
