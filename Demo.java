public class Demo{
    public static void main(String[] args){

        OnlineAccount acc1=new EmailAccount("Abdul", "129", 123);
        OnlineAccount acc2=new SocialAccount("Ali", "431", 322);
        OnlineAccount acc3=new CloudAccount("haroon", "233", 990);

        OnlineAccount accounts[]={acc1,acc2,acc3};

       // System.out.println("BEFORE MODIFICATION");
        for(OnlineAccount acc : accounts){
            System.out.println(acc);
        }
        for(OnlineAccount acc : accounts){
            if(acc instanceof EmailAccount){
                ((EmailAccount)acc).setEmailsSent(302);
            }
        }
        for(OnlineAccount acc : accounts){
            if(acc instanceof SocialAccount && ((SocialAccount)acc).getFollowers()<2000){
                ((SocialAccount)acc).setFollowers(2999);
            }
        }
        //System.out.println("\nAFTER MODIFICATION");
        for(OnlineAccount acc : accounts){
            System.out.println(acc);
        }
    }
}