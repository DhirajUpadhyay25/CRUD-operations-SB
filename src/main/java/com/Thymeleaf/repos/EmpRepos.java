package com.Thymeleaf.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Thymeleaf.entity.Employee;
@Repository
public interface EmpRepos extends JpaRepository<Employee, Long> {
	
}
