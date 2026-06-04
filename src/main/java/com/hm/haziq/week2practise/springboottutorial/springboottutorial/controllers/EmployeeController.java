package com.hm.haziq.week2practise.springboottutorial.springboottutorial.controllers;

import com.hm.haziq.week2practise.springboottutorial.springboottutorial.dto.EmployeeDTO;
import com.hm.haziq.week2practise.springboottutorial.springboottutorial.entities.EmployeesEntity;
import com.hm.haziq.week2practise.springboottutorial.springboottutorial.repositories.EmployeeRepostories;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;


@RestController//it is combination of controller and responsetbody
@RequestMapping(path = "/employees")// as this is our parent we do not need to explicitly called them on every child just put it on class and now each mapping is just child of it. it is base url
public class EmployeeController {
//by default all your browser mappings are getmapping to access your postmapping you need front end
//you can have same mapping for 2 methods but mapping type should be different like putmapping and getmapping can hit bot same url http://localhost:8080/employees but as browser can only hit getmapping you can see it through front end or postman



    // starting from here this is not recomended part
    private EmployeeRepostories employeeRepostories;
    EmployeeController(EmployeeRepostories employeeRepostories) {
        this.employeeRepostories = employeeRepostories;
    }


    // not recomended practice there should be service layer between controller and repositries just for practise
    @GetMapping("/id/{employeeId}")
    public EmployeesEntity getEmployeeById(@PathVariable long employeeId) {
       //it wil search employee by id
        //it will take id from url and the data is mandotry to pass from url otherwise it will not run the passed data is directly stored in variable defined in mapping
        return employeeRepostories.findById(employeeId).orElse(null);
    }
    @GetMapping("/allemployees")
    public List<EmployeesEntity> getAllTheEmployees(@RequestParam(required = false, name = "name") String firstName,
                                   @RequestParam(required = false) Integer age) {//if we use this name = "name"  now in url we have to use name instead of firstName
        return employeeRepostories.findAll();

    }
    @PostMapping("/saveemployee")
    public EmployeesEntity createAnEmploye(@RequestBody EmployeesEntity inputEmployee) {
        //it will accept body in json format and convert them ino java variables and then again convert java variables to json format to return
        // it will never hit from browser you need front end for it or apps like postman
        return   employeeRepostories.save(inputEmployee);
    }
// till here not recomended there should be a layer between them that handles all data validations



    //required not optional type of data
@GetMapping("/{employeeId}")
    public EmployeeDTO getEmployee(@PathVariable long employeeId) {
    //it will take data from url and the data is mandotry to pass from url otherwise it will not run the passed data is directly stored in variable defined in mapping
    return new EmployeeDTO(employeeId,"Haziq","haziqmaqsood05@gmail.com",20, LocalDate.of(2026,4,16),true);
}

//not manditory optional data for sorting things
    //do not use primitive data types instead use wrapper classes
    @GetMapping
    public String getAllEmployees(@RequestParam(required = false, name = "name") String firstName,
                                  @RequestParam(required = false) Integer age) {//if we use this name = "name"  now in url we have to use name instead of firstName
    //http://localhost:8080/employees?name=haziq&age=21 if use name = "name"
        //http://localhost:8080/employees?firstName=haziq&age=21 if we not used name = "name"
        //http://localhost:8080/employees?age=21 it will only show age
    return "Name ="+firstName +" Age =" + age;

    }

    @PostMapping
     public EmployeeDTO createEmploye(@RequestBody EmployeeDTO inputEmployee) {
    //it will accept body in json format and convert them ino java variables and then again convert java variables to json format to return
    // it will never hit from browser you need front end for it or apps like postman
    inputEmployee.setId(23l);
    return inputEmployee;
    }









//    @GetMapping(path = "/getSecretMessage")
//    public String getSecretMessage() {
//        return "Be Consisten and Conqueror the world";
//    }

}
