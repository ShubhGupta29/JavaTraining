package com.shubhgupta.practise.service;

import com.shubhgupta.practise.model.Employee;

import java.util.List;

@FunctionalInterface
public interface EmployeeService {

    List<Employee> getListOfEmployees();


    static boolean equals(){ return true;}

//    If an interface declares an abstract method with the signature of one of the methods of java.lang.Object, it doesn't count toward the functional interface method count.

}
