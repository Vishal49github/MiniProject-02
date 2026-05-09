package in.ashokit.service;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import in.ashokit.binding.LoginForm;
import in.ashokit.binding.SignUpForm;
import in.ashokit.binding.UnlockForm;
import in.ashokit.entity.UserDtlsEntity;
import in.ashokit.repo.UserDtlsRepo;
import in.ashokit.util.EmailUtils;
import in.ashokit.util.PwdUtils;
import static in.ashokit.constants.AppConstants.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class UserServiceImpl implements UserService {

	private final UserDtlsRepo userRepo;
	private final EmailUtils emailUtils;

	private static final Logger logger = LoggerFactory.getLogger(UserServiceImpl.class);

	// ✅ Constructor injection
	public UserServiceImpl(UserDtlsRepo userRepo, EmailUtils emailUtils) {
		this.userRepo = userRepo;
		this.emailUtils = emailUtils;
	}

	@Override
	public boolean signup(SignUpForm form) {

		UserDtlsEntity userRecord = userRepo.findByEmail(form.getEmail());

		if (userRecord != null) {
			return false;
		}

		// Copy binding properties from form to entity
		UserDtlsEntity entity = new UserDtlsEntity();
		BeanUtils.copyProperties(form, entity);

		// Generate temporary password (length 6, adjust as needed)
		String tempPwd = PwdUtils.generatePwd(6);

		// Set generated password in entity
		entity.setPwd(tempPwd);

		// Set account status as LOCKED initially
		entity.setAccStatus(STATUS_LOCKED);

		userRepo.save(entity);

		String to = form.getEmail();
		String subject = "Unlock your account Vishal IT";

		StringBuilder body = new StringBuilder();

		body.append("<h1> Use below temporary password to unlock account</h1>");
		body.append("<p>Temporary Password: <b>" + tempPwd + "</b></p>");
		body.append("<p><a href=\"http://localhost:8080/unlock?email=" + to
				+ "\">Click here to unlock your account</a></p>");

		emailUtils.sendEmail(to, subject, body.toString());

		// Return the temporary password (or handle as per your flow)
		return true;
	}

	@Override
	public boolean unlockAccount(UnlockForm form) {

		UserDtlsEntity entity = userRepo.findByEmail(form.getEmail());

		if (entity.getPwd().equals(form.getTempPwd())) {
			entity.setPwd(form.getNewPwd());
			entity.setAccStatus(STATUS_UNLOCKED);
			userRepo.save(entity);
			return true;
		}

		return false;
	}

	@Override
	public String login(LoginForm form) {

		UserDtlsEntity entity = userRepo.findByEmailAndPwd(form.getEmail(), form.getPwd());

		if (entity == null) {
			return INVALID_CREDENTIALS;
		}
		if (STATUS_LOCKED.equals(entity.getAccStatus())) {
			return ACCOUNT_LOCKED;
		}

		return "success";
	}

	@Override
	public String recoverPassword(String email) {
		// Fetch user by email
		UserDtlsEntity user = userRepo.findByEmail(email);

		if (user == null) {
			return INVALID_EMAIL;
		}

		// Retrieve password (ensure plain text storage for recovery)
		String password = user.getPwd();
		String subject = "Your Account Password";
		String body = "Your password is: " + password;

		try {
			// Send email with password
			emailUtils.sendEmail(email, subject, body);
			return RECOVERY_SUCCESS;
		} catch (Exception e) {
			logger.error("Exception occurred while sending email", e);
			return EMAIL_FAILURE;
		}
	}

	@Override
	public Integer getUserIdByEmail(String email) {
		UserDtlsEntity entity = userRepo.findByEmail(email);
		return (entity != null) ? entity.getUserId() : null;
	}

}
