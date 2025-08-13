package es.soaint.sys.notification.api.models;

import java.util.List;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmailRequest {
    private String to;
    private String subject;
    private String body;
    private List<EmailAttachment> attachments; // nuevo campo
}