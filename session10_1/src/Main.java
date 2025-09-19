import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        studentManager manager = new studentManager();
        Scanner scanner = new Scanner(System.in);
        String continueInput;
        do {
            String name = inputData.getString(scanner,"Nhap ten sinh vien");
            int age= inputData.getInt(scanner, "Nhap tuoi sinh vien");
            double gpa= inputData.getDouble(scanner,"Nhap diem sinh vien");
            student student= new student(name, age, gpa);
            manager.addStudent(student);
            continueInput= inputData.getString(scanner,"Co tiep tuc nhap them sinh vien khong ? (y/n)");
        }while(continueInput.equals("y"));
        System.out.println("Danh sach sinh vien");
        manager.displayStudents();
        scanner.close();
    }
}
