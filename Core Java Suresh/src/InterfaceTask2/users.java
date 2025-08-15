package InterfaceTask2;

public class users extends Book{
    public users(String t, String a, String i) {
        super(t, a, i);
    }

    public static void main(String[] args) {
        Book book=new Book("inner Engineering","Sadhguru","1234");
        book.BookInfo();
        System.out.println("----------------------");
        Magazine mag=new Magazine("the rocket","apj","123456");
        mag.BookInfo();
        System.out.println("----------------------");
        Dvd dvd=new Dvd("the Hitler","Hit","340");
        dvd.BookInfo();
        System.out.println("----------------------");
        Student s=new Student("Suresh","s","9347929628");
        s.displayUserInfo();
        s.borrowItem("9327");
        s.returnItem("4000");
        s.getMaxItemsAllowed();
        s.UniqueRule();
        System.out.println("---------------");
        Teacher t=new Teacher("nagaraju","Maths","1234");
        t.displayUserInfo();
        t.borrowItem("566");
        t.returnItem("1234");
        t.getMaxItemsAllowed();
        t.UniqueRule();
        System.out.println("----------------");


    }
}
