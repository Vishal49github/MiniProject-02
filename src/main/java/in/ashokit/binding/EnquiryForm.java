package in.ashokit.binding;

public class EnquiryForm {

    private String studentName;
    private Long phno;
    private String classMode;
    private String courseName;
    private String enquiryStatus; // Optional: defaulted to "NEW" in DB
   
    
	@Override
	public String toString() {
		return "EnquiryForm [studentName=" + studentName + ", phno=" + phno + ", classMode=" + classMode
				+ ", courseName=" + courseName + ", enquiryStatus=" + enquiryStatus + "]";
	}
	public String getStudentName() {
		return studentName;
	}
	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}
	public Long getPhno() {
		return phno;
	}
	public void setPhno(Long phno) {
		this.phno = phno;
	}
	public String getClassMode() {
		return classMode;
	}
	public void setClassMode(String classMode) {
		this.classMode = classMode;
	}
	public String getCourseName() {
		return courseName;
	}
	public void setCourseName(String courseName) {
		this.courseName = courseName;
	}
	public String getEnquiryStatus() {
		return enquiryStatus;
	}
	public void setEnquiryStatus(String enquiryStatus) {
		this.enquiryStatus = enquiryStatus;
	}
    
    
}
