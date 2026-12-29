package com.Demo;

import java.util.Comparator;

public class SSI_Emp_Salary_Comp implements Comparator<SSIEmployee>{

	@Override
	public int compare(SSIEmployee Emp1, SSIEmployee Emp2) {
	
		return Double.compare(Emp1.getSalary(), Emp2.getSalary());
	}
	

}
