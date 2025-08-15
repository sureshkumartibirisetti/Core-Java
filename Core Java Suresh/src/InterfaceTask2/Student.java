package InterfaceTask2;

public class Student extends LibraryUser implements Borrowable{
    public Student(String u, String n, String b) {
        super(u, n, b);
    }

    @Override
    public void getMaxItemsAllowed() {
        System.out.println("Student can borrow up to 3 items");
    }

    @Override
    public void borrowItem(String itemId) {
        System.out.println("Student can borrow the items: "+ itemId);
    }

    @Override
    public void returnItem(String itemId) {
        System.out.println("Student can return the item: "+itemId);
    }
    public void UniqueRule(){
        System.out.println("Student can take lesser time than Teacher");
    }
}
