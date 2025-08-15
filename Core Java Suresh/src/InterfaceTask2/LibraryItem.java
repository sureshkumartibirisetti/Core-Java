package InterfaceTask2;

public class LibraryItem {
    String Title;
    String author;
    String itemId;
    public LibraryItem(String t,String a,String i){
        this.Title=t;
        this.author=a;
        this.itemId=i;
    }
    public void BookInfo(){
        System.out.println("Title: "+Title);
        System.out.println("Author: "+author);
        System.out.println("ItemId: "+itemId);
    }

}
