package in.ashokit.service;

import java.util.List;

import org.springframework.stereotype.Service;

import in.ashokit.binding.DashboardResponse;
import in.ashokit.binding.EnquiryForm;

@Service
public interface EnquiryService {

	public DashboardResponse getDashBoardData(Integer userId);
	
	public List<String> getCourses();
	
	public  List<String> getStatuses();

	public boolean saveEnquiries(EnquiryForm form);

	public List<EnquiryForm> getEnquiries(Integer userId);
	
	public List<EnquiryForm> searchEnquiries(Integer userId, String course, String status);

}
