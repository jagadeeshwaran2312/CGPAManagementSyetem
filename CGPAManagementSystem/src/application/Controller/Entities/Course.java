package application.Controller.Entities;

public class Course {
	
	private String Course_ID,Course_Name,Course_Type,Type_Description,CGPA_Consideration,Grade;
	private short Semester;
	private float Credit;
	private float Grade_Point;
	private float TGP;
	
	public float getTGP() {
		return TGP;
	}

	public void setTGP(float TGP) {
		this.TGP = TGP;
	}

	public Course() {}
	
	public Course(String Course_ID,String Course_Name) {
		this.Course_ID = Course_ID;
		this.Course_Name = Course_Name;
	}
	
	public Course(String Course_Type,String Type_Description,String CGPA_Consideration) {
		this.Course_Type = Course_Type;
		this.Type_Description = Type_Description;
		this.CGPA_Consideration = CGPA_Consideration;
	}
	
	public Course(String Course_ID,String Course_Name,String Course_Type,String Type_Description,String CGPA_Consideration,short Semester,float Credit) {
		this.Course_ID = Course_ID;
		this.Course_Name = Course_Name;
		this.Course_Type = Course_Type;
		this.Type_Description = Type_Description;
		this.CGPA_Consideration = CGPA_Consideration;
		this.Semester = (byte)Semester;
		this.Credit = Credit;
	}
	
	public Course(String Course_ID,String Course_Name,String Course_Type,short Semester,float Credit,String Grade,float GP,float TGP) {
		this.Course_ID = Course_ID;
		this.Course_Name = Course_Name;
		this.Course_Type = Course_Type;
		this.Semester = (byte)Semester;
		this.Credit = Credit;
		this.Grade = Grade;
		this.Grade_Point = GP;
		this.TGP = TGP;
	}
	
	
	public Course(String Course_ID,String Course_Name,String Course_Type,short Semester,float Credit) {
		this.Course_ID = Course_ID;
		this.Course_Name = Course_Name;
		this.Course_Type = Course_Type;
		this.Semester = (byte)Semester;
		this.Credit = Credit;
	}
	
	public Course(String Course_ID,String Course_Name,short Semester,float Credit,String Grade) {
		this.Course_ID = Course_ID;
		this.Course_Name = Course_Name;
		this.Semester = Semester;
		this.Credit = Credit;
		this.Grade = Grade;
	}
	
	public Course(String Grade,float Credit) {
		this.Grade = Grade;
		this.Credit = Credit;
	}
	
	public String getCourse_ID() {
		return Course_ID;
	}
	public String getCourse_Name() {
		return Course_Name;
	}
	public String getCourse_Type() {
		return Course_Type;
	}
	public short getSemester() {
		return Semester;
	}
	public float getCredit() {
		return Credit;
	}
	public String getType_Description() {
		return Type_Description;
	}
	public String getCGPA_Consideration() {
		return CGPA_Consideration;
	}
	public String getGrade() {
		return Grade;
	}
	public float getGrade_Point() {
		return Grade_Point;
	}
	public void setCourse_ID(String Course_ID) {
		this.Course_ID = Course_ID;
	}
	public void setCourse_Name(String Course_Name) {
		this.Course_Name = Course_Name;
	}
	public void setCourse_Type(String Course_Type) {
		this.Course_Type = Course_Type;
	}
	public void setSemester(short Semester) {
		this.Semester = Semester;
	}
	public void setCredit(float Credit) {
		this.Credit = Credit;
	}
	public void setType_Description(String Type_Description) {
		this.Type_Description = Type_Description;
	}
	public void setCGPA_Consideration(String CGPA_Consideration) {
		this.CGPA_Consideration = CGPA_Consideration;
	}
	public void setGrade(String Grade) {
		this.Grade = Grade;
	}
	public void setGrade_Point(float Grade_Point) {
		this.Grade_Point = Grade_Point;
	}
	
	@Override
	public String toString() {

	    return getCourse_ID() + " - " + getCourse_Name();
	}
	
	
}
