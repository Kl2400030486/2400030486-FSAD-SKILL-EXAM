package DemoOnSpring.DemoOnSpringS53;

import java.util.List;

public class Employee {
int empId;
String empName;
double empSalary;
boolean empActive;
List<String> empList;
//Generate Setter and Getter methods
public int getEmpId() {
	return empId;
}
public void setEmpId(int empId) {
	this.empId = empId;
}
public String getEmpName() {
	return empName;
}
public void setEmpName(String empName) {
	this.empName = empName;
}
public double getEmpSalary() {
	return empSalary;
}
public void setEmpSalary(double empSalary) {
	this.empSalary = empSalary;
}
public boolean isEmpActive() {
	return empActive;
}
public void setEmpActive(boolean empActive) {
	this.empActive = empActive;
}
public List<String> getEmpList() {
	return empList;
}package DemoOnSpring.DemoOnSpringS53;

import java.util.List;

public class Employees {
int empId;
String empName;
double empSalary;
boolean empActive;
List<String> empList;
//Generate Setter and Getter methods
public int getEmpId() {
	return empId;
}
public void setEmpId(int empId) {
	this.empId = empId;
}
public String getEmpName() {
	return empName;
}
public void setEmpName(String empName) {
	this.empName = empName;
}
public double getEmpSalary() {
	return empSalary;
}
public void setEmpSalary(double empSalary) {
	this.empSalary = empSalary;
}
public boolean isEmpActive() {
	return empActive;
}
public void setEmpActive(boolean empActive) {
	this.empActive = empActive;
}
public List<String> getEmpList() {
	return empList;
}
public void setEmpList(List<String> empList) {
	this.empList = empList;
}
//Generate toString() method to display the output
@Override
public String toString() {
	return "Employees [empId=" + empId + ", empName=" + empName + ", empSalary=" + empSalary + ", empActive="
			+ empActive + ", empList=" + empList + "]";
}

}

public void setEmpList(List<String> empList) {
	this.empList = empList;
}
//Generate toString() method to display the output
@Override
public String toString() {
	return "Employees [empId=" + empId + ", empName=" + empName + ", empSalary=" + empSalary + ", empActive="
			+ empActive + ", empList=" + empList + "]";
}

}
