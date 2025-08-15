package accessModifiers;

public class Publicc {
    public int publicVar=100;
    public Publicc(){
        this.publicVar=200;
    }
    private void demo(){
        System.out.println(publicVar);
    }
    public static void main(String[] args) {
        Publicc obj=new Publicc();
        System.out.println(obj.publicVar);
    }
}
