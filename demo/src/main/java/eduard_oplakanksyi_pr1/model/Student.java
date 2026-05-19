package eduard_oplakanksyi_pr1.model;

import java.io.Serializable;
import jakarta.validation.constraints.*;

public class Student implements Serializable {
    private static int nextId = 0;

    private int id;

    @NotBlank(message = "Ім'я не може бути порожнім")
    private String name;

    @Email(message = "Має бути електронною адресою")
    @NotBlank(message = "Електрона адреса обов'язкова")
    private String email;

    @Min(value = 16, message = "Мінімальний вік - 16 років")
    @Max(value = 100, message = "Максимальний вік - 100 років")
    private int age;

    public Student() {
        id = ++nextId;
    }

    public Student(String name_, String email_, int age_) {
        name = name_;
        email = email_;
        age = age_;
        id = ++nextId;
    }

    public String getName() { return name; }
    public String getEmail() { return email; }
    public int getAge() { return age; }
    public int getId() { return id; }

    public void setName(String name_) { name = name_; }
    public void setEmail(String email_) { email = email_; }
    public void setAge(int age_) { age = age_; }
    public void setId(int id_) { id = id_; }

}
