package in.ashokit.binding;

public class DashboardResponse {

    private Integer totalEnqCount;
    private Integer enrolledCount;
    private Integer lostCount;
	
	public Integer getTotalEnqCount() {
		return totalEnqCount;
	}
	public void setTotalEnqCount(Integer totalEnqCount) {
		this.totalEnqCount = totalEnqCount;
	}
	public Integer getEnrolledCount() {
		return enrolledCount;
	}
	public void setEnrolledCount(Integer enrolledCount) {
		this.enrolledCount = enrolledCount;
	}
	public Integer getLostCount() {
		return lostCount;
	}
	public void setLostCount(Integer lostCount) {
		this.lostCount = lostCount;
	}
	
}
