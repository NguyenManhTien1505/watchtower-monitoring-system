
package com.watchtower.backend.service;

import com.watchtower.backend.model.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private final List<Student> students = new ArrayList<>();

    private Long nextId = 1L;

    public StudentService() {
        students.add(new Student(
            nextId++,
            "Nguyen Van A",
            "a@gmail.com",
            "Information Technology"
        ));

        students.add(new Student(
            nextId++,
            "Tran Thi B",
            "b@gmail.com",
            "Computer Science"
        ));
    }

    // Lấy danh sách sinh viên
    public List<Student> getAllStudents() {
        return students;
    }

    // Tìm sinh viên theo ID
    public Optional<Student> getStudentById(Long id) {
        return students.stream()
                .filter(student -> student.getId().equals(id))
                .findFirst();
    }

    // Thêm sinh viên
    public Student createStudent(Student student) {
        student.setId(nextId++);
        students.add(student);
        return student;
    }
}
