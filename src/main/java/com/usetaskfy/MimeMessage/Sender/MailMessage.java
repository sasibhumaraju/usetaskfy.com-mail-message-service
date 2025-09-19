package com.usetaskfy.MimeMessage.Sender;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class MailMessage {
    @NonNull
    private String to;
    @NonNull
    private String subject;
    @NonNull
    private String content;
    private boolean showHtml;
}
