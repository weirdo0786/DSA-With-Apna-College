package Oops_Concept;

class pen{
    String color;
    int tip;
    void setColor(String newColor){
        color = newColor;
    }
    void setTip(int newTip){
        tip = newTip;
    }

}

class bankAccount{
    public String username;
    private String password;
    bankAccount(){
        System.out.println("Constructor is called.");
    }
    public void setPassword(String pwd){
        this.password = pwd;
    }
    public String getPassword(){
        return this.password;
    }
}

public class Oops01 {
    static void main(String[] args) {
        pen p1 = new pen();
        p1.setColor("Blue");
        System.out.println(p1.color);
        p1.setTip(5);
        System.out.println(p1.tip);
        bankAccount myacc = new bankAccount();
        myacc.username="Sachin Gupta";
        System.out.println(myacc.username);
        myacc.setPassword("hello");
        System.out.println(myacc.getPassword());
    }
}
