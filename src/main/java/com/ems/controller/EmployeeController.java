package com.ems.controller;

import com.ems.model.Employee;
import com.ems.service.EmployeeService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
@RequestMapping("/employee-management")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;
    @GetMapping("")  // ✅ हे रिकामं ठेव, म्हणजे root path `/employee-management/` साठी असेल
    public String showDashboard(){
        return "dashboard";  // याचा अर्थ /WEB-INF/views/dashboard.jsp ही फाईल असायलाच हवी
    }

    // View all employees
    @GetMapping("/list")
    public String listEmployees(Model model) {
        List<Employee> employees = employeeService.getAllEmployees();
        model.addAttribute("employees", employees);
        return "viewEmployees";
    }

    // Show form to add new employee
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("employee", new Employee());
        return "addEmployee";
    }

    // Handle add form submission
    @PostMapping("/add")
    public String addEmployee(@ModelAttribute("employee") Employee employee) {
        employeeService.saveEmployee(employee);
           return "redirect:/employee-management/list";
    }

    // Show form to edit employee
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") int id, Model model) {
        Employee emp = employeeService.getEmployeeById(id);
        model.addAttribute("employee", emp);
        return "editEmployee";
    }

    // Handle update submission
    @PostMapping("/update")
    public String updateEmployee(@ModelAttribute("employee") Employee employee) {
        employeeService.updateEmployee(employee);
        return "redirect:/employee-management/list";
    }

    // Delete employee
    @GetMapping("/delete/{id}")
    public String deleteEmployee(@PathVariable("id") int id) {
        employeeService.deleteEmployee(id);
        return "redirect:/employee-management/list";
    }
}
