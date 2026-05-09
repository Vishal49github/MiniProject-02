package in.ashokit.util;

import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Component;

import jakarta.mail.internet.MimeMessage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component
public class EmailUtils {
	
	private static final Logger logger = LoggerFactory.getLogger(EmailUtils.class);


	private final JavaMailSender mailSender;
	
    public EmailUtils(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }
	
	public boolean sendEmail(String to,String subject,String body) {
		boolean isSent =false;
		
		try {
			MimeMessage message= mailSender.createMimeMessage();
			MimeMessageHelper helper=new MimeMessageHelper(message,true);
			helper.setTo(to);
			helper.setSubject(subject);
			helper.setText(body,true);        //true indicate html content
			mailSender.send(message);
			isSent=true;
			logger.info("Email sent successfully to {}", to);
		}catch (Exception e) {
			logger.error("Failed to send email to {} with subject '{}'", to, subject, e);
			isSent=false;
		}
		return isSent;
	}

}
