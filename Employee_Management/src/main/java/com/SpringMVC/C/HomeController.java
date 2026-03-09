package com.SpringMVC.C;

import java.util.List;

import javax.servlet.http.HttpSession;

//import javax.servlet.http.HttpSession;// <-- import the real HttpSession
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.SpringMVC.Dao.EmpDao;
import com.SpringMVC.Entity.Emp;

@Controller
public class HomeController {

    @Autowired
    private EmpDao empdao;

    @RequestMapping(path="/home")
    public String home(Model m) {
    	
    	List<Emp> list = empdao.getAllEmp();
    	
    	m.addAttribute("empList",list);
    	
        return "home";
    }

    @RequestMapping(path="/addEmp")
    public String addEmp() {
        return "addEmp";
    }

    @RequestMapping(path="/createEmp", method = RequestMethod.POST)
    public String createEmp(@ModelAttribute Emp emp , HttpSession session ) {
        System.out.println(emp);

        int i = empdao.saveEmp(emp);
       session.setAttribute("msg", "Register Successfully");

        return "redirect:/addEmp";
    }
    
    @RequestMapping(path ="/edit/{id}")
    public String editEmp(@PathVariable int id, Model m) {
    	
    	Emp emp = empdao.getEmpById(id);
    	m.addAttribute("emp", emp);
    	return "Edit";
    	
    }
    
    @RequestMapping(path="/updateEmp", method =RequestMethod.POST)
    public String updateEmp(@ModelAttribute Emp emp,HttpSession session) {
    	empdao.update(emp);
    	session.setAttribute("msg", "Update Successfully");
    	return "redirect:/home";
    }
    
    @RequestMapping("/deleteEmp/{id}")
    public String deleteEmp(@PathVariable int id , HttpSession session) {
    	empdao.deleteEmp(id);
    	session.setAttribute("msg", "Emp delete Successfully");
    	return "redirect:/home";
    }
    
}