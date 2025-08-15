package InterfaceTask2;

public abstract class LibraryUser {
    String UserId;
    String name;
    String borrowedItems;
    public LibraryUser(String u,String n,String b){
        this.UserId=u;
        this.name=n;
        this.borrowedItems=b;
    }
    public abstract void getMaxItemsAllowed();
    public void displayUserInfo(){
        System.out.println("UserId: "+UserId);
        System.out.println("name: "+name);
        System.out.println("borrowed Items: "+borrowedItems);
    }
}
