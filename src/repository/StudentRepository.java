package repository;
import model.Student;
import java.util.ArrayList;
import java.util.List;

public class StudentRepository {
    private ArrayList<Student> students= new  ArrayList<>();

    public void addStudent(Student student){
        students.add(student);
    }

    public List<Student> getStudents(){
        return students;
    }

    public Student findStudentsById(int id){
        for(Student s:students){
            if(s.getId()==id){
                return s;
            }
        }

        return null;
    }


    public boolean updateStudent(int id, String name, String branch, String email, String phone){
        for(Student s:students){
            if(s.getId()==id){
                s.setName(name);
                s.setBranch(branch);
                s.setEmail(email);
                s.setPhone(phone);
                return true;
            }
        }
        return false;
    }


    public boolean deleteStudent(int id){
        Student student = findStudentsById(id);
        if(student !=null){
            students.remove(student);
            return true;
        }
        return false;
    }
}
