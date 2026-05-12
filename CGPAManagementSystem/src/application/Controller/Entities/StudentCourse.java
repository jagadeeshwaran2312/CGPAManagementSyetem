package application.Controller.Entities;

public class StudentCourse {

    private Student student;
    private Course course;

    public StudentCourse(Student student, Course course){
        this.student = student;
        this.course = course;
    }

    public Student getStudent() {
        return student;
    }

    public Course getCourse() {
        return course;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public void setCourse(Course course) {
        this.course = course;
    }

    // ===== FLATTENED GETTERS =====

    public long getReg_No() {
        return student.getReg_No();
    }

    public String getStudent_Name() {
        return student.getStudent_Name();
    }

    public String getCourse_ID() {
        return course.getCourse_ID();
    }

    public String getCourse_Name() {
        return course.getCourse_Name();
    }

    public String getCourse_Type() {
        return course.getCourse_Type();
    }

    public float getCredit() {
        return course.getCredit();
    }

    public String getGrade() {
        return course.getGrade();
    }
    
    public short getSemester() {
    	return course.getSemester();
    }

    public float getCGPA() {
        return student.getCGPA();
    }

    // ===== FLATTENED SETTERS =====

    public void setReg_No(long regNo) {
        student.setReg_No(regNo);
    }

    public void setStudent_Name(String name) {
        student.setStudent_Name(name);
    }

    public void setCourse_ID(String id) {
        course.setCourse_ID(id);
    }

    public void setCourse_Name(String name) {
        course.setCourse_Name(name);
    }

    public void setCourse_Type(String type) {
        course.setCourse_Type(type);
    }
    
    public void setSemester(short Semester) {
    	course.setSemester(Semester);
    }

    public void setCredit(float credit) {
        course.setCredit(credit);
    }

    public void setGrade(String grade) {
        course.setGrade(grade);
    }

    public void setCGPA(float cgpa) {
        student.setCGPA(cgpa);
    }
}