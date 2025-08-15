package Encapsulation;

public class student {
    private int rollnumber;
    private String isAttend;
    public void setdetails(int roll,String isAttend){
        this.rollnumber=roll;
        this.isAttend=isAttend;
        if(isAttend.equals("A")){
            System.out.println("student Absent");
        }else{
            System.out.println("student prsent");
        }
    }
    public void getdetails(){
        System.out.println(rollnumber);
        System.out.println(isAttend);
    }

}
