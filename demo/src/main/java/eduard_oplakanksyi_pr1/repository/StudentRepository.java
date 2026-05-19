package eduard_oplakanksyi_pr1.repository;

import eduard_oplakanksyi_pr1.model.Student;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Repository
public class StudentRepository {
    private List<Student> students = new ArrayList<>();

    public List<Student> findAll() {
        return students;
    }

    public void save(Student student) {
        students.add(student);
    }

    public void remove(int id) {
        students.removeIf(
                s -> s.getId() == id
        );
    }

    public List<Student> findByName(String name) {
        return students.stream()
                .filter( s -> s.getName() != null &&
                s.getName().toLowerCase().contains(name.toLowerCase()))
                .collect(Collectors.toList());
    }

    public List<Student> findByEmail(String email) {
        return students.stream()
                .filter( s -> s.getEmail() != null &&
                        s.getEmail().toLowerCase().contains(email.toLowerCase()))
                .collect(Collectors.toList());
    }

    public List<Student> findByAge(int age) {
        return students.stream()
                .filter( s -> s.getAge() != 0 &&
                s.getAge() == age)
                .collect(Collectors.toList());
    }

    public Student findById(int id) {
        return students.stream()
                .filter(s -> s.getId() == id)
                .findFirst()
                .orElse(null);
    }
}
