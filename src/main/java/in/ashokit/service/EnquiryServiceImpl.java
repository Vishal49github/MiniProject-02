package in.ashokit.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import in.ashokit.binding.DashboardResponse;
import in.ashokit.binding.EnquiryForm;
import in.ashokit.entity.CourseEntity;
import in.ashokit.entity.EnquiryStatusEntity;
import in.ashokit.entity.StudentEnqEntity;
import in.ashokit.entity.UserDtlsEntity;
import in.ashokit.repo.CourseRepo;
import in.ashokit.repo.EnquiryStatusRepo;
import in.ashokit.repo.StudentEnqRepo;
import in.ashokit.repo.UserDtlsRepo;
import jakarta.servlet.http.HttpSession;

@Service
public class EnquiryServiceImpl implements EnquiryService {

	private final UserDtlsRepo userDtlsRepo;
	private final CourseRepo courseRepo;
	private final StudentEnqRepo studentEnqRepo;
	private final EnquiryStatusRepo enquiryStatusRepo;
	private final HttpSession session;

	public EnquiryServiceImpl(
		UserDtlsRepo userDtlsRepo,
		CourseRepo courseRepo,
		StudentEnqRepo studentEnqRepo,
		EnquiryStatusRepo enquiryStatusRepo,
		HttpSession session
	) {
		this.userDtlsRepo = userDtlsRepo;
		this.courseRepo = courseRepo;
		this.studentEnqRepo = studentEnqRepo;
		this.enquiryStatusRepo = enquiryStatusRepo;
		this.session = session;
	}

	// ✅ Updated to accept userId instead of email
	@Override
	public DashboardResponse getDashBoardData(Integer userId) {

		DashboardResponse response = new DashboardResponse();

		Optional<UserDtlsEntity> optional = userDtlsRepo.findById(userId);

		if (optional.isPresent()) {
			UserDtlsEntity userEntity = optional.get();
			List<StudentEnqEntity> enquiries = userEntity.getEnquiries();

			int totalCnt = enquiries.size();

			int enrolledCnt = (int) enquiries.stream().filter(e -> "ENROLLED".equalsIgnoreCase(e.getEnquiryStatus()))
					.count();

			int lostCnt = (int) enquiries.stream().filter(e -> "LOST".equalsIgnoreCase(e.getEnquiryStatus())).count();

			response.setTotalEnqCount(totalCnt);
			response.setEnrolledCount(enrolledCnt);
			response.setLostCount(lostCnt);
		}

		return response;
	}

	@Override
	public List<String> getCourses() {
		List<CourseEntity> findAll = courseRepo.findAll();

		List<String> names = new ArrayList<>();

		for (CourseEntity entity : findAll) {
			names.add(entity.getCourseName());
		}

		return names;
	}

	@Override
	public List<String> getStatuses() {

		List<EnquiryStatusEntity> findAll = enquiryStatusRepo.findAll();

		List<String> statusList = new ArrayList<>();

		for (EnquiryStatusEntity entity : findAll) {
			statusList.add(entity.getAccStatus());
		}
		return statusList;
	}

	@Override
	public boolean saveEnquiries(EnquiryForm form) {
		StudentEnqEntity stdEntity = new StudentEnqEntity();

		BeanUtils.copyProperties(form, stdEntity);

		Integer userId = (Integer) session.getAttribute("userId");

		Optional<UserDtlsEntity> userEntity = userDtlsRepo.findById(userId);

		if (userEntity.isPresent()) {
			stdEntity.setUser(userEntity.get());
			studentEnqRepo.save(stdEntity);
			return true;
		} else {
			// Optional: log warning or handle gracefully
			return false;
		}
	}

	@Override
	public List<EnquiryForm> getEnquiries(Integer userId) {

	    // Get UserDtlsEntity object from userId
	    Optional<UserDtlsEntity> userOpt = userDtlsRepo.findById(userId);

	    // If user not found, return empty list
	    if (!userOpt.isPresent()) {
	        return new ArrayList<>();
	    }

	    UserDtlsEntity userEntity = userOpt.get();

	    // Get all StudentEnqEntity objects for the user
	    List<StudentEnqEntity> entities = studentEnqRepo.findByUser(userEntity);

	    List<EnquiryForm> formList = new ArrayList<>();

	    // Copy data from entity to binding class
	    for (StudentEnqEntity entity : entities) {
	        EnquiryForm form = new EnquiryForm();
	        BeanUtils.copyProperties(entity, form);
	        formList.add(form);
	    }

	    return formList;
	}

	@Override
	public List<EnquiryForm> searchEnquiries(Integer userId, String course, String status) {
		List<EnquiryForm> allEnquiries = getEnquiries(userId);
	    return allEnquiries.stream()
	            .filter(e -> (course == null || course.isBlank() || course.equals(e.getCourseName())))
	            .filter(e -> (status == null || status.isBlank() || status.equals(e.getEnquiryStatus())))
	            .toList();
	}

}
