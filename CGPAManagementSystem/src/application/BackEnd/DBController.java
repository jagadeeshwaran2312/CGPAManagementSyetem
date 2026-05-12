package application.BackEnd;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.HashSet;
import java.util.Set;
import application.Controller.Entities.Course;
import application.Controller.Entities.Department;
import application.Controller.Entities.Student;
import application.Controller.Entities.StudentCourse;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class DBController {
	
	private static String url,username,password;
	
	private static Connection con;
	private static Statement st;
	
	public static void Setup(String DBname,String name,String pass) {
		url = "jdbc:mysql://localhost:3306/"+DBname;
		username = name;
		password = pass;
	}
	
	public static DBController EStablishConnection() {
		
		try {
			con = DriverManager.getConnection(url,username,password);
			st = con.createStatement();
			return new DBController();
		} catch (Exception e) {
			return null;
		}
	}
	
	public void Create_Required_Table() {
		this.Create_Table("CREATE table Courses(Course_ID varchar(8) Primary Key,Course_Name varchar(60) not null );");
		this.Create_Table("CREATE Table Department( Dept_ID Varchar(10) Primary Key,Dept_Name varchar(60) not null );");
		this.Create_Table("CREATE Table Batch( Batch year Not Null,Dept_ID varchar(10) Not Null,Primary key(Batch,Dept_ID),Constraint Dept_ID_ref_from_Department foreign key (Dept_ID) references Department(Dept_ID) );");
		this.Create_Table("create table Students( "
				+ "	   Reg_No decimal(20,0) Primary Key, "
				+ "    Student_Name varchar(50) not null, "
				+ "    DOB date not null, "
				+ "    Batch year not null, "
				+ "    Dept_ID varchar(10) not null, "
				+ "    Gender varchar(6) not null check(Gender IN('Male','Female')), "
				+ "    Semester tinyint check(Semester between 1 and 8), "
				+ "    CGPA decimal(3,2) check(CGPA between 0 and 10) "
				+ ");");
		this.Create_Table("create table Login_Users( Reg_No decimal(20,0) not null,Login_Date Date not null,Login_Time Time not null );");
		this.Create_Table("create table Admin(Login_ID varchar(20) not null,Password varchar(20) not null );");
	}
	
	public void Add_Admin(String ID,String pass) throws SQLException {
		String Query = "Insert into Admin values(?,?)";
		PreparedStatement DBpreST = con.prepareStatement(Query);
		DBpreST.setString(1, ID);
		DBpreST.setString(2, pass);
		DBpreST.executeUpdate();
		DBpreST.close();
	}
	
	public static int Student_Login(String Reg_No,String DOB) throws SQLException {
		String Query = "Select Count(*) as Stu_Count from Students Where Reg_No = ? and DOB = ? ;";
		PreparedStatement DBpreST = con.prepareStatement(Query);
		DBpreST.setString(1, Reg_No);
		DBpreST.setString(2, DOB);
		ResultSet Stu_Set = DBpreST.executeQuery();
		int count = 0;
		if(Stu_Set.next()) {
			count = Stu_Set.getInt("Stu_Count");
		}
		Stu_Set.close();
		return count;
	}
	
	public static int Admin_Login(String ID,String Pass) throws SQLException {
		String Query = "Select Count(*) as Admin_Count from Admin Where Login_ID = ? and Password = ? ;";
		PreparedStatement DBpreST = con.prepareStatement(Query);
		DBpreST.setString(1, ID);
		DBpreST.setString(2, Pass);
		ResultSet Stu_Set = DBpreST.executeQuery();
		int count = 0;
		if(Stu_Set.next()) {
			count = Stu_Set.getInt("Admin_Count");
		}
		Stu_Set.close();
		return count;
	}
	
	private void Create_Table(String Query) {
		try {
			st.executeUpdate(Query);
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	private void Create_Department_Level_Tables(String Dept_ID,String Batch) throws SQLException {
		String CourseTypeQuery = "Create Table "+Dept_ID+Batch+"_CourseTypes("
									+"Course_Type varchar(10) Primary Key,"
								    +"Type_Description varchar(30) Not Null,"
								    +"CGPA_Consideration varchar(3) Not Null Check(CGPA_Consideration IN('Yes','No'))"
								    + ");";
		
		String CourseQuery = "Create table "+Dept_ID+Batch+"_Courses("
									+ "Course_ID varchar(8) Primary Key,"
									+ "Course_Type varchar(10) not null,"
								    + "Semester tinyint not null,"
								    + "Credit Decimal(3,2) not null,"
								    + "foreign key (Course_ID) references Courses(Course_ID),"
								    + "foreign key (Course_Type) references "+Dept_ID+Batch+"_coursetypes(Course_Type)"
								    + ");";
		
		String StuGradesQuery = "Create table "+Dept_ID+Batch+"_Student_Grades("
									+"Reg_No Decimal(20,0) not null,"
								    +"Course_ID varchar(8) not null,"
								    +"Grade varchar(2) not null check(Grade IN('O','A+','A','B+','B','C','U')),"
								    +"Primary Key(Reg_No,Course_ID),"
								    +"foreign key (Reg_No) references Students(Reg_No),"
								    +"foreign key (Course_ID) references "+Dept_ID+Batch+"_courses(Course_ID)"
								    +");";
		
		String StuGradePointQuery = "create table "+Dept_ID+Batch+"_Stu_CGPA_Table( "
				+ "	   Reg_No decimal(20,0) not null, "
				+ "    Semester tinyint not null check(Semester between 1 and 8), "
				+ "    primary key (Reg_No,Semester), "
				+ "    GPA decimal(10,2) check(GPA between 0 and 10), "
				+ "    CGPA decimal(10,2) check(CGPA between 0 and 10), "
				+ "    Tot_Grade_Points decimal(10,2), "
				+ "    Tot_Credit_Points decimal(10,2), "
				+ "    foreign key(Reg_No) references Students(Reg_No) "
				+ "    );";
		st.executeUpdate(CourseTypeQuery);
		st.executeUpdate(CourseQuery);
		st.executeUpdate(StuGradesQuery);
		st.executeUpdate(StuGradePointQuery);
	}
	
	ObservableList<Course> Course_List;
	public ObservableList<Course> Load_Courses() throws SQLException {
		Course_List = FXCollections.observableArrayList();
		String Query = "Select * from Courses;";
		ResultSet Course_Set = st.executeQuery(Query);
		while(Course_Set.next()) {
			String Course_ID = Course_Set.getString("Course_ID");
			String Course_Name = Course_Set.getString("Course_Name");
			Course_List.add(new Course(Course_ID,Course_Name));
		}
		Course_Set.close();
		return Course_List;
	}
	
	ObservableList<Department> Dept_List;
	public ObservableList<Department> Load_Departments() throws SQLException {
		Dept_List = FXCollections.observableArrayList();
		String Query = "Select * from Department;";
		ResultSet Dept_Set = st.executeQuery(Query);
		while(Dept_Set.next()) {
			String Dept_ID = Dept_Set.getString("Dept_ID");
			String Dept_Name = Dept_Set.getString("Dept_Name");
			Dept_List.add(new Department(Dept_ID,Dept_Name));
		}
		Dept_Set.close();
		return Dept_List;
	}
	
	ObservableList<Department> Batch_List;
	public ObservableList<Department> Load_Batches() throws SQLException {
		Batch_List = FXCollections.observableArrayList();
		String Query = "Select * from Batch;";
		ResultSet Batch_Set = st.executeQuery(Query);
		while(Batch_Set.next()) {
			short Batch = Batch_Set.getShort("Batch");
			String Dept_ID = Batch_Set.getString("Dept_ID");
			Batch_List.add(new Department(Batch,Dept_ID));
		}
		Batch_Set.close();
		return Batch_List;
	}
	
	ObservableList<Student> Student_List;
	public ObservableList<Student> Load_Students() throws SQLException{
		Student_List = FXCollections.observableArrayList();
		String Query = "Select * from Students";
		ResultSet Student_Set = st.executeQuery(Query);
		while(Student_Set.next()) {
			Long Reg_No = Student_Set.getLong("Reg_No");
			String Name = Student_Set.getString("Student_Name");
			String DOB = Student_Set.getString("DOB");
			String Dept = Student_Set.getString("Dept_ID");
			Short Batch = Student_Set.getShort("Batch");
			String Gender = Student_Set.getString("Gender");
			Byte Sem = Student_Set.getByte("Semester");
			Float CGPA = Student_Set.getFloat("CGPA");
			
			Student_List.add(new Student(Name,Reg_No,Dept,DOB,Gender,Batch,Sem,CGPA));
		}
		return Student_List;
	}
	
	ObservableList<Course> Course_Type_List;
	public ObservableList<Course> Load_Course_Type_Table(String Dept_ID,String Batch) throws SQLException{
		Course_Type_List = FXCollections.observableArrayList();
		String Query = "Select * from "+Dept_ID+Batch+"_CourseTypes;";
		ResultSet Course_Type_Set = st.executeQuery(Query);
		while(Course_Type_Set.next()) {
			String C_Type = Course_Type_Set.getString("Course_Type");
			String Type_descp = Course_Type_Set.getString("Type_Description");
			String CGPA_Consideration = Course_Type_Set.getString("CGPA_Consideration");
			Course_Type_List.add(new Course(C_Type, Type_descp, CGPA_Consideration));
		}
		Course_Type_Set.close();
		return Course_Type_List;
	}
	
	ObservableList<Course> Dept_Course_List;
	public ObservableList<Course> Load_Dept_Course_Table(String Dept_ID,String Batch) throws SQLException{
		Dept_Course_List = FXCollections.observableArrayList();
		String Query = "select d.Course_ID,c.Course_Name,d.Course_Type,d.Semester,d.Credit,t.Type_Description,t.CGPA_Consideration"+
						" from "+Dept_ID+Batch+"_courses d join "+Dept_ID+Batch+"_coursetypes t on D.Course_Type = t.Course_Type"+
						" join courses c on d.Course_ID = c.Course_ID;";
		ResultSet Dept_Course_Set = st.executeQuery(Query);
		while(Dept_Course_Set.next()) {
			String Course_ID = Dept_Course_Set.getString("Course_ID");
			String Course_Name = Dept_Course_Set.getString("Course_Name");
			String Course_Type = Dept_Course_Set.getString("Course_Type");
			String Type_Descp = Dept_Course_Set.getString("Type_Description");
			String CGPA_Con = Dept_Course_Set.getString("CGPA_Consideration");
			short Semester = Dept_Course_Set.getShort("Semester");
			float Credit = Dept_Course_Set.getFloat("Credit");
			Dept_Course_List.add(new Course(Course_ID, Course_Name, Course_Type, Type_Descp, CGPA_Con, Semester, Credit));
		}
		Dept_Course_Set.close();
		return Dept_Course_List;
	}
	
	ObservableList<StudentCourse> Student_Grade_List;
	public ObservableList<StudentCourse> Load_Student_Grade_Table(String Dept_ID,String Batch) throws SQLException{
		Student_Grade_List = FXCollections.observableArrayList();
		String Query = "SELECT s.Reg_No,s.Student_Name,g.Course_ID,c.Course_Name,cc.Semester,cc.Credit,g.Grade "
				+ "FROM "+Dept_ID+Batch+"_Student_Grades g "
				+ "JOIN Students s "
				+ "    ON g.Reg_No = s.Reg_No "
				+ "JOIN "+Dept_ID+Batch+"_Courses cc "
				+ "    ON g.Course_ID = cc.Course_ID "
				+ "JOIN Courses c "
				+ "    ON cc.Course_ID = c.Course_ID; ";
		ResultSet Student_Grade_Set = st.executeQuery(Query);
		while(Student_Grade_Set.next()) {
			Long Reg_No = Student_Grade_Set.getLong("Reg_No");
			String Name = Student_Grade_Set.getString("Student_Name");
			String Course_ID = Student_Grade_Set.getString("Course_ID");
			String Course_Name = Student_Grade_Set.getString("Course_Name");
			short Semester = Student_Grade_Set.getShort("Semester");
			float Credit = Student_Grade_Set.getFloat("Credit");
			String Grade = Student_Grade_Set.getString("Grade");
			Course course = new Course(Course_ID,Course_Name,Semester,Credit,Grade);
			Student student = new Student(Reg_No,Name);
			Student_Grade_List.add(new StudentCourse(student,course));
		}
		Student_Grade_Set.close();
		return Student_Grade_List;
	}
	
	Set<String> Batch_Year_List;
	public Set<String> Load_Batch_Year() throws SQLException {
		Batch_Year_List = new HashSet<String>();
		String Query = "Select Batch from Batch;";
		ResultSet Batch_Year_Set = st.executeQuery(Query);
		while(Batch_Year_Set.next()) {
			Batch_Year_List.add(String.valueOf(Batch_Year_Set.getShort("Batch")));
		}
		Batch_Year_Set.close();
		return Batch_Year_List;
	}
	
	ObservableList<String> Batch_Dept_ID_List;
	public ObservableList<String> Load_DeptID_List(String Batch) throws SQLException {
		Batch_Dept_ID_List = FXCollections.observableArrayList();
		String Query = "Select Dept_ID From Batch Where Batch = ?";
		PreparedStatement DBpreST = con.prepareStatement(Query);
		DBpreST.setString(1, Batch);
		ResultSet Batch_Dept_ID_Set = DBpreST.executeQuery();
		while(Batch_Dept_ID_Set.next()) {
			Batch_Dept_ID_List.add(Batch_Dept_ID_Set.getString("Dept_ID"));
		}
		DBpreST.close();
		Batch_Dept_ID_Set.close();
		return Batch_Dept_ID_List;
	}
	
	ObservableList<String> Course_Types_List;
	public ObservableList<String> Load_Course_Types_List(String Dept_ID,String Batch) throws SQLException{
		Course_Types_List = FXCollections.observableArrayList();
		String Query = "Select Course_Type From "+Dept_ID+Batch+"_CourseTypes;";
		ResultSet Course_Types_Set = st.executeQuery(Query);
		while(Course_Types_Set.next()) { 
			Course_Types_List.add(Course_Types_Set.getString("Course_Type"));
		}
		Course_Types_Set.close();
		return Course_Types_List;
	}
	
	ObservableList<String> Course_ID_List;
	public ObservableList<String> Load_Course_ID_List() throws SQLException {
		Course_ID_List = FXCollections.observableArrayList();
		String Query = "Select Course_ID from Courses";
		ResultSet Course_ID_Set = st.executeQuery(Query);
		while(Course_ID_Set.next()) {
			Course_ID_List.add(Course_ID_Set.getString("Course_ID"));
		}
		Course_ID_Set.close();
		return Course_ID_List;
	}
	
	public String Load_Course_Name(String Course_ID) throws SQLException{
		String Query = "Select Course_Name from Courses where Course_ID = ?";
		PreparedStatement DBpreST = con.prepareStatement(Query);
		DBpreST.setString(1, Course_ID);
		ResultSet CourseName_Set = DBpreST.executeQuery();
		String CourseName = null;
		if(CourseName_Set.next()) {
			CourseName = CourseName_Set.getString("Course_Name");
		}
		CourseName_Set.close();
		return CourseName;
	}
	
	ObservableList<String> Dept_ID_List;
	public ObservableList<String> Load_Dept_ID_List() throws SQLException{
		Dept_ID_List = FXCollections.observableArrayList();
		String Query = "Select Dept_ID from Department;";
		ResultSet Dept_ID_Set = st.executeQuery(Query);
		while(Dept_ID_Set.next()) {
			Dept_ID_List.add(Dept_ID_Set.getString(1));
		}
		Dept_ID_Set.close();
		return Dept_ID_List;
	}
	
	public void Add_New_Course(String Course_ID,String Course_Name) throws Exception {
		String Query = "Insert into Courses Values(?,?);";
		PreparedStatement DBpreST = con.prepareStatement(Query);
		DBpreST.setString(1, Course_ID);
		DBpreST.setString(2, Course_Name);
		DBpreST.executeUpdate();
		DBpreST.close();
	}
	
	public void Add_New_Department(String Dept_ID,String Dept_Name) throws SQLException {
		String Query = "Insert into Department Values(?,?);";
		PreparedStatement DBpreST = con.prepareStatement(Query);
		DBpreST.setString(1, Dept_ID);
		DBpreST.setString(2, Dept_Name);
		DBpreST.executeUpdate();
		DBpreST.close();
	}
	
	public void Delete_Department(String Dept_ID) throws SQLException {
		String Query = "Delete From Department where Dept_ID = ?";
		PreparedStatement DBpreST = con.prepareStatement(Query);
		DBpreST.setString(1, Dept_ID);
		DBpreST.executeUpdate();
		DBpreST.close();
	}
	
	public void Add_New_Batch(String Batch,String Dept_ID) throws SQLException {
		String Query = "Insert into Batch Values(?,?);";
		PreparedStatement DBpreST = con.prepareStatement(Query);
		DBpreST.setString(1, Batch);
		DBpreST.setString(2, Dept_ID);
		DBpreST.executeUpdate();
		DBpreST.close();
		this.Create_Department_Level_Tables(Dept_ID, Batch);
	}
	
	public void Add_Student(String Reg_No,String Name,String DOB,String Dept,String Batch,String Gender) throws SQLException {
		String Query = "Insert into Students Values(?,?,?,?,?,?,1,0)";
		PreparedStatement DBpreST = con.prepareStatement(Query);
		DBpreST.setString(1, Reg_No);
		DBpreST.setString(2, Name);
		DBpreST.setString(3, DOB);
		DBpreST.setString(4, Batch);
		DBpreST.setString(5, Dept);
		DBpreST.setString(6, Gender);
		DBpreST.executeUpdate();
		DBpreST.close();
	}
	
	public void Add_New_Course_Type(String Dept_ID,String Batch,String Course_Type,String Type_Descp,String CGPA_Consideration) throws SQLException {
		String Query = "Insert into "+Dept_ID+Batch+"_CourseTypes"+" Values(?,?,?);";
		PreparedStatement DBpreST = con.prepareStatement(Query);
		DBpreST.setString(1, Course_Type);
		DBpreST.setString(2, Type_Descp);
		DBpreST.setString(3, CGPA_Consideration);
		DBpreST.executeUpdate();
		DBpreST.close();
	}
	
	public void Delete_Batch(String Dept_ID,String Batch) throws SQLException {
		String Query = "DELETE FROM Batch WHERE Dept_ID = ? AND Batch = ?";
		PreparedStatement DBpreST = con.prepareStatement(Query);
		DBpreST.setString(1, Dept_ID);
		DBpreST.setString(2, Batch);
		DBpreST.executeUpdate();
		DBpreST.close();
	}
	
	public void Drop_Table(String TableName) throws SQLException {
		String Query = "drop table if exists "+TableName+";";
		st.executeUpdate(Query);
	}
	
	public void Delete_Course_Type(String Dept_ID,String Batch,String Course_Type) throws SQLException {
		String Query = "Delete From "+Dept_ID+Batch+"_CourseTypes Where Course_Type = ?;";
		PreparedStatement DBpreST = con.prepareStatement(Query);
		DBpreST.setString(1, Course_Type);
		DBpreST.executeUpdate();
		DBpreST.close();
	}
	
	public void Delete_Dept_Course(String Dept_ID,String Batch,String Course_ID) throws SQLException {
		String Query = "Delete from "+Dept_ID+Batch+"_Courses Where Course_ID = ?";
		PreparedStatement DBpreST = con.prepareStatement(Query);
		DBpreST.setString(1, Course_ID);
		DBpreST.executeUpdate();
		DBpreST.close();
	}
	
	public void Add_New_Dept_Course(String Dept_ID,String Batch,String Course_ID,String Course_Type,short Semester,float Credit) throws SQLException {
		String Query = "Insert into "+Dept_ID+Batch+"_Courses Values(?,?,?,?);";
		PreparedStatement DBpreST = con.prepareStatement(Query);
		DBpreST.setString(1, Course_ID);
		DBpreST.setString(2, Course_Type);
		DBpreST.setString(3, String.valueOf(Semester));
		DBpreST.setString(4,String.valueOf(Credit));
		DBpreST.executeUpdate();
		DBpreST.close();
	}
	
	public Student Load_Student(String Reg_No) throws SQLException {
		String Query = "Select * from Students where Reg_No = ?";
		PreparedStatement DBpreST = con.prepareStatement(Query);
		DBpreST.setString(1, Reg_No);
		Student st = null;
		ResultSet Stu_Set = DBpreST.executeQuery();
		if(Stu_Set.next()) {
			String Name = Stu_Set.getString("Student_Name");
			long reg_no = Stu_Set.getLong("Reg_No");
			String Dept_ID = Stu_Set.getString("Dept_ID");
			String DOB = Stu_Set.getString("DOB");
			String Gender = Stu_Set.getString("Gender");
			short Batch = Stu_Set.getShort("Batch");
			byte Sem = (byte) Stu_Set.getShort("Semester");
			float CGPA = Stu_Set.getFloat("CGPA");
			st = new Student(Name,reg_no,Dept_ID,DOB,Gender,Batch,Sem,CGPA);
		}
		Stu_Set.close();
		return st;
	}
	
	ObservableList<Course> Dept_Course_List_Grades;
	public ObservableList<Course> Dept_Course_List_For_Grades(
	        String Reg_No,
	        String Dept_ID,
	        String Batch,
	        String Semester) throws SQLException {

	    Dept_Course_List_Grades =
	            FXCollections.observableArrayList();

	    String Query =
	        "SELECT g.Course_ID, " +
	        "cc.Course_Name, " +
	        "c.Course_Type, " +
	        "c.Semester, " +
	        "c.Credit, " +
	        "g.Grade " +
	        "FROM " + Dept_ID + Batch + "_student_grades g " +
	        "JOIN " + Dept_ID + Batch + "_courses c " +
	        "ON g.Course_ID = c.Course_ID " +
	        "JOIN courses cc " +
	        "ON g.Course_ID = cc.Course_ID " +
	        "WHERE g.Reg_No = ? " +
	        "AND c.Semester = ?";

	    PreparedStatement ps =
	            con.prepareStatement(Query);

	    ps.setString(1, Reg_No);
	    ps.setString(2, Semester);

	    ResultSet rs = ps.executeQuery();

	    while(rs.next()) {

	        String Course_ID = rs.getString("Course_ID");

	        String Course_Name = rs.getString("Course_Name");

	        String Course_Type = rs.getString("Course_Type");

	        short semester = rs.getShort("Semester");

	        float Credit = rs.getFloat("Credit");

	        String Grade = rs.getString("Grade");

	        float GP = Grade_Point(Grade);

	        float TGP = GP * Credit;

	        Dept_Course_List_Grades.add(
	            new Course(
	                Course_ID,
	                Course_Name,
	                Course_Type,
	                semester,
	                Credit,
	                Grade,
	                GP,
	                TGP
	            )
	        );
	    }

	    rs.close();
	    ps.close();

	    return Dept_Course_List_Grades;
	}
	private int Grade_Point(String Grade) {
    	switch(Grade) {
    		case "O":
    			return 10;
    		case "A+":
    			return 9;
    		case "A":
    			return 8;
    		case "B+":
    			return 7;
    		case "B":
    			return 6;
    		case "C":
    			return 5;
    		case "U":
    			return 0;
    		default:
    			return 0;
    	}
    }
	
	public ObservableList<Course> Get_Reg_type(String Dept_ID,String Batch,String Semester) throws SQLException{
		Dept_Course_List_Grades = FXCollections.observableArrayList();
		String Query = "select c.Course_ID,cc.Course_Name,c.Course_Type,c.Semester,c.Credit from "+Dept_ID+Batch+"_courses c join courses cc on c.Course_ID = cc.Course_ID and c.semester = ? and c.Course_Type = 'REG';";
		PreparedStatement DBpreST = con.prepareStatement(Query);
		DBpreST.setString(1, Semester);
		ResultSet Dept_Course_Set = DBpreST.executeQuery();
		while(Dept_Course_Set.next()) {
			String Course_ID = Dept_Course_Set.getString("Course_ID");
			String Course_Name = Dept_Course_Set.getString("Course_Name");
			String Course_Type = Dept_Course_Set.getString("Course_Type");
			short semester = Dept_Course_Set.getShort("Semester");
			float Credit = Dept_Course_Set.getFloat("Credit");
			Dept_Course_List_Grades.add(new Course(Course_ID,Course_Name,Course_Type,semester,Credit));
		}
		Dept_Course_Set.close();
		return Dept_Course_List_Grades;
	}	
	
	public ObservableList<String> Get_MC_Types(String Dept_ID,String Batch,short sem) throws SQLException {
	    ObservableList<String> list = FXCollections.observableArrayList();

	    String q = "SELECT DISTINCT Course_Type FROM "+Dept_ID+Batch+"_courses "
	             + "WHERE Semester = ? AND Course_Type LIKE 'MC%';";

	    PreparedStatement ps = con.prepareStatement(q);
	    ps.setShort(1, sem);

	    ResultSet rs = ps.executeQuery();

	    while(rs.next()) {
	        list.add(rs.getString(1));
	    }

	    return list;
	}
	
	public ObservableList<Course> Get_Courses_By_Type(String Dept_ID,String Batch,String type,short sem) throws SQLException {

	    ObservableList<Course> list = FXCollections.observableArrayList();

	    String q = "SELECT c.Course_ID,cc.Course_Name,c.Course_Type,c.Credit,c.Semester "
	             + "FROM "+Dept_ID+Batch+"_courses c "
	             + "JOIN courses cc ON c.Course_ID = cc.Course_ID "
	             + "WHERE c.Course_Type = ? AND Semester = ?";

	    PreparedStatement ps = con.prepareStatement(q);
	    ps.setString(1, type);
	    ps.setShort(2, sem);

	    ResultSet rs = ps.executeQuery();

	    while(rs.next()) {
	        list.add(new Course(
	            rs.getString(1),
	            rs.getString(2),
	            rs.getString(3),
	            rs.getShort(5),
	            rs.getFloat(4)
	        ));
	    }

	    return list;
	}
	
	public ObservableList<String> Get_V_Types(String Dept_ID,String Batch,short sem) throws SQLException {

	    ObservableList<String> list = FXCollections.observableArrayList();

	    String q = "SELECT DISTINCT Course_Type FROM "+Dept_ID+Batch+"_courses "
	             + "WHERE Semester = ? AND Course_Type LIKE 'V%';";

	    PreparedStatement ps = con.prepareStatement(q);
	    ps.setShort(1, sem);

	    ResultSet rs = ps.executeQuery();

	    while(rs.next()) {
	        list.add(rs.getString(1));
	    }

	    return list;
	}
	
	public ObservableList<Course> Get_VAC_Courses(String Dept_ID,String Batch,short sem) throws SQLException {

	    ObservableList<Course> list = FXCollections.observableArrayList();

	    String q = "SELECT c.Course_ID,cc.Course_Name,c.Course_Type,c.Credit,c.Semester "
	             + "FROM "+Dept_ID+Batch+"_courses c "
	             + "JOIN courses cc ON c.Course_ID = cc.Course_ID "
	             + "WHERE c.Course_Type = 'VAC' AND Semester = ?";

	    PreparedStatement ps = con.prepareStatement(q);
	    ps.setShort(1, sem);

	    ResultSet rs = ps.executeQuery();

	    while(rs.next()) {
	        list.add(new Course(
	            rs.getString(1),
	            rs.getString(2),
	            rs.getString(3),
	            rs.getShort(5),
	            rs.getFloat(4)
	        ));
	    }

	    return list;
	}
	
	public void Add_Student_Grades(String Dept_ID, String Batch,
            String Reg_No, String Course_ID, String Grade) throws SQLException {

			String table = Dept_ID + Batch + "_student_grades";
			
			String Query = "INSERT INTO " + table + " (Reg_No, Course_ID, Grade) " +
			 "VALUES (?, ?, ?) " +
			 "ON DUPLICATE KEY UPDATE Grade = VALUES(Grade);";
			
			PreparedStatement ps = con.prepareStatement(Query);
			
			ps.setString(1, Reg_No);
			ps.setString(2, Course_ID);
			ps.setString(3, Grade);
			
			ps.executeUpdate();
			ps.close();
	}
	
	Course[] Stu_Sem_Grade_List;
	public Course[] Load_Stu_Sem_Grades(String Dept_ID,String Batch,String Reg_No,String Semester) throws SQLException{
		String Query = "Select g.Grade,c.Credit from "+Dept_ID+Batch+"_student_grades g join "+Dept_ID+Batch+"_courses c on g.Course_ID = c.Course_ID and g.Reg_No = "+Reg_No+" and c.Semester = "+Semester+" join "+Dept_ID+Batch+"_coursetypes t on c.Course_Type = t.Course_Type and t.CGPA_Consideration = 'Yes' and g.Grade <> 'U';";
		ResultSet Stu_Sem_Grade_Set = st.executeQuery(Query);
		int i = 0;
		Stu_Sem_Grade_List = new Course[15];
		while(Stu_Sem_Grade_Set.next()) {
			String Grade = Stu_Sem_Grade_Set.getString("Grade");
			float Credit = Stu_Sem_Grade_Set.getFloat("Credit");
			Stu_Sem_Grade_List[i] = new Course(Grade,Credit);
			i++;
		}
		Stu_Sem_Grade_Set.close();
		return Stu_Sem_Grade_List;
	}
	
	public void Add_GPA(String Dept_ID,String Batch,String Reg_No,String Semester,float GPA,float CGPA,float GradePoints,float Credits) throws SQLException {
		String Query = "insert into "+Dept_ID+Batch+"_stu_cgpa_table values(?,?,?,?,?,?) ON DUPLICATE KEY UPDATE "
				+ "GPA = VALUES(GPA),"
				+ "CGPA = VALUES(CGPA), "
				+ "Tot_Grade_Points = VALUES(Tot_Grade_Points),"
				+ "Tot_Credit_Points = VALUES(Tot_Credit_Points);";
		PreparedStatement DBpreST = con.prepareStatement(Query);
		DBpreST.setString(1, Reg_No);
		DBpreST.setString(2, String.valueOf(Semester));
		DBpreST.setString(3, String.valueOf(GPA));
		DBpreST.setString(4, String.valueOf(CGPA));
		DBpreST.setString(5, String.valueOf(GradePoints));
		DBpreST.setString(6, String.valueOf(Credits));
		DBpreST.executeUpdate();
		DBpreST.close();
	}
	
	Course[] Grade_Credit_List;
	public Course[] Add_CGPA(String Dept_ID,String Batch,String Reg_No,String Semester) throws SQLException {
		String Query = "Select Tot_Grade_Points,Tot_Credit_Points from "+Dept_ID+Batch+"_stu_cgpa_table where Reg_No = ? and Semester < ?;";
		PreparedStatement DBpreST = con.prepareStatement(Query);
		DBpreST.setString(1, Reg_No);
		DBpreST.setString(2, Semester);
		ResultSet Grade_Credit_Set = DBpreST.executeQuery();
		int i = 0;
		Grade_Credit_List = new Course[8];
		while(Grade_Credit_Set.next()) {
			float Grade_Point = Grade_Credit_Set.getFloat("Tot_Grade_Points");
			float Credit = Grade_Credit_Set.getFloat("Tot_Credit_Points");
			Course c = new Course();
			c.setGrade_Point(Grade_Point);
			c.setCredit(Credit);
			Grade_Credit_List[i] = c;
			i++;
		}
		Grade_Credit_Set.close();
		return Grade_Credit_List;
	}
	
	ObservableList<Student> CGPA_List;
	public ObservableList<Student> Load_Stu_CGPA_Table(String Dept_ID,String Batch,String Reg_No) throws SQLException{
		CGPA_List = FXCollections.observableArrayList();
		String Query = "Select Semester,GPA,CGPA,Tot_Grade_Points,Tot_Credit_Points from "+Dept_ID+Batch+"_stu_cgpa_table where Reg_No = "+Reg_No;
		ResultSet CGPA_Set = st.executeQuery(Query);
		while(CGPA_Set.next()) {
			short Sem = CGPA_Set.getShort("Semester");
			float GPA = CGPA_Set.getFloat("GPA");
			float CGPA = CGPA_Set.getFloat("CGPA");
			float GP = CGPA_Set.getFloat("Tot_Grade_Points");
			float Credit = CGPA_Set.getFloat("Tot_Credit_Points");
			Student s = new Student();
			s.setSemester(Byte.parseByte(String.valueOf(Sem)));
			s.setGPA(GPA);
			s.setCGPA(CGPA);
			s.setTot_Credits(Credit);
			s.setTot_Grade_Points(GP);
			
			CGPA_List.add(s);
		}
		CGPA_Set.close();
		return CGPA_List;
	}
	
	public ObservableList<Student> Load_Student_CGPA_Table(String Dept_ID,String Batch) throws SQLException{
		CGPA_List = FXCollections.observableArrayList();
		String Query = "Select * from "+Dept_ID+Batch+"_Stu_CGPA_Table;";
		ResultSet CGPA_Set = st.executeQuery(Query);
		while(CGPA_Set.next()) {
			long Reg_No = CGPA_Set.getLong("Reg_No");
			short Sem = CGPA_Set.getShort("Semester");
			float GPA = CGPA_Set.getFloat("GPA");
			float CGPA = CGPA_Set.getFloat("CGPA");
			float GP = CGPA_Set.getFloat("Tot_Grade_Points");
			float Credit = CGPA_Set.getFloat("Tot_Credit_Points");
			Student s = new Student();
			s.setReg_No(Reg_No);
			s.setSemester(Byte.parseByte(String.valueOf(Sem)));
			s.setGPA(GPA);
			s.setCGPA(CGPA);
			s.setTot_Credits(Credit);
			s.setTot_Grade_Points(GP);
			
			CGPA_List.add(s);
		}
		CGPA_Set.close();
		return CGPA_List;
	}
		
	public float Load_Tot_Credit(String Dept_ID,String Batch,String Reg_No,short Semester) throws SQLException {
		String Query = "select Sum(Credit) as Total_Credits from "+Dept_ID+Batch+"_student_grades g join "+Dept_ID+Batch+"_courses cc on g.Course_ID  = cc.Course_ID  and cc.Semester = ? and g.Reg_No = ? join "+Dept_ID+Batch+"_coursetypes t on cc.Course_Type = t.Course_Type and t.CGPA_Consideration = 'Yes'; ";
		float Credit = 0f;
		PreparedStatement DBpreST = con.prepareStatement(Query);
		DBpreST.setString(1, String.valueOf(Semester));
		DBpreST.setString(2, Reg_No);
		ResultSet Credit_Set = DBpreST.executeQuery();
		if(Credit_Set.next()) {
			Credit = Credit_Set.getFloat("Total_Credits");
		}
		Credit_Set.close();
		return Credit;
	}
	
	public Student Load_Points(String Dept_ID,String Batch,String Reg_No,short Semester) throws SQLException {
		String Query = "select GPA,CGPA,Tot_Grade_Points,Tot_Credit_Points from "+Dept_ID+Batch+"_stu_cgpa_table where Reg_No = ? and Semester = ?;";
		PreparedStatement DBpreST = con.prepareStatement(Query);
		DBpreST.setString(1, Reg_No);
		DBpreST.setString(2, String.valueOf(Semester));
		ResultSet Points_Set = DBpreST.executeQuery();
		Student s = null;
		if(Points_Set.next()) {
			float GP = Points_Set.getFloat("Tot_Grade_Points");
			float Credit = Points_Set.getFloat("Tot_Credit_Points");
			float GPA = Points_Set.getFloat("GPA");
			float CGPA = Points_Set.getFloat("CGPA");
			s = new Student(GP,Credit,GPA,CGPA);
		}
		return s;
	}
	
	public String Load_Semester(String Dept_ID,String Batch,String Reg_No) throws SQLException {
		String Query = "Select MAX(c.Semester) as Sem_Completed from "+Dept_ID+Batch+"_student_grades g join "+Dept_ID+Batch+"_courses c on g.Course_ID = c.Course_ID and Reg_No = "+Reg_No+";";
		ResultSet Sem_Set = st.executeQuery(Query);
		String Semester = null;
		if(Sem_Set.next()) {
			Semester = Sem_Set.getString("Sem_Completed");
		}
		Sem_Set.close();
		return Semester;
	}
	
	public String Load_Backlogs(String Dept_ID,String Batch,String Reg_No) throws SQLException {
		String Query = "select count(Grade) as Backlogs from "+Dept_ID+Batch+"_student_grades where Reg_No = ? and Grade = 'U';";
		PreparedStatement DBpreST = con.prepareStatement(Query);
		DBpreST.setString(1, Reg_No);
		ResultSet Backlogs_Set = DBpreST.executeQuery();
		String Backlogs = null;
		if(Backlogs_Set.next()) {
			Backlogs = Backlogs_Set.getString("Backlogs");
		}
		Backlogs_Set.close();
		return Backlogs;
	}
	
	public String Load_CGPA(String Dept_ID,String Batch,String Reg_No) throws SQLException {
		String Query = "select CGPA from "+Dept_ID+Batch+"_stu_cgpa_table where Semester = (select max(Semester) from "+Dept_ID+Batch+"_stu_cgpa_table group by Reg_No having Reg_No = "+Reg_No+" );";
		ResultSet CGPA_Set = st.executeQuery(Query);
		String CGPA = null;
		if(CGPA_Set.next()) {
			CGPA = CGPA_Set.getString("CGPA");
		}
		CGPA_Set.close();
		return CGPA;
	}
	
	public String Load_No_Courses() throws SQLException {
		String Query = "select Count(Course_ID) as No_Courses from courses;";
		ResultSet set = st.executeQuery(Query);
		String result = null;
		if(set.next()) {
			result = set.getString(1);
		}
		set.close();
		return result;
	}
	
	public String Load_No_Dept() throws SQLException {
		String Query = "select Count(dept_ID) as No_Dept from department;";
		ResultSet set = st.executeQuery(Query);
		String result = null;
		if(set.next()) {
			result = set.getString(1);
		}
		set.close();
		return result;
	}
	
	public String Load_No_Batch() throws SQLException {
		String Query = "select Count(distinct(Batch)) as No_Batch from batch;";
		ResultSet set = st.executeQuery(Query);
		String result = null;
		if(set.next()) {
			result = set.getString(1);
		}
		set.close();
		return result;
	}

	public String Load_No_Students() throws SQLException {
		String Query = "select Count(Reg_No) as No_Students from students;";
		ResultSet set = st.executeQuery(Query);
		String result = null;
		if(set.next()) {
			result = set.getString(1);
		}
		set.close();
		return result;
	}
	
	public void Add_Login(String Reg_No,String Date,String Time) throws SQLException {
		String Query = "insert into Login_Users Values(?,?,?)";
		PreparedStatement DBpreST = con.prepareStatement(Query);
		DBpreST.setString(1, Reg_No);
		DBpreST.setString(2, Date);
		DBpreST.setString(3, Time);
		DBpreST.executeUpdate();
		DBpreST.close();
	}
	
	ObservableList<Student> Users_List;
	public ObservableList<Student> Load_Login_Users() throws SQLException {
		Users_List = FXCollections.observableArrayList();
		String Query = "select lu.Reg_No,s.Student_Name,lu.Login_Date,lu.Login_Time from login_users lu join students s on lu.Reg_No = s.Reg_No order by Login_date DESC, Login_Time DESC;";
		ResultSet Users_Set = st.executeQuery(Query);
		while(Users_Set.next()) {
			long Reg_No = Users_Set.getLong(1);
			String Name = Users_Set.getString(2);
			String Date = Users_Set.getString(3);
			String Time = Users_Set.getString(4);
			Users_List.add(new Student(Reg_No,Name,Date,Time));
		}
		Users_Set.close();
		return Users_List;
	}
		
	public void Delete_Login_Table(String Dept,String Batch) throws SQLException {
		String Query = "delete from login_users where Reg_No in(select Reg_No from students where Dept_ID = ? and Batch = ? );";
		PreparedStatement DBpreST = con.prepareStatement(Query);
		DBpreST.setString(1, Dept);
		DBpreST.setString(2, Batch);
		DBpreST.executeUpdate();
		DBpreST.close();
	}
	
	public void Delete_Student(String Dept,String Batch) throws SQLException {
		String Query = "delete from students where Dept_ID = ? and Batch = ? ;";
		PreparedStatement DBpreST = con.prepareStatement(Query);
		DBpreST.setString(1, Dept);
		DBpreST.setString(2, Batch);
		DBpreST.executeUpdate();
		DBpreST.close();
	}
	
	public void Delete_Course(String Course_ID) throws SQLException {
		String Query = "Delete from Courses where Course_ID = ? ";
		PreparedStatement DBpreST = con.prepareStatement(Query);
		DBpreST.setString(1, Course_ID);
		DBpreST.executeUpdate();
	}
}
