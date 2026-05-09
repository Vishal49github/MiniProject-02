package in.ashokit.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import in.ashokit.binding.LoginForm;
import in.ashokit.binding.SignUpForm;
import in.ashokit.binding.UnlockForm;
import in.ashokit.service.UserService;
import jakarta.servlet.http.HttpSession;

import static in.ashokit.constants.AppConstants.*;
import static in.ashokit.constants.ControllerConstants.*;

@Controller
public class UserController {

    private static final Logger LOGGER = LoggerFactory.getLogger(UserController.class);

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/signup")
    public String signUpPage(Model model) {
        model.addAttribute(ATTR_USER, new SignUpForm());
        return "signup";
    }

    @PostMapping("/signup")
    public String handleSignUp(@ModelAttribute(ATTR_USER) SignUpForm form, Model model) {
        boolean status = userService.signup(form);
        if (status) {
            LOGGER.info("Signup successful for email: {}", form.getEmail());
            model.addAttribute(ATTR_SUCCESS_MSG, SIGNUP_SUCCESS);
            return "redirect:/login";
        } else {
            model.addAttribute(ATTR_ERROR_MSG, SIGNUP_ERROR);
        }
        return "signup";
    }

    @GetMapping("/unlock")
    public String unlockPage(@RequestParam String email, Model model) {
        UnlockForm unlockForm = new UnlockForm();
        unlockForm.setEmail(email);
        model.addAttribute(ATTR_UNLOCK, unlockForm);
        return "unlock";
    }

    @PostMapping("/unlock")
    public String unlockUserAccount(@ModelAttribute(ATTR_UNLOCK) UnlockForm unlock, Model model) {
        if (unlock.getNewPwd().equals(unlock.getConfirmPwd())) {
            boolean status = userService.unlockAccount(unlock);
            if (status) {
                LOGGER.info("Account unlocked for email: {}", unlock.getEmail());
                model.addAttribute(ATTR_SUCCESS_MSG, UNLOCK_SUCCESS);
            } else {
                model.addAttribute(ATTR_ERROR_MSG, TEMP_PASSWORD_ERROR);
            }
        } else {
            model.addAttribute(ATTR_ERROR_MSG, PASSWORD_MISMATCH);
        }
        return "unlock";
    }

    @GetMapping("/login")
    public String loginPage(Model model) {
        model.addAttribute(ATTR_LOGIN_FORM, new LoginForm());
        return "login";
    }

    @PostMapping("/login")
    public String loginPage(@ModelAttribute(ATTR_LOGIN_FORM) LoginForm form, Model model, HttpSession session) {
        String status = userService.login(form);
        if (LOGIN_SUCCESS.equals(status)) {
            Integer userId = userService.getUserIdByEmail(form.getEmail());
            session.setAttribute(SESSION_USER_ID, userId);
            LOGGER.info("Login success for user ID: {}", userId);
            return "redirect:/dashboardpage";
        }
        model.addAttribute(ATTR_ERROR_MSG, status);
        return "login";
    }

    @GetMapping("/forgotPwd")
    public String forgotPassword() {
        return "forgotPwd";
    }

    @PostMapping("/forgotPwd")
    public String handleForgotPassword(@RequestParam("email") String email, Model model) {
        String status = userService.recoverPassword(email);
        if (status.startsWith(RECOVERY_SUCCESS)) {
            model.addAttribute(ATTR_SUCCESS_MSG, FORGOT_SUCCESS);
        } else {
            model.addAttribute(ATTR_ERROR_MSG, status);
        }
        return "forgotPwd";
    }
}
