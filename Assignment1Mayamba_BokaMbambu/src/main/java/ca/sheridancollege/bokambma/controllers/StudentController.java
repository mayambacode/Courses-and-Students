package ca.sheridancollege.bokambma.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import ca.sheridancollege.bokambma.beans.Course;
import ca.sheridancollege.bokambma.beans.Professor;
import ca.sheridancollege.bokambma.beans.Student;
import ca.sheridancollege.bokambma.repository.CourseRepository;
import ca.sheridancollege.bokambma.repository.ProfessorRepository;
import ca.sheridancollege.bokambma.repository.StudentRepository;

@Controller
public class StudentController {
	@Autowired
	private StudentRepository stuRepo;
	@Autowired
	private CourseRepository cRepo;
	@Autowired
	private ProfessorRepository pRepo;
	
	
	@GetMapping("/")
	public String home() {
		
		return "home";
	}
	
	/*
	 * Add Student Methods
//	 */
	@GetMapping("/addstudent")
	public String addStudent(Model model) {
		model.addAttribute("student", new Student());
		model.addAttribute("courses", cRepo.findAll());
	
		return "addstudent";
	}
	
	@PostMapping("/addstu")
	public String processStudent(@ModelAttribute Student student) {
		stuRepo.save(student);
		return "redirect:/addstudent";
	}
////////////////////////////////////////////
	/*
	 * Add Course Methods
	 */
	  @GetMapping("/addcourse") 
	  public String addCourse(Model model) {
	  model.addAttribute("course", new Course()); 
	  model.addAttribute("student", stuRepo.findAll());
	  return "addcourse"; 
	  }
	
	  @PostMapping("/addc") 
	  public String processCourse(@ModelAttribute Course course) {
		  cRepo.save(course);
	  return "redirect:/addcourse"; 
	  }
//////////////////////////////////////////////
	  
	  /*
	   * Add Professor Methdods
	   */
	  
	  @GetMapping("/addprof") 
	  public String addProfessor(Model model) {
	  model.addAttribute("professor", new Professor()); 
	  model.addAttribute("course", cRepo.findAll());
	  return "addprof"; 
	  }
	  
	  
	  @PostMapping("/addp") 
	  public String processProf(@ModelAttribute Professor prof) {
		  pRepo.save(prof);
	  return "redirect:/addprof"; 
	  }
	  
	/*
	 * Views  
	 */
	@GetMapping("/view")
	public String viewStudent(Model model) {
		model.addAttribute("student", stuRepo.findAll());
		model.addAttribute("course", cRepo.findAll());
		model.addAttribute("professor", pRepo.findAll());
		return "view";
	}

	///////////////////////////////////////////////////
	/*
	 * Select Methods
	 */
	@GetMapping("/selectstudent/{id}")
	public String selectStudent(@PathVariable Long id, Model model) {
		Student student = stuRepo.findById(id).orElse(null);
		if (student != null) {
			model.addAttribute("student", student);
		}
		return "selectstudent";
	}
	
	@GetMapping("/selectcourse/{id}")
	public String selectCourse(@PathVariable Long id, Model model) {
		Course course = cRepo.findById(id).orElse(null);
		if (course != null) {
			model.addAttribute("course", course);
		}
		return "selectcourse";
	}
	
	@GetMapping("/selectprof/{id}")
	public String selectProfessor(@PathVariable Long id, Model model) {
		Professor prof = pRepo.findById(id).orElse(null);
		if(prof != null) {
			model.addAttribute("professor", prof);
		}
		return "selectprof";
	}
	
	//////////////////////////////////////////////////
	
	/*
	 * Drop Methods
	 */
	
	@GetMapping("/dropstudent/{courseId}/{studentId}")
	public String  dropStudentCourse(@PathVariable Long studentId, @PathVariable Long courseId,
										Model model) {
		
		Optional<Student> optionStudent = stuRepo.findById(studentId);
		if(optionStudent.isPresent()) {
			Student selectStu = optionStudent.get();
			stuRepo.delete(selectStu);
			return "redirect:/selectcourse/{courseId}";
		} else {
			return "redirect:/selectcourse/{courseId}";
		}
	}
	
	@GetMapping("/dropstudent/{id}") 
	public String dropStudent(@PathVariable Long id, Model model) {
		Optional<Student> optionStudent = stuRepo.findById(id);
		if(optionStudent.isPresent()) {
			Student selectStu = optionStudent.get();
			stuRepo.delete(selectStu);
			return "redirect:/student";
		} else {
			return "redirect:/student";
		}
	}
	
}
