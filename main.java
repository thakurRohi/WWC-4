import java.util.*;

class Student {
    private String id, name;
    private int marks;

    public Student(String id, String name, int marks){
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    public String getId(){ return id; }
    public String getName(){ return name; }
    public int getMarks(){ return marks; }
    public String getRole(){ return "Undergrad"; }

    @Override
    public String toString(){
        return id + " - " + name + " (" + marks + ") : " + getRole();
    }
}

class GraduateStudent extends Student{
    private String area;

    public GraduateStudent(String id, String name, int marks, String area){
        super(id, name, marks);
        this.area = area;
    }

    @Override
    public String getRole(){
        return "Grad (" + area + ")";
    }

    @Override
    public String toString(){
        return getId() + " - " + getName() + " (" + getMarks() + ") : " + getRole();
    }
}

class HonoursStudent extends Student {
    private int bonus;

    public HonoursStudent(String id, String name, int marks, int bonus){
        super(id, name, marks);
        this.bonus = bonus;
    }

    @Override
    public int getMarks(){
        return super.getMarks() + bonus;
    }

    @Override
    public String getRole(){
        return "Honours (+" + bonus + ")";
    }

    @Override
    public String toString(){
        return getId() + " - " + getName() + " (" + getMarks() + ") : " + getRole();
    }
}

class Repository<T>{
    private Map<String,T> data = new HashMap<>();
    public void save(String id, T obj){ data.put(id, obj); }
    public T find(String id){ return data.get(id); }
    public void delete(String id){ data.remove(id); }
}

public class main{
    public static Student getTopper(List<Student> students){
        Student topper=null;
        int maxMarks=-1;
        for(Student s:students){
            if(s.getMarks()>maxMarks){
                maxMarks=s.getMarks();
                topper=s;
            }
        }
        return topper;
    }
    public static void main(String []args){
        List<Student> list = new ArrayList<>();
        list.add(new Student("s1", "Ishaan", 99));
        list.add(new Student("s2", "Rohit", 79));
        list.add(new Student("s3", "Johny", 89));
        list.add(new Student("s4", "Ujjwal", 39));
        list.add(new GraduateStudent("g1", "Sukumar", 95, "CS"));
        list.add(new HonoursStudent("h1", "Alecia", 92, 10));

        Repository<Student> repo = new Repository<>();
        for(Student s: list) repo.save(s.getId(), s);

        System.out.println("All: ");
        list.forEach(System.out::println);

        System.out.println("Lookup s2: " + repo.find("s2"));
        System.out.println("Topper: " + getTopper(list));
    }
}