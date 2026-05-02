package DemoOnSpring.DemoOnSpringS53;

public class Student {
int regno;
String sname;
//This is default Constructor
Student(){
	
}
public Student(int regno, String sname) {
	super();
	this.regno = regno;
	this.sname = sname;
}
public int getRegno() {
	return regno;
}
public void setRegno(int regno) {
	this.regno = regno;
}
public String getSname() {
	return sname;
}
public void setSname(String sname) {
	this.sname = sname;
}
@Override
public String toString() {
	return "Student[regno=" + regno +",sname="+sname+"]";
}
}
