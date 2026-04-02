abstract class OnlineAccount{
    protected String username;
    protected String password;

    public OnlineAccount(String username,String password) {
        this.username=username;
        this.password=password;
    }
    abstract void calculateUsage();
    abstract void displayFeatures();

    public void login(){
        System.out.println(username + " logged in.");
    }
    public void logout(){
        System.out.println(username + " logged out.");
    }
    public final void accountType(){
        System.out.println("This is an Online Account.");
    }
}