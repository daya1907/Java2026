package day10;

public class EmployeeMain {

	public static void main(String[] args) {
		
		Employee Emp1 = new Employee();

		Emp1.eid = 1212;
		Emp1.name = "Ram";
		Emp1.sal = 89000;
		Emp1.jobrole = "Automation Engineer";
		Emp1.display();

		Employee emp2 = new Employee();

		emp2.eid = 8989;
		emp2.name = "krushna";
		emp2.sal = 120000;
		emp2.jobrole = "sr manager";
		emp2.display();

	}

}
