class Student{
    private String name;
    private int mark;

    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name=name;
    }
    public void setMart(int mark){

        if(mark<0 || mark>100){
            System.out.println("Invalid mark");
        }else {
            this.mark=mark;
        }
    }
    public int getMark(){
        return mark;
    }

}

public class Encapsulation_examples {
    public static void main(String[] args) {
        Student s= new Student();
        s.setName("Maya");
        System.out.println("Name: " + s.getName());
        s.setMart(200);
        System.out.println("Mark: " + s.getMark());
    }
}
