package com.klu.S1SPDBHT;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {

    public static void main(String[] args) {

        ApplicationContext ac = new ClassPathXmlApplicationContext("beans.xml");

        StudentDao dao = (StudentDao) ac.getBean("studentDao");

        Student s = new Student();

        s.setSid(101);
        s.setSname("ABC");

        dao.insert(s);
        dao.retrieve(101);

        s.setSname("Taraka Rohith");
        dao.update(s);

        dao.delete(101);
    }
}