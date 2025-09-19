import java.util.ArrayList;
import java.util.List;

public class studentManager {
    private List<student> students;
    public studentManager() {
        students= new ArrayList<>();
    }
    public void addStudent(student student) {
        students.add(student);
    }
    public void displayStudents() {
        if (students.size()==0){
            System.out.println("Khong co sinh vien nao trong danh sach");
        }
        for (student student : students) {
            System.out.println(student);
        }
    }
}
