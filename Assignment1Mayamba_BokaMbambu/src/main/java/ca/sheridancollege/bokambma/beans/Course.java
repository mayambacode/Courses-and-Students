package ca.sheridancollege.bokambma.beans;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@Entity
public class Course {


	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	private String courseName;
	private String courseCode;
	
//	@ManyToOne(fetch=FetchType.LAZY)
//	@JoinColumn(name = "professor_id")
	
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinTable(name="Course_Professor",
	joinColumns=@JoinColumn(name="COURSE_ID"),
	inverseJoinColumns=@JoinColumn(name="PROFESSOR_ID"))
	private Professor professor;
	
//	@ManyToOne(fetch=FetchType.LAZY)
//	private Student student;
	  
	@ManyToMany(fetch = FetchType.LAZY) 
	@JoinTable(name="Course_Student",
	joinColumns=@JoinColumn(name="COURSE_ID"),
	inverseJoinColumns=@JoinColumn(name="STUDENT_ID"))
	private List<Student>students;
	 
	
}
