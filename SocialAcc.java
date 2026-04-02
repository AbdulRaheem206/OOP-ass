class SocialAccount extends OnlineAccount{
    private int followers;

    public SocialAccount(String username,String password,int followers) {
        super(username,password);
        this.followers=followers;
    }
    
    public int getFollowers(){
        return followers;
    }
    public void setFollowers(int followers){
        this.followers=followers;
    }

    @Override
    void calculateUsage(){
        System.out.println("Followers: " + followers);
    }
    @Override
    void displayFeatures(){
        System.out.println("Features: Post, Like, Share");
    }
    @Override
    public String toString(){
    return String.format("SocialAccount:%s\nFollowers:%d",username,followers);
    }
}