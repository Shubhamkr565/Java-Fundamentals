package mapCity_to_Employee;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class Demo {

	public static void main(String[] args) {
		
		Map<String, Employee> employees = new HashMap<>();
		
		employees.put("Delhi", new Employee(101, "N1", 900000));
		employees.put("Kolkata",new Employee(100,"M2", 800000));
		employees.put("Chandigarh", new Employee(108, "S1", 890000));
		employees.put("Pune", new Employee(109, "Q1", 780000));
		employees.put("Chennai", new Employee(107, "P1", 970000));
		
		
		// Get salary of employee working in Chandigarh
		Employee emp1 = employees.get("Chandigarh");
		
		System.out.println("Salary of Chandigarh Employee: "+emp1.getSalary());
		
		

//		--Hike the salary of the Employee by 10% who is working in Kolkata
		Employee emp2 = employees.get("Kolkata");
		System.out.println("Increase salary by 10%: "+ (emp2.getSalary()+emp2.getSalary()*10/100) );
		
		
//		--Print all the Employees along with their working cities. using Iterator
		System.out.println("All Employee with working cities: ");
		
		Set<Map.Entry<String, Employee>> entrySet= employees.entrySet();
		
		Iterator<Map.Entry<String, Employee>> its  = entrySet.iterator();
		
		while(its.hasNext()) {
			Map.Entry<String, Employee> entry = its.next();
			
			String city = entry.getKey();
			Employee emp = entry.getValue();
			
			System.out.println(city+ " ==============> "+emp );
			
			if(city.equals("Pune"));
			its.remove();
			
		}
		
		
		
		
		
		
		
		
		
	}
}
