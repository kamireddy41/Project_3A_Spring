package com.telusko.main;

import org.springframework.beans.factory.support.DefaultListableBeanFactory;
import org.springframework.beans.factory.xml.XmlBeanDefinitionReader;

import com.telusko.beans.Employee;



public class LaunchLazyApp 
{

	public static void main(String[] args) 
	{
//		Resource resource=new ClassPathResource("applicationConfiguration.xml");
//		BeanFactory container= new XmlBeanFactory(resource);
//        
//         Employee emp1 = container.getBean("emp1", Employee.class);
//         System.out.println(emp1);
		
		DefaultListableBeanFactory container=new DefaultListableBeanFactory();
		
		XmlBeanDefinitionReader read = new XmlBeanDefinitionReader(container);
		
		read.loadBeanDefinitions("applicationConfiguration.xml");
		read.loadBeanDefinitions("applicationConfiguration2.xml");
		
      Employee emp1 = container.getBean("emp1", Employee.class);
      System.out.println(emp1);
         System.out.println("************************************");
         Employee emp2 = container.getBean("emp2", Employee.class);
         System.out.println(emp2);
	}

}
