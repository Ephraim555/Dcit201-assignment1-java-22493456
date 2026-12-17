// Name: Ephraim Sowah-Ablorh SID: 22493456 QUESTION 3
public class Intern extends Employee{

    public Intern(String name, String id){
        super(name, id, 1200.0);
    }
   
    @Override
    public String getRole(){
        return "Intern";
    }
}
