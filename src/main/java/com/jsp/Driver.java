package com.jsp;

import com.jsp.config.Config;
import com.jsp.model.College;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Driver {
    public static void main(String[] args) {

        ConfigurableApplicationContext context = new AnnotationConfigApplicationContext(Config.class);

        College college = context.getBean(College.class);

        System.out.println(college);
        System.out.println(college.getCollegeId());
        System.out.println(college.getCollegeName());

        context.close();
        System.out.println("Container Closed");
    }
}
