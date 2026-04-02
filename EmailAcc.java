class EmailAccount extends OnlineAccount{
    private int emailsSent;

    public EmailAccount(String username,String password,int emailsSent) {
        super(username,password);
        this.emailsSent=emailsSent;
    }

    public int getEmailsSent(){
        return emailsSent;
    }
    public void setEmailsSent(int emailsSent){
        this.emailsSent=emailsSent;
    }

    @Override
    void calculateUsage(){
        System.out.println("Emails sent:" + emailsSent);
    }
    @Override
    void displayFeatures(){
        System.out.println("Features:Send/Receive Emails");
    }
    @Override
    public String toString(){
        return String.format("EmailAccount:%s\nEmails Sent:%d",username,emailsSent);
    }
}