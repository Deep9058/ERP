package service;

import model.Student;
import repository.StudentRepository;

import java.util.List;

public class StudentService {
    private StudentRepository studentRepository= new StudentRepository();

    public void addStudent(int id, String name, String branch,String email, String phone) {
        Student student = new Student(id,name,branch,email,phone);
        studentRepository.addStudent(student);
    }

    public List<Student> getAllStudents(){
        return studentRepository.getStudents();
    }

    public Student findStudentsById(int id){
        return studentRepository.findStudentsById(id);
    }

    public boolean updateStudent(int id, String name, String branch,String email, String phone) {

       return studentRepository.updateStudent(id,name,branch,email,phone);
    }

    public boolean deleteStudent(int id){
        return studentRepository.deleteStudent(id);
    }
}
