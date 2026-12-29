package com.Demo;

import java.util.Comparator;

public class SSIEmpl_ID_Comp implements Comparator<SSIEmployee>{

	@Override
	public int compare(SSIEmployee Emp1, SSIEmployee Emp2) {
		return Integer.compare(Emp1.getEmpId(), Emp2.getEmpId());
	}
	

}
