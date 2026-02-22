
public abstract class Student {
	
	protected int studentId;
	protected String studentName;
	protected String departement;
	protected String gender;
	protected String category;
	protected double collegeFee;
	
	
	public int getStudentId() {
		return studentId;
	}
	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}
	public String getStudentName() {
		return studentName;
	}
	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}
	public String getDepartement() {
		return departement;
	}
	public void setDepartement(String departement) {
		this.departement = departement;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public double getCollegeFee() {
		return collegeFee;
	}
	public void setCollegeFee(double collegeFee) {
		this.collegeFee = collegeFee;
	}
	
	public Student(int studentId, String studentName, String departement, String gender, String category,
			double collegeFee) {
		super();
		this.studentId = studentId;
		this.studentName = studentName;
		this.departement = departement;
		this.gender = gender;
		this.category = category;
		this.collegeFee = collegeFee;
	}
	
	public abstract double calculateTotalFee();
	

}
