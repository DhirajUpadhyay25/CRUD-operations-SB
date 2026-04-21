package com.Thymeleaf.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.Thymeleaf.entity.Employee;
import com.Thymeleaf.services.EmpService;

@Controller
public class EmpController {
 
	@Autowired
	private EmpService service;

	// opens Employee Form
	@GetMapping("/form")
	public String empdata(Model model , Employee Emp) {
	
		model.addAttribute("employee", Emp);
		return "EmployeeData";
		
	}
	// posting data to home or another file 
	@PostMapping("/saveEmployee")
	public String saveEmp(@ModelAttribute("employee") Employee employee) {
		service.Empinsert(employee);
		System.out.println(employee);
		return "redirect:/home";
	}
	
	
	// get All EmpData 
	@GetMapping("/home")
	public String homePage(Model model) {
		model.addAttribute("employees", service.EmpgetAll());
	    return "home"; // home.html
	}
	
	
	// get data in update file 
	@GetMapping("/edit/{id}")
	public String EditEmp( @PathVariable long id, Model model) {
		
		model.addAttribute("employee", service.getById(id));
		
		return "update";
	}
	
	@PostMapping("/editemployee")
	
	public String empUpdated(@ModelAttribute Employee emp)
	
	{
		service.Empupdate(emp);
		return "redirect:/home";
		
	}
	
	
	
	//Delete Emp data 
	@GetMapping("/delete/{id}")
	public String deleteEmp( @PathVariable long id) {
		service.Empdelete(id);
		return "redirect:/home";
	}
	
	
}
