package DemoOnSpring.DemoOnSpringS53;

public class College {
String cname;
Student stud;
College(){
	
}
@Override
public String toString() {
	return "College [cname=" + cname + ", stud=" + stud + ", getCname()=" + getCname() + ", getStud()=" + getStud()
			+ ", getClass()=" + getClass() + ", hashCode()=" + hashCode() + ", toString()=" + super.toString() + "]";
}
public String getCname() {
	return cname;
}
public void setCname(String cname) {
	this.cname = cname;
}
public Student getStud() {
	return stud;
}
public void setStud(Student stud) {
	this.stud = stud;
}

}
