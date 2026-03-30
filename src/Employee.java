public class Employee {
    private int id;
    private String fullName;
    private double baseSalary;
    private int experienceYears;

    public Employee(){

    }
    public Employee(int id, String fullName, double baseSalary, int experienceYears) {
        this.id = id;
        this.fullName = fullName;
        this.baseSalary = baseSalary;
        this.experienceYears = experienceYears;
    }
    public int getId(){
        return id;
    }
    public String getFullName(){
        return fullName;
    }
    public double getBaseSalary(){
        return baseSalary;
    }
    public int getExperienceYears(){
        return experienceYears;
    }

    public void setId(int id) {
        this.id = id;
    }
    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setBaseSalary(double baseSalary) {
        this.baseSalary = baseSalary;
    }

    public void setExperienceYears(int experienceYears) {
        this.experienceYears = experienceYears;
    }

    public double calculateActualSalary(){
        if(experienceYears >= 5){
            return baseSalary*1.5;
        }
        else{
            return baseSalary;
        }
    }
    public void display(){
        System.out.println("ID:"+id);
        System.out.println("Full Name:"+fullName);
        System.out.println("experienceYears:"+experienceYears);
        System.out.println("total salary:"+ calculateActualSalary());
    }
}
