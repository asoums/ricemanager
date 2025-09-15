package com.asdigits.businessapp.ricemanager.service;

import com.asdigits.businessapp.ricemanager.model.Relance;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;


    public boolean sendEmail(String email) {
        try {
            SimpleMailMessage mail = new SimpleMailMessage();
            mail.setFrom("nanan.notification@maprodis.ci");
            mail.setTo(email);
            mail.setCc(email);
            mail.setSubject("TEST");
            mail.setText("Mon message");
            mailSender.send(mail);
            return true;
        }catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public void sendContactEmail(String to, String name, String objet, String email, String message) {
        SimpleMailMessage mail = new SimpleMailMessage();
        mail.setTo("work.aboubakar@gmail.com");
        mail.setSubject(objet);
        mail.setText("Nom: " + name + "\nEmail: " + email + "\nMessage:\n" + message);
        mailSender.send(mail);
    }

    public boolean sendMailDiffusion(Relance relance,String emails) {
        try {
            String[] destinataires = emails.split(";");

            String content = String.format("""
                <html>
                  <body style="font-family: Arial, sans-serif; color:#333; line-height:1.5;">
                    <h2 style="color:#2c3e50;">Détails de la relance</h2>
                    <p><strong>Client :</strong> %s</p>
                    <p><strong>Vente concernée :</strong> %s</p>
                    <p><strong>Date de relance :</strong> %s</p>
                    <p><strong>Notes :</strong> %s</p>
                    <hr style="margin:20px 0; border:none; border-top:1px solid #ccc;"/>
                    <p>Merci de mettre à jour le statut de la relance une fois celle-ci effectuée.</p>
                    <p>Cordialement,<br/> 
                    <em>Maprodis – Gestion des relances</em></p>
                  </body>
                </html>
                """,
                    relance.getClient().getNom(),
                    relance.getVente().getNumVente(),
                    relance.getDateProgrammee(),
                    relance.getNotes() == null ? "Aucune" : relance.getNotes()
            );


            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, false);
            helper.setFrom("nanan.notification@maprodis.ci", "Maprodis - Notification Nanan");
            helper.setTo(destinataires);
            helper.setSubject("Relance client à effectuer - "+relance.getClient().getNom());
            helper.setText(content, true);

            /*FileSystemResource file = new FileSystemResource(new File(pathToAttachment));
            helper.addAttachment(nom,file);*/

            mailSender.send(message);

            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean sendMail(Relance relance,String email) {
        try {

            String content = String.format("""
                <html>
                  <body style="font-family: Arial, sans-serif; color:#333; line-height:1.5;">
                    <h2 style="color:#2c3e50;">Détails de la relance</h2>
                    <p><strong>Client :</strong> %s</p>
                    <p><strong>Vente concernée :</strong> %s</p>
                    <p><strong>Date de relance :</strong> %s</p>
                    <p><strong>Notes :</strong> %s</p>
                    <hr style="margin:20px 0; border:none; border-top:1px solid #ccc;"/>
                    <p>Merci de mettre à jour le statut de la relance une fois celle-ci effectuée.</p>
                    <p>Cordialement,<br/> 
                    <em>Maprodis – Gestion des relances</em></p>
                  </body>
                </html>
                """,
                    relance.getClient().getNom(),
                    relance.getVente().getNumVente(),
                    relance.getDateProgrammee(),
                    relance.getNotes() == null ? "Aucune" : relance.getNotes()
            );

            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, false);
            helper.setFrom("nanan.notification@maprodis.ci", "Maprodis - Notification Nanan");
            helper.setTo(email);
            helper.setSubject("Relance client à effectuer - "+relance.getClient().getNom());
            helper.setText(content, true);

            /*FileSystemResource file = new FileSystemResource(new File(pathToAttachment));
            helper.addAttachment(nom,file);*/

            mailSender.send(message);

            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}