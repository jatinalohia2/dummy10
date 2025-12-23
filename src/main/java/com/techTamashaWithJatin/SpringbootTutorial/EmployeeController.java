package com.techTamashaWithJatin.SpringbootTutorial;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/employee")
public class EmployeeController {

   @GetMapping("/getEmp")
    public String getEmployee(){
        return "jatin";
    }

    @PostMapping("/saveEmployee")
    public Employee saveEmployee(@RequestBody Employee employee){ // json -> java object
       // save employee
       return employee; // java object -> json
    }

    @GetMapping("/getById/{id}/{name}")
   public String getEmployeeById(@PathVariable(value = "id") Long empId ,
                                 @PathVariable(value = "name") String empName){
        return "my id is "+empId + " and my name is : "+empName;
   }

    @GetMapping("/getById2")
    public String getEmployeeById2(@RequestParam(value = "id" , required = false) Long empId ,
                                  @RequestParam(value = "name", required = false) String empName){
        return "my id is "+empId + " and my name is : "+empName;
    }

}
