package mid.term.midterm.service.impl;


import lombok.AllArgsConstructor;
import mid.term.midterm.models.Course;
import mid.term.midterm.models.Lesson;
import mid.term.midterm.repository.CourseRepository;
import mid.term.midterm.service.CourseService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@AllArgsConstructor
@Transactional
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;

    @Override
    public Course getCourse(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));
    }


    public Course createCourse(Course course) {
        return courseRepository.save(course);
    }


    public Course updateCourse(Long id, Course updatedCourse) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        course.setTitle(updatedCourse.getTitle());
        course.setCredits(updatedCourse.getCredits());

        return course;
    }


    public Course addLesson(Long courseId, Lesson lesson) {
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        course.addLesson(lesson);

        return course;
    }
}