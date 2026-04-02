class CloudAccount extends OnlineAccount{
    private int storageUsed;

    public CloudAccount(String username,String password,int storageUsed) {
        super(username,password);
        this.storageUsed=storageUsed;
    }

    public int getStorageUsed(){
        return storageUsed;
    }
    public void setStorageUsed(int storageUsed){
        this.storageUsed=storageUsed;
    }

    @Override
    void calculateUsage(){
        System.out.println("Storage Used:"+storageUsed+"GB");
    }
    @Override
    void displayFeatures(){
        System.out.println("Features:Store files");
    }
    @Override
    public String toString(){
    return String.format("CloudAccount:%s\nStorage Used:%d GB",username,storageUsed);
    }
}