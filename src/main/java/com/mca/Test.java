package com.mca;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.xml.XmlBeanFactory;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;

public class Test {
	public static void main(String[] args) {
		Resource resources  = new ClassPathResource("config.xml");
		
		BeanFactory factory = new XmlBeanFactory(resources);
		
		Student s = (Student) factory.getBean("myStudent");
		
		s.play();
	}
}
