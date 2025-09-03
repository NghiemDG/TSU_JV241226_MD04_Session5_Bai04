package ra.md4_session5_ex01.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ra.md4_session5_ex01.model.Student;
import ra.md4_session5_ex01.repository.StudentRepository;

import java.util.List;

@Service
public class StudentService {
    @Autowired
    private StudentRepository studentRepository;

    public List<Student> getStudents() {
        return studentRepository.findAll();
    }

    public void addStudent(Student student) {
        studentRepository.save(student);
    }

    public Student findById(int id) {
        return studentRepository.findById(id);
    }

    public void updateStudent(Student student) {
        studentRepository.save(student);
    }

    public void deleteStudent(int id) {
        studentRepository.deleteById(id);
    }

    public List<Student> getStudentsByNameOrEmail(String key, int sortBy) {
        return studentRepository.findByNameOrEmail(key, sortBy);
    }
}
