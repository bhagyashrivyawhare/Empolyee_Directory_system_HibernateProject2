package org.employee_system.EmployeeDirectorySystem.utility;



import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class EmployeeUtility {
	private EmployeeUtility() {
		
	}
	private static SessionFactory sessionfactory;
	public static SessionFactory getsessionfactory() {
		if(sessionfactory==null) {
			sessionfactory=new Configuration()
					.configure("hibernate.cfg.xml")
					.buildSessionFactory();
			
		}
		return sessionfactory;
		
	}

}
