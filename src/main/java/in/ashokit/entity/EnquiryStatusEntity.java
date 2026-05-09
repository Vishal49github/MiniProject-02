package in.ashokit.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class EnquiryStatusEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE)
	private Integer accStatusId;
	private String accStatus;
	
	public Integer getAccStatusId() {
		return accStatusId;
	}
	public void setAccStatusId(Integer accStatusId) {
		this.accStatusId = accStatusId;
	}
	public String getAccStatus() {
		return accStatus;
	}
	public void setAccStatus(String accStatus) {
		this.accStatus = accStatus;
	}
	
	
	
	
}
