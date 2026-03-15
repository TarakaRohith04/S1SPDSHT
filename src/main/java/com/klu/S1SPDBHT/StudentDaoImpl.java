package com.klu.S1SPDBHT;

import org.springframework.orm.hibernate5.HibernateTemplate;

public class StudentDaoImpl implements StudentDao { 
	 
    HibernateTemplate ht; 
 
    public void setHibernateTemplate(HibernateTemplate ht) { 
        this.ht = ht; 
    } 
 
    //insert 
    public void insert(Student s) { 
    	ht.save(s); 
    	System.out.println("Student Inserted"); 
     } 
 
     //retrieve 
     public void retrieve(int id) { 
    	 Student s = (Student) ht.get(Student.class, id); 
    	 if (s != null) { 
    		 System.out.println("Id: " + s.getSid()); 
    		 System.out.println("Name: " + s.getSname()); 
    	 } 
     } 
 
     //update  
     public void update(Student s) { 
    	 ht.update(s); 
    	 System.out.println("Student Updated"); 
     }
     
     //delete 
     public void delete(int id) { 
    	 Student s = (Student) ht.get(Student.class, id); 
    	 if (s != null) { 
    		 ht.delete(s); 
    		 System.out.println("Student Deleted"); 
    	 } 
     } 
}