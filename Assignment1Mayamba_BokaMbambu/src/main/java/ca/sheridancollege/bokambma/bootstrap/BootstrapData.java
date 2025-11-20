package ca.sheridancollege.bokambma.bootstrap;

import java.util.ArrayList;
import java.util.Arrays;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import ca.sheridancollege.bokambma.beans.Course;
import ca.sheridancollege.bokambma.beans.Professor;
import ca.sheridancollege.bokambma.beans.Student;
import ca.sheridancollege.bokambma.repository.CourseRepository;
import ca.sheridancollege.bokambma.repository.ProfessorRepository;
import ca.sheridancollege.bokambma.repository.StudentRepository;
import lombok.AllArgsConstructor;

@AllArgsConstructor
@Component
public class BootstrapData implements CommandLineRunner {

	

	private StudentRepository stuRepo;
	private CourseRepository cRepo;
	private ProfessorRepository pRepo;
	
	@Override
	public void run(String... args) throws Exception {
		// TODO Auto-generated method stub

		
		/*
		 * Course with the List of students
		 */
		Course c1 = Course.builder().courseName("Math").courseCode("M244")
				.students(new ArrayList<Student>()).build();
		Course c2 = Course.builder().courseName("Chemistry").courseCode("CHEM101")
				.students(new ArrayList<Student>()).build();
		Course c3 = Course.builder().courseName("Java 1").courseCode("CS201")
				.students(new ArrayList<Student>()).build();
		Course c4 = Course.builder().courseName("English").courseCode("ENG305")
				.students(new ArrayList<Student>()).build();
		Course c5 = Course.builder().courseName("Art").courseCode("ART301")
				.students(new ArrayList<Student>()).build();
		Course c6 = Course.builder().courseName("Biology").courseCode("BIO101")
				.students(new ArrayList<Student>()).build();
		/*
		 * 
		 * Professor with the list of Courses
		 */
		Professor p1 = Professor.builder().name("Professor Oak")
				.course(new ArrayList<Course>()).build();
		Professor p2 = Professor.builder().name("Professor Elm")
				.course(new ArrayList<Course>()).build();
		Professor p3 = Professor.builder().name("Professor Birch")
				.course(new ArrayList<Course>()).build();
		
		/*
		 * Students with the List of Courses
		 */
		Student s1 = Student.builder().firstName("John").lastName("Connor")
				.course(new ArrayList<Course>()).build();
		Student s2 = Student.builder().firstName("Noah").lastName("Philips")
				.build();
		Student s3 = Student.builder().firstName("Bill").lastName("Gates")
				.course(new ArrayList<Course>()).build();
		Student s4 = Student.builder().firstName("Steve").lastName("Jobs")
				.course(new ArrayList<Course>()).build();
		Student s5 = Student.builder().firstName("David").lastName("Smith")
				.course(new ArrayList<Course>()).build();
		Student s6 = Student.builder().firstName("Emma").lastName("Williams")
				.course(new ArrayList<Course>()).build();
		Student s7 = Student.builder().firstName("Daniel").lastName("Brown")
				.course(new ArrayList<Course>()).build();
		Student s8 = Student.builder().firstName("Olivia").lastName("Davis")
				.course(new ArrayList<Course>()).build();
		Student s9 = Student.builder().firstName("Michael").lastName("Miller")
				.course(new ArrayList<Course>()).build();
		Student s10 = Student.builder().firstName("Sophia").lastName("Wilson")
				.course(new ArrayList<Course>()).build();
		Student s11 = Student.builder().firstName("Ethan").lastName("Moore")
				.course(new ArrayList<Course>()).build();
		Student s12 = Student.builder().firstName("Ava").lastName("Clark")
				.build();
		Student s13 = Student.builder().firstName("Liam").lastName("Taylor")
				.course(new ArrayList<Course>()).build();
		Student s14 = Student.builder().firstName("Isabella").lastName("Hill")
				.course(new ArrayList<Course>()).build();
		Student s15 = Student.builder().firstName("Mason").lastName("Cooper")
				.course(new ArrayList<Course>()).build();
		Student s16 = Student.builder().firstName("Amelia").lastName("Evans")
				.course(new ArrayList<Course>()).build();
		Student s17 = Student.builder().firstName("Logan").lastName("Wright")
				.course(new ArrayList<Course>()).build();
		Student s18 = Student.builder().firstName("Ella").lastName("Fisher")
				.course(new ArrayList<Course>()).build();
		Student s19 = Student.builder().firstName("Oliver").lastName("Harrison")
				.course(new ArrayList<Course>()).build();
		Student s20 = Student.builder().firstName("Sophie").lastName("Turner")
				.course(new ArrayList<Course>()).build();
		Student s21 = Student.builder().firstName("Jackson").lastName("Parker")
				.build();
		Student s22 = Student.builder().firstName("Avery").lastName("Bailey")
				.build();
		Student s23 = Student.builder().firstName("Harper").lastName("Kelly")
				.build();
		Student s24 = Student.builder().firstName("Aiden").lastName("Bennett")
				.build();
		Student s25 = Student.builder().firstName("Charlotte").lastName("Cole")
				.course(new ArrayList<Course>()).build();
		Student s26 = Student.builder().firstName("Carter").lastName("Morgan")
				.course(new ArrayList<Course>()).build();
		Student s27 = Student.builder().firstName("Evelyn").lastName("Dixon")
				.course(new ArrayList<Course>()).build();
		Student s28 = Student.builder().firstName("Lucas").lastName("Hayes")
				.course(new ArrayList<Course>()).build();
		Student s29 = Student.builder().firstName("Lily").lastName("Carter")
				.course(new ArrayList<Course>()).build();
		Student s30 = Student.builder().firstName("Grayson").lastName("Reed")
				.course(new ArrayList<Course>()).build();
		
		
		c1.setProfessor(p1);
		c2.setProfessor(p2);
		c3.setProfessor(p3);
		c4.setProfessor(p1);
		c5.setProfessor(p2);
		c6.setProfessor(p3);
		
		stuRepo.save(s1);
		stuRepo.save(s2);
		stuRepo.save(s3);
		stuRepo.save(s4);
		stuRepo.save(s5);
		stuRepo.save(s6);
		stuRepo.save(s7);
		stuRepo.save(s8);
		stuRepo.save(s9);
		stuRepo.save(s10);
		stuRepo.save(s11);
		stuRepo.save(s12);
		stuRepo.save(s13);
		stuRepo.save(s14);
		stuRepo.save(s15);
		stuRepo.save(s16);
		stuRepo.save(s17);
		stuRepo.save(s18);
		stuRepo.save(s19);
		stuRepo.save(s20);
		stuRepo.save(s21);
		stuRepo.save(s22);
		stuRepo.save(s23);
		stuRepo.save(s24);
		stuRepo.save(s25);
		stuRepo.save(s26);
		stuRepo.save(s27);
		stuRepo.save(s28);
		stuRepo.save(s29);
		stuRepo.save(s30);
		
		
		c1.setStudents(Arrays.asList(s1, s2, s3,s4, s5));
		c2.setStudents(Arrays.asList(s6, s7, s8, s9, s10));
		c3.setStudents(Arrays.asList(s11,s12, s13, s14, s15));
		c4.setStudents(Arrays.asList(s16, s17, s18, s19, s20));
		c5.setStudents(Arrays.asList(s21, s22, s23, s24, s25));
		c6.setStudents(Arrays.asList(s26, s27, s28, s29, s30));


		
		pRepo.save(p1);
		pRepo.save(p2);
		pRepo.save(p3);
		
		s1.setCourse(Arrays.asList(c1, c2));
		s2.setCourse(Arrays.asList(c4, c3));
		s3.setCourse(Arrays.asList(c5, c6));
		s4.setCourse(Arrays.asList(c5, c2));
		s5.setCourse(Arrays.asList(c1, c3, c6));
		s6.setCourse(Arrays.asList(c2, c4));
		s7.setCourse(Arrays.asList(c3, c5));
		s8.setCourse(Arrays.asList(c4, c6));
		s9.setCourse(Arrays.asList(c1, c2, c6));
		s10.setCourse(Arrays.asList(c3, c4, c5));
		s11.setCourse(Arrays.asList(c2, c3, c5));
		s12.setCourse(Arrays.asList(c1, c4, c6));
		s13.setCourse(Arrays.asList(c2, c3, c5));
		s14.setCourse(Arrays.asList(c1, c4, c6));
		s15.setCourse(Arrays.asList(c2, c3, c5));
		s16.setCourse(Arrays.asList(c1, c4, c6));
		s17.setCourse(Arrays.asList(c2, c3, c5));
		s18.setCourse(Arrays.asList(c1, c4, c6));
		s19.setCourse(Arrays.asList(c2, c3, c5));
		s20.setCourse(Arrays.asList(c1, c4, c6));
		s21.setCourse(Arrays.asList(c2, c3, c5));
		s22.setCourse(Arrays.asList(c1, c4, c6));
		s23.setCourse(Arrays.asList(c2, c3, c5));
		s24.setCourse(Arrays.asList(c1, c4, c6));
		s25.setCourse(Arrays.asList(c2, c3, c5));
		s26.setCourse(Arrays.asList(c1, c4, c6));
		s27.setCourse(Arrays.asList(c2, c3, c5));
		s28.setCourse(Arrays.asList(c1, c4, c6));
		s29.setCourse(Arrays.asList(c2, c3, c5));
		s30.setCourse(Arrays.asList(c1, c4, c6));
		
		
		cRepo.save(c1);
		cRepo.save(c2);
		cRepo.save(c3);
		cRepo.save(c4);
		cRepo.save(c5);
		cRepo.save(c6);
		
		
		
		
//		stuRepo.saveAll(Arrays.asList(s1, s2, s3, s4, s5, s6, s7, s8, s9, s10, s11, s12, s13, s14, s15, s16, s17, s18, s19, s20, s21, s22, s23, s24, s25, s26, s27, s28, s29, s30));
//		cRepo.saveAll(Arrays.asList(c1, c2, c3, c4, c5, c6));
	}

}
