package es.soaint.sys.notification.api.routes;

import es.soaint.sys.notification.api.models.EmailAttachment;
import es.soaint.sys.notification.api.models.EmailRequest;
import es.soaint.sys.notification.config.NotificationProperties;
import org.apache.camel.Exchange;
import org.apache.camel.Processor;
import org.apache.camel.builder.RouteBuilder;
import org.apache.camel.attachment.AttachmentMessage;
import org.apache.camel.model.dataformat.JsonLibrary;
import org.springframework.stereotype.Component;

import jakarta.activation.DataHandler;
import jakarta.activation.DataSource;
import jakarta.mail.util.ByteArrayDataSource;
import java.util.Base64;
import java.util.List;

@Component
public class NotificationRoute extends RouteBuilder {

    private final NotificationProperties props;

    public NotificationRoute(NotificationProperties props) {
        this.props = props;
    }

    @Override
    public void configure() {

        rest("/send")
                .post("/email")
                .type(EmailRequest.class)
                .description("Envía una notificación por correo")
                .to("direct:sendEmail");

        from("direct:sendEmail")
                .routeId("send-email-route")
                .unmarshal().json(JsonLibrary.Jackson, EmailRequest.class)
                .log("Enviando correo a ${body.to}")
                .setHeader("To", simple("${body.to}"))
                .setHeader("Subject", simple("${body.subject}"))
                .setHeader("From", constant(props.getFrom()))
                .setHeader("Content-Type", constant("text/html; charset=UTF-8"))
                .process(new Processor() {
                    @Override
                    public void process(Exchange exchange) throws Exception {
                        EmailRequest email = exchange.getMessage().getBody(EmailRequest.class);
                        AttachmentMessage attachmentMessage = exchange.getMessage(AttachmentMessage.class);

                        if (email.getAttachments() != null) {
                            for (EmailAttachment attachment : email.getAttachments()) {
                                byte[] fileBytes = Base64.getDecoder().decode(attachment.getBase64Data());
                                DataSource dataSource = new ByteArrayDataSource(fileBytes, attachment.getContentType());
                                DataHandler dataHandler = new DataHandler(dataSource);
                                attachmentMessage.addAttachment(attachment.getFilename(), dataHandler);
                            }
                        }

                        attachmentMessage.setBody(email.getBody());
                    }
                })
                .toF("smtp://%s:%d?username=%s&password=%s&mail.smtp.starttls.enable=%s",
                        props.getHost(),
                        props.getPort(),
                        props.getUsername(),
                        props.getPassword(),
                        props.isTls())
                .setHeader(Exchange.HTTP_RESPONSE_CODE, constant(200))
                .setBody(constant("Correo enviado exitosamente"));
    }
}