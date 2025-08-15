package variables;

import accessModifiers.Publicc;

public class typesOfVariables {
    static int staticVar=20;
    int instanceVar=30;
    public static void main(String[] args) {
        int localVar=10;
        System.out.println(localVar);
        typesOfVariables obj=new typesOfVariables();
        System.out.println(obj.instanceVar);
        System.out.println(staticVar);
//        Publicc obj1=new Publicc();
//        System.out.println(obj1.publicVar);

    }
}
