package es.soaint.sys.notification.api.models;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmailAttachment {
    private String filename;
    private String contentType; // ejemplo: application/pdf, image/png
    private String base64Data;
}