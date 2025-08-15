package PojoAndBeanClasses;

public class BeanMainClass {
    public static void main(String[] args) {
        BeanClass b=new BeanClass();
        b.setId(100);
        b.setName("suresh");
        b.setMobile("9347929628");
        System.out.println(b.getId()+" "+b.getName()+" "+b.getMobile());
    }
}
