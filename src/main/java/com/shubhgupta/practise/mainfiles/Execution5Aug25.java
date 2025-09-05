package com.shubhgupta.practise.mainfiles;

import com.shubhgupta.practise.model.Employee;
import com.shubhgupta.practise.service.EmployeeServiceImpl;

import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import static com.shubhgupta.practise.service.PracUtils.lineChange;
import static com.shubhgupta.practise.service.PracUtils.localPrint;

public class Execution5Aug25 {
    public static void main(String[] args) {
        List<Employee> employeeList = new EmployeeServiceImpl().getListOfEmployees();

        lineChange();
        localPrint("Number of males and females " + employeeList.stream().collect(Collectors.groupingBy(Employee::gender, Collectors.counting())));

        lineChange();
        employeeList.stream().map(Employee::department).forEach(System.out::println);

        lineChange();
        localPrint("Average age of male and female employees " + employeeList.stream().collect(Collectors.groupingBy(Employee::gender,Collectors.averagingDouble(Employee::age))));

        lineChange();
        localPrint("Highest paid Employee (using Comparator.comparing) "+ employeeList.stream().sorted(Comparator.comparing(Employee::salary).reversed()).findFirst());
        localPrint("Highest paid Employee (using Comparable.compareTo) "+ employeeList.stream().sorted((e1, e2) -> -1*(e1.salary().compareTo(e2.salary()))).findFirst());
        localPrint("Highest paid Employee (sleek method) " + employeeList.stream().max(Comparator.comparingDouble(Employee::salary)));

        lineChange();
        localPrint(" Employees joined after 2015 " + employeeList.stream().filter(e->e.yearOfJoining()>2015).toList());

        lineChange();
        localPrint(" No. of Employees in each department " + employeeList.stream().collect(Collectors.groupingBy(Employee::department, Collectors.counting())));

        lineChange();
        localPrint(" Average salary of each department" + employeeList.stream().collect(Collectors.groupingBy(Employee::department, Collectors.averagingDouble(e->e.salary()))));

        lineChange();
        localPrint(" Youngest male in product dept "+ employeeList.stream().filter(e -> Objects.equals(e.gender(), "Male") && Objects.equals(e.department(), "Product Development")).min(Comparator.comparing(Employee::age)));

        lineChange();
        localPrint(" most working experience "+ employeeList.stream().max(Comparator.comparingInt(e->e.yearOfJoining())));

        lineChange();
        localPrint(" Number of males and females in sales" + employeeList.stream().filter(e->e.department().equalsIgnoreCase("Sales And Marketing")).collect(Collectors.groupingBy(Employee::gender, Collectors.counting())));

        lineChange();
        localPrint(" AverageSalary "+ employeeList.stream().collect(Collectors.summarizingDouble(Employee::salary)).getAverage());

        lineChange();
        localPrint(" TotalSalary "+ employeeList.stream().collect(Collectors.summarizingDouble(Employee::salary)).getSum());

        lineChange();
        localPrint(" map younger and older than 25 "+ employeeList.stream().collect(Collectors.partitioningBy(e->e.age()<25)));

        lineChange();
        localPrint(" oldest "+ employeeList.stream().max(Comparator.comparingInt(Employee::age)).isPresent());
    }
}
