package com.javaintro;

public class EmployeeAttendance {

	public static void main(String[] args) {
		int[]attendance= {1,1,0,1,1,0,1};
		int presentdays=0;
		int absentdays=0;
		for(int i=0;i<attendance.length;i++) {
			if(attendance[i]==1) {
				presentdays++;
			}else {
				absentdays++;
			}
		}
		System.out.println("Total presentdays:"+presentdays);
		System.out.println("Total Absentdays:"+absentdays);
		if(presentdays>=6) {
			System.out.println("Eligible for Bonus");
		}else {
			System.out.println("Not Eligible for Bonus");
		}

	}

}
