package br.com.fintech.bo;

import org.apache.commons.mail.DefaultAuthenticator;
import org.apache.commons.mail.SimpleEmail;

import br.com.fintech.exception.EmailException;


public class EmailBO {
	public void enviarEmail(String destinatario, String assunto, String mensagem) throws EmailException {

		final String emailAdress = "fiapfintech5@gmail.com";
		final String password = "teste123fiap";

		SimpleEmail email = new SimpleEmail();
		email.setHostName("smtp.gmail.com");
		email.setSmtpPort(465);
		email.setAuthenticator(new DefaultAuthenticator(emailAdress, password));
		email.setSSLOnConnect(true);
		
		try {
			email.setFrom(emailAdress);
			email.setSubject(assunto);
			email.setMsg(mensagem);
			email.addTo(destinatario);
			email.send();
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		/*
		 * final String username = "fiapfintech5@gmail.com"; final String password =
		 * "teste123fiap";
		 * 
		 * Properties props = new Properties(); props.put("mail.smtp.auth", "true");
		 * props.put("mail.smtp.starttls.enable", "true"); props.put("mail.smtp.host",
		 * "smtp.gmail.com"); props.put("mail.smtp.port", "587");
		 * 
		 * Session session = Session.getInstance(props, new Authenticator() { protected
		 * PasswordAuthentication getPasswordAuthentication() { return new
		 * PasswordAuthentication(username, password); } });
		 * 
		 * try {
		 * 
		 * Message email = new MimeMessage(session);
		 *  email.setFrom(new InternetAddress(username));
		 *  email.setRecipients(Message.RecipientType.TO, InternetAddress.parse(destinatario));
		 *  email.setSubject(assunto);
		 * email.setText(mensagem);
		 * 
		 * Transport.send(email);
		 * 
		 * } catch (MessagingException e) { e.printStackTrace(); throw new
		 * EmailException("Erro ao enviar o e-mail"); }
		 */
	}
}
