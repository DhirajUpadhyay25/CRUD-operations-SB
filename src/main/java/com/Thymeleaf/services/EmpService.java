package com.Thymeleaf.services;
import java.util.List;
import com.Thymeleaf.entity.Employee;
public interface EmpService {
	public Employee Empinsert(Employee emp);
	  public List<Employee> EmpgetAll();
	  public Employee getById(Long id);
	  public Employee Empupdate(Employee emp);
	  public void Empdelete(Long id);
}
