package nationalfund.gov.in.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;

@Service("emailService")
public class EmailService {

	  private JavaMailSender javaMailSender;
	  

	    @Autowired
	    public EmailService(JavaMailSender javaMailSender) {
	        this.javaMailSender = javaMailSender;
	    }

	    @Async
	    public void sendEmail(SimpleMailMessage email) {
	        javaMailSender.send(email); 
	    }
	    
	    public void sendSimpleMessage(String to, String subject, String text) {
	        MimeMessage message = javaMailSender.createMimeMessage();
	        MimeMessageHelper helper = new MimeMessageHelper(message);
	        try {
	            helper.setTo(to);
	            helper.setSubject(subject);
	            helper.setText(text);
	        } catch (MessagingException e) {
	            e.printStackTrace();
	        }
	        javaMailSender.send(message);
	    }
}
