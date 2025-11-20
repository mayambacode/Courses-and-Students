package ca.sheridancollege.bokambma.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import ca.sheridancollege.bokambma.beans.Course;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {

}
