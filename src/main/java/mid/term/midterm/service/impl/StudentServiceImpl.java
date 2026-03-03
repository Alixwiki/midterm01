package mid.term.midterm.service.impl;


import lombok.AllArgsConstructor;
import mid.term.midterm.models.Course;
import mid.term.midterm.models.Student;
import mid.term.midterm.repository.CourseRepository;
import mid.term.midterm.repository.StudentRepository;
import mid.term.midterm.service.StudentService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@AllArgsConstructor
@Transactional
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;


    public Student create(Student student) {
        return studentRepository.save(student);
    }

    public Student getById(Long id) {
        return studentRepository.findById(id).orElse(null);
    }

    public Student enroll(Long studentId, Long courseId) {
        Student student = studentRepository.findById(studentId).orElseThrow();
        Course course = courseRepository.findById(courseId).orElseThrow();

        student.addCourse(course);
        return student;
    }

    public void deleteById(Long id) {
        studentRepository.deleteById(id);
    }
}
