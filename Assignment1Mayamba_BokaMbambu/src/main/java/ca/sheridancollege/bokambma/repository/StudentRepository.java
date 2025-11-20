package ca.sheridancollege.bokambma.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import ca.sheridancollege.bokambma.beans.Student;
@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

	
}
