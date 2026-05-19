package eduard_oplakanksyi_pr1.service;

import eduard_oplakanksyi_pr1.model.Student;
import eduard_oplakanksyi_pr1.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository repo;

    public StudentServiceImpl(StudentRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<Student> getAll() {
        return repo.findAll();
    }

    @Override
    public void addStudent(Student student) {
        repo.save(student);
    }

    @Override
    public void deleteStudent(int id) {
        repo.remove(id);
    }

    @Override
    public List<Student> searchByName(String name) {
        return repo.findByName(name);
    }

    @Override
    public List<Student> searchByEmail(String email) {
        return repo.findByEmail(email);
    }

    @Override
    public List<Student> searchByAge(int age) {
        return repo.findByAge(age);
    }

    @Override
    public Student findById(int id) {
        return repo.findById(id);
    }
}
