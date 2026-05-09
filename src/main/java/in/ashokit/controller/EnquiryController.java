package in.ashokit.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import in.ashokit.binding.DashboardResponse;
import in.ashokit.binding.EnquiryForm;
import in.ashokit.service.EnquiryService;
import jakarta.servlet.http.HttpSession;
import static in.ashokit.constants.AppConstants.*;

@Controller
public class EnquiryController {

	private final EnquiryService enqService;
	private final HttpSession session;

	public EnquiryController(EnquiryService enqService, HttpSession session) {
	    this.enqService = enqService;
	    this.session = session;
	}

	@GetMapping("/dashboardpage")
	public String dashboardResponse(Model model) {
		Integer userId = (Integer) session.getAttribute(SESSION_USER_ID);
		if (userId == null) {
			return "redirect:/login";
		}
		DashboardResponse dashboardData = enqService.getDashBoardData(userId);
		model.addAttribute("dashboardData", dashboardData);
		return "dashboardresponse";
	}

	@GetMapping("/enquiry")
	public String enquiryPage(Model model) {
		initForm(model);
		return "add-enquiry";
	}

	@PostMapping("/addEnq")
	public String addEnq(@ModelAttribute("formObj") EnquiryForm formObj, Model model) {
		boolean status = enqService.saveEnquiries(formObj);

		if (status) {
			model.addAttribute("successMsg", ENQUIRY_SUCCESS);
		} else {
			model.addAttribute("errMsg", "Error occurred");
		}

		initForm(model);
		return "add-enquiry";
	}

	@GetMapping("/view-enquiries")
	public String viewEnquiries(Model model) {
		Integer userId = (Integer) session.getAttribute(SESSION_USER_ID);
		if (userId == null) {
			return "redirect:/login";
		}

		List<EnquiryForm> enquiries = enqService.getEnquiries(userId);
		model.addAttribute("enquiries", enquiries);

		loadDropDownData(model); // ✅ reusable logic here

		return "view-enquiries";
	}
	
	// Add in your EnquiryController or a separate @RestController
	@GetMapping("/filter-enquiries")
	@ResponseBody
	public List<EnquiryForm> filterEnquiries(@RequestParam String course, @RequestParam String status) {
	    Integer userId = (Integer) session.getAttribute(SESSION_USER_ID);
	    return enqService.searchEnquiries(userId, course, status);
	}


	// 🔁 Loads dropdowns only
	private void loadDropDownData(Model model) {
		List<String> courses = enqService.getCourses();
		List<String> statuses = enqService.getStatuses();
		model.addAttribute("courseName", courses);
		model.addAttribute("statusNames", statuses);
	}

	// 🔁 Loads form + dropdowns
	private void initForm(Model model) {
		model.addAttribute("formObj", new EnquiryForm());
		loadDropDownData(model);
	}
}
