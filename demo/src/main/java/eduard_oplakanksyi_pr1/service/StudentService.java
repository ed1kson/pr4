package eduard_oplakanksyi_pr1.service;

import eduard_oplakanksyi_pr1.model.Student;

import java.util.List;

public interface StudentService {

    List<Student> getAll();

    void addStudent(Student student);
    void deleteStudent(int id);

    List<Student> searchByName(String name);
    List<Student> searchByEmail(String email);
    List<Student> searchByAge(int age);
    Student findById(int id);
}
