package application.Controller.Entities;

public class Department {
	
	private String Dept_ID;
	private String Dept_Name;
	private short Batch;
	
	public Department(String Dept_ID,String Dept_Name) {
		this.Dept_ID = Dept_ID;
		this.Dept_Name = Dept_Name;
	}
	
	public Department(short Batch,String Dept_ID) {
		this.Batch = Batch;
		this.Dept_ID = Dept_ID;
	}
	
	public Department() {
	}

	public String getDept_ID() {
		return Dept_ID;
	}

	public String getDept_Name() {
		return Dept_Name;
	}

	public short getBatch() {
		return Batch;
	}

	public void setDept_ID(String Dept_ID) {
		this.Dept_ID = Dept_ID;
	}

	public void setDept_Name(String Dept_Name) {
		this.Dept_Name = Dept_Name;
	}
	
	public void setBatch(short Batch) {
		this.Batch = Batch;
	}

}
