package com.hm.haziq.week2practise.springboottutorial.springboottutorial.repositories;

import com.hm.haziq.week2practise.springboottutorial.springboottutorial.entities.EmployeesEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepostories extends JpaRepository<EmployeesEntity, Long> {

}
