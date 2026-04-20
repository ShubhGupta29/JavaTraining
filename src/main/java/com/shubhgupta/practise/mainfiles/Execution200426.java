package com.shubhgupta.practise.mainfiles;

import com.shubhgupta.practise.model.Employee;
import com.shubhgupta.practise.service.EmployeeServiceImpl;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import static com.shubhgupta.practise.service.PracUtils.lineChange;
import static com.shubhgupta.practise.service.PracUtils.localPrint;

public class Execution200426 {
    public static void main(String[] args) {
        List<Employee> elist = new EmployeeServiceImpl().getListOfEmployees();

        // How many male and female employees are there in the organization?
        lineChange();
        localPrint("" + elist.stream().collect(Collectors.groupingBy(Employee::gender, Collectors.counting())));

// Print the name of all departments in the organization?
        lineChange();
        localPrint("" + elist.stream().map(Employee::department).distinct().toList());

// What is the average age of male and female employees?
        lineChange();
        localPrint("" + elist.stream().collect(Collectors.groupingBy(Employee::gender, Collectors.averagingInt(e -> e.age()))));

// Get the details of highest paid employee in the organization?
        lineChange();
        localPrint("" + elist.stream().max(Comparator.comparing(Employee::salary)));
// Get the names of all employees who have joined after 2015?
        lineChange();
        localPrint("" + elist.stream().filter(e -> e.yearOfJoining() > 2015).collect(Collectors.toList()));
// Count the number of employees in each department?
        lineChange();
        localPrint("" + elist.stream().collect(Collectors.groupingBy(Employee::department, Collectors.counting())));
// What is the average salary of each department?
        lineChange();
        localPrint("" + elist.stream().collect(Collectors.groupingBy(Employee::department, Collectors.averagingDouble(e -> e.salary()))));
// Get the details of youngest male employee in the product development department?
        localPrint("" + elist.stream().filter(e -> (e.gender().equals("male") && e.department().equals("product development"))).min(Comparator.comparing(e -> e.age())));
// Who has the most working experience in the organization?
        lineChange();
        localPrint("" + elist.stream().min(Comparator.comparing(Employee::yearOfJoining)));
// How many male and female employees are there in the sales and marketing team?
        lineChange();
        localPrint("" + elist.stream().filter(e -> e.department().equals("sales and marketing")).collect(Collectors.groupingBy(Employee::gender, Collectors.counting())));
// What is the average salary of male and female employees?
        lineChange();
        localPrint("" + elist.stream().collect(Collectors.groupingBy(Employee::gender, Collectors.averagingDouble(e -> e.salary()))));
// List down the names of all employees in each department?
        lineChange();
        localPrint("" + elist.stream().collect(Collectors.groupingBy(Employee::department)));
// What is the average salary and total salary of the whole organization?
        lineChange();
        localPrint("" + elist.stream().collect(Collectors.summarizingDouble(e -> e.salary())).getSum());
// Separate the employees who are younger or equal to 25 years from those employees who are older than 25 years?
        lineChange();
        localPrint("" + elist.stream().collect(Collectors.groupingBy(e -> (e.age() < 25))));
// Who is the oldest employee in the organization? What is his age and which department he belongs to?
        lineChange();
        localPrint("" + elist.stream().max(Comparator.comparing(e -> e.age())));
    }
}
