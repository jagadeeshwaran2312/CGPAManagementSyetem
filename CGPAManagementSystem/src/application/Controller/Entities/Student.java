package application.Controller.Entities;

public class Student {
	
	private long Reg_No;
	private String Student_Name;
	private String DOB;
	private short Batch;
	private String Dept_ID;
	private String Gender;
	private String Year;
	private byte Semester;
	private float Tot_Grade_Points;
	private float Tot_Credits;
	private float GPA;
	private float CGPA;
	
	public Student() {}
	
	public Student(long Reg_No,String Student_Name) {
		this.Reg_No = Reg_No;
		this.Student_Name = Student_Name;
	}
	
	public Student(String Student_Name,long Reg_No,String Dept_ID,String DOB,String Gender,short Batch,byte Semester,float CGPA) {
		this.Student_Name = Student_Name;
		this.Reg_No = Reg_No;
		this.DOB = DOB;
		this.Dept_ID = Dept_ID;
		this.Gender = Gender;
		this.Batch = Batch;
		this.Semester = Semester;
		this.CGPA = CGPA;;
	}
	
	public Student(float Tot_Grade_Points,float Tot_Credits,float GPA,float CGPA) {
		this.Tot_Grade_Points = Tot_Grade_Points;
		this.Tot_Credits = Tot_Credits;
		this.GPA = GPA;
		this.CGPA = CGPA;
	}
	
	public Student(long Reg_No,String Student_Name,String DOB,String Dept_ID) {
		this.Student_Name = Student_Name;
		this.Reg_No = Reg_No;
		this.DOB = DOB;
		this.Dept_ID = Dept_ID;
	}
	
	public long getReg_No() {
		return Reg_No;
	}
	public String getStudent_Name() {
		return Student_Name;
	}
	public String getDOB() {
		return DOB;
	}
	public short getBatch() {
		return Batch;
	}
	public String getDept_ID() {
		return Dept_ID;
	}
	public String getGender() {
		return Gender;
	}
	public String getYear() {
		return Year;
	}
	public byte getSemester() {
		return Semester;
	}
	public float getTot_Grade_Points() {
		return Tot_Grade_Points;
	}
	public float getTot_Credits() {
		return Tot_Credits;
	}
	public float getGPA() {
		return GPA;
	}
	public float getCGPA() {
		return CGPA;
	}
	
	public void setReg_No(long Reg_No) {
		this.Reg_No = Reg_No;
	}
	public void setStudent_Name(String Student_Name) {
		this.Student_Name = Student_Name;
	}
	public void setDOB(String DOB) {
		this.DOB = DOB;
	}
	public void setBatch(short Batch) {
		this.Batch = Batch;
	}
	public void setDept_ID(String Dept_ID) {
		this.Dept_ID = Dept_ID;
	}
	public void setGender(String Gender) {
		this.Gender = Gender;
	}
	public void setYear(String Year) {
		this.Year = Year;
	}
	public void setSemester(byte Semster) {
		this.Semester = Semster;
	}
	public void setTot_Grade_Points(float Tot_Grade_Points) {
		this.Tot_Grade_Points = Tot_Grade_Points;
	}
	public void setTot_Credits(float Tot_Credits) {
		this.Tot_Credits = Tot_Credits;
	}
	public void setCGPA(float CGPA) {
		this.CGPA = CGPA;
	}
	public void setGPA(float GPA) {
		this.GPA = GPA;
	}
	
	
}
