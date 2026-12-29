package com.Demo;

import java.util.Comparator;

public class SSI_Empl_Name_Comp implements Comparator<SSIEmployee>{

	@Override
	public int compare(SSIEmployee Emp1, SSIEmployee Emp2) {
		return Emp1.getName().compareTo(Emp2.getName());
	}
	

}
