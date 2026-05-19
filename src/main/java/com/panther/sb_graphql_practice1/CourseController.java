package com.panther.sb_graphql_practice1;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

@Controller
public class CourseController {

    @Autowired
    private CourseRepository courseRepository;

    @QueryMapping
    public List<Course> allCourses() {
        return courseRepository.findAll();
    }

    @QueryMapping
    public Course courseById(@Argument Long id) {
        return courseRepository.findById(id).orElse(null);
    }

    @MutationMapping
    public Course addCourse(@Argument String name, @Argument String description) {
        Course course = new Course();
        course.setName(name);
        course.setDescription(description);
        return courseRepository.save(course);
    }


    @MutationMapping
    public Boolean deleteCourse(@Argument Long id) {
        courseRepository.deleteById(id);
        return true;
    }
}
