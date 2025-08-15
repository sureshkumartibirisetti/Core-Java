package InnerClasses;

public class AccesingVariableFromOuterClass {
    private int id=101;
    public static void main(String[] args) {
        System.out.println("Main Method:TestClass1");
        TestClass4 t4=new AccesingVariableFromOuterClass().new TestClass4();
        t4.show();
    }
    public class TestClass4{
        private int id=102;
        public void show(){
            int id=103;
            System.out.println(id);
            System.out.println(this.id);
            System.out.println(AccesingVariableFromOuterClass.this.id);
        }
    }
}
