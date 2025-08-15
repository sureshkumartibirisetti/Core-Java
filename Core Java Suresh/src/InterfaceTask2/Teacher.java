package InterfaceTask2;

public class Teacher extends LibraryUser implements Borrowable{
    public Teacher(String n,String s,String u){
        super(n,s,u);
    }
    @Override
    public void getMaxItemsAllowed() {
        System.out.println("Teacher can borrow up to 5 items");
    }
    @Override
    public void borrowItem(String itemId){
        System.out.println("Teacher borrow item Id: "+itemId);
    }
    @Override
    public void returnItem(String itemId){
        System.out.println("Teacher return Item Id : "+itemId);
    }
    public void UniqueRule(){
        System.out.println("Teacher can take longer time than student");
    }
}
