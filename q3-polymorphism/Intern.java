// Name: Ephraim Sowah-Ablorh SID: 22493456 QUESTION 3
public class Intern extends Employee{
    private final double stipend = 1200.0;

    public Intern(String name, String id){
        super(name, id);
    }
   
    @Override
    public String getRole(){
        return "Intern";
    }
}
