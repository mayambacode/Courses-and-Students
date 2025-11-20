package ca.sheridancollege.bokambma.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import ca.sheridancollege.bokambma.beans.Professor;

@Repository
public interface ProfessorRepository extends JpaRepository<Professor, Long> {

}
