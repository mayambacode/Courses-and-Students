package ca.sheridancollege.bokambma.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import ca.sheridancollege.bokambma.beans.Professor;
import ca.sheridancollege.bokambma.repository.ProfessorRepository;

@Controller
public class ProfessorController {

	@Autowired
	private ProfessorRepository pRepo;
	
	  
//	  @GetMapping("/viewprof")
//	  public String viewProf(Model model) {
//		  model.addAttribute("professor", pRepo.findAll());
//		  return "view";
//	  }
	  
}
