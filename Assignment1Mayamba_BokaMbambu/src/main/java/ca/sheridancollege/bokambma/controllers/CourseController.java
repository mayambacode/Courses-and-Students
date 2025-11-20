package ca.sheridancollege.bokambma.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import ca.sheridancollege.bokambma.beans.Course;
import ca.sheridancollege.bokambma.repository.CourseRepository;

@Controller
public class CourseController {
	
	  @Autowired
	  private CourseRepository cRepo;
	  
	  
	  
	  
	  
	 
	  
//	 @GetMapping("/viewcourse")
//	 public String viewCourse(Model model) {
//		 model.addAttribute("course", cRepo.findAll());
//		 return "view";
//	 }
}
