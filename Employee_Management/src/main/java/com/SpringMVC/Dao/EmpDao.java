package com.SpringMVC.Dao;

import java.util.List;
import com.SpringMVC.Entity.Emp;

public interface EmpDao {
	
	
  public   int saveEmp(Emp emp);
    
   public  Emp getEmpById(int id);
    
   public  List<Emp> getAllEmp();
    
    void update(Emp emp);
    
    void deleteEmp(int id);
}