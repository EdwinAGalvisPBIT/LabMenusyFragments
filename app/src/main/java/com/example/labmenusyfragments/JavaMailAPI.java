package com.example.labmenusyfragments;

import android.content.Context;
import android.os.AsyncTask;
import android.widget.Toast;

import java.util.Properties;
import javax.mail.Authenticator;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

public class JavaMailAPI extends AsyncTask<Void, Void, Boolean> {

    private final Context context;
    private final String email;
    private final String subject;
    private final String message;

    // ✅ Credenciales del remitente (usa variables finales o constantes externas en producción)
    private static final String SENDER_EMAIL = "tucorreo@gmail.com";
    private static final String SENDER_PASSWORD = "tupassworddeapp";

    public JavaMailAPI(Context context, String email, String subject, String message) {
        this.context = context;
        this.email = email;
        this.subject = subject;
        this.message = message;
    }

    @Override
    protected Boolean doInBackground(Void... voids) {
        try {
            // Configuración de propiedades del servidor SMTP
            Properties props = new Properties();
            props.put("mail.smtp.host", "smtp.gmail.com");
            props.put("mail.smtp.socketFactory.port", "465");
            props.put("mail.smtp.socketFactory.class", "javax.net.ssl.SSLSocketFactory");
            props.put("mail.smtp.auth", "true");
            props.put("mail.smtp.port", "465");

            // Autenticación de sesión
            Session session = Session.getDefaultInstance(props, new Authenticator() {
                @Override
                protected PasswordAuthentication getPasswordAuthentication() {
                    return new PasswordAuthentication(SENDER_EMAIL, SENDER_PASSWORD);
                }
            });

            // Crear el mensaje
            MimeMessage mimeMessage = new MimeMessage(session);
            mimeMessage.setFrom(new InternetAddress(SENDER_EMAIL));
            mimeMessage.addRecipient(Message.RecipientType.TO, new InternetAddress(email));
            mimeMessage.setSubject(subject);
            mimeMessage.setText(message);

            // Enviar
            Transport.send(mimeMessage);

            return true; // ✅ Envío exitoso

        } catch (MessagingException e) {
            e.printStackTrace(); // 🚫 Error durante envío
            return false;
        }
    }

    @Override
    protected void onPostExecute(Boolean success) {
        super.onPostExecute(success);
        if (success) {
            Toast.makeText(context, "✅ Mensaje enviado exitosamente", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(context, "❌ Error al enviar el mensaje. Intenta de nuevo.", Toast.LENGTH_LONG).show();
        }
    }
}

//REVISADO OK


