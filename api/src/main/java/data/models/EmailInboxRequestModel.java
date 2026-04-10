package data.models;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Builder
@Data
public class EmailInboxRequestModel implements EditableModel<EmailInboxRequestModel> {
    private String dateTimeReceived;
    private String storageFolderId;
    private String emailFromAddress;
    private String emailToAddress;
    private String sourceOfCase;
    private String emailSubject;
    private boolean emailHasAttachment;
    private boolean emailHasBody;
    private boolean emailHasSubject;
    private String ownerId;
    private List<SourceDocumentModel> sourceDocuments;

    @Override
    public EmailInboxRequestModel editOf(EmailInboxRequestModel model) {
        EmailInboxRequestModel.EmailInboxRequestModelBuilder builder = EmailInboxRequestModel.builder();
        builder.dateTimeReceived(dateTimeReceived == null ? model.getDateTimeReceived() : dateTimeReceived);
        builder.storageFolderId(storageFolderId == null ? model.getStorageFolderId() : storageFolderId);
        builder.emailFromAddress(emailFromAddress == null ? model.getEmailFromAddress() : emailFromAddress);
        builder.emailToAddress(emailToAddress == null ? model.getEmailToAddress() : emailToAddress);
        builder.sourceOfCase(sourceOfCase == null ? model.getSourceOfCase() : sourceOfCase);
        builder.emailSubject(emailSubject == null ? model.getEmailSubject() : emailSubject);
        builder.emailHasAttachment(emailHasAttachment == model.isEmailHasAttachment() ? model.isEmailHasAttachment() : emailHasAttachment);
        builder.emailHasBody(emailHasBody == model.isEmailHasBody() ? model.isEmailHasBody() : emailHasBody);
        builder.emailHasSubject(emailHasSubject == model.isEmailHasSubject() ? model.isEmailHasSubject() : emailHasSubject);
        builder.ownerId(ownerId == null ? model.getOwnerId() : ownerId);
        builder.sourceDocuments(sourceDocuments == null ? model.getSourceDocuments() : sourceDocuments);
        return builder.build();
    }
}