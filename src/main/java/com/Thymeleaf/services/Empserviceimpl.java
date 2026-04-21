package com.Thymeleaf.services;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.Thymeleaf.entity.Employee;
import com.Thymeleaf.repos.EmpRepos;

@Service
public class Empserviceimpl implements EmpService {

	@Autowired
	private EmpRepos repos;
	
	@Override
	public Employee Empinsert(Employee emp) {	
		return repos.save(emp);
	}
	

	@Override
	public List<Employee> EmpgetAll() {	 
		return repos.findAll();
	}

	
	@Override
	public Employee getById(Long id) {
			return repos.findById(id).orElse(null);
	}

	
	@Override
	public Employee Empupdate(Employee emp) {
		 Employee oldData= repos.findById(emp.getId()).orElse(null);
		
		if(oldData!=null) {
			oldData.setName(emp.getName());
			oldData.setEmail(emp.getEmail());
			oldData.setAddress(emp.getAddress());
			oldData.setPosition(emp.getPosition());
			oldData.setSalary(emp.getSalary());
			return repos.save(oldData);
		}
		return null;
	}
	
	@Override
	public void Empdelete(Long id) {
	repos.deleteById(id);
		
	}

}
