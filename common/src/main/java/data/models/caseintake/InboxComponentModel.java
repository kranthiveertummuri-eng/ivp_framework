package data.models.caseintake;

import data.picklists.ACKStatus;
import data.picklists.DocumentExtractionStatusCIIB;
import data.enums.caseintake.ItemStatus;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;
import data.models.EditableModel;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Builder
@Getter
@EqualsAndHashCode
@ToString
public class InboxComponentModel implements EditableModel<InboxComponentModel>, Serializable {

    private static final long serialVersionUID = 5270729075612777529L;
    private String inboxItem;
    private String intakeItem;
    private String caseItem;
    private String caseNumber;
    private String channel;
    private String ownerLastName;
    private LocalDate date;
    private ItemStatus itemStatus;
    private DocumentExtractionStatusCIIB documentProcessingStatus;
    private ACKStatus ackStatus;
    private String id;
    private String emailSubject;
    private String comment;
    private String fileName;
    private LocalDateTime createdDate;
    private LocalDateTime lastModifiedDate;
    private String mdnStatus;

    @Override
    public InboxComponentModel editOf(InboxComponentModel model) {
        InboxComponentModel.InboxComponentModelBuilder builder = InboxComponentModel.builder();
        builder.inboxItem(inboxItem == null ? model.getInboxItem() : inboxItem);
        builder.intakeItem(intakeItem == null ? model.getIntakeItem() : intakeItem);
        builder.channel(channel == null ? model.getChannel() : channel);
        builder.ownerLastName(ownerLastName == null ? model.getOwnerLastName() : ownerLastName);
        builder.date(date == null ? model.getDate() : date);
        builder.itemStatus(itemStatus == null ? model.getItemStatus() : itemStatus);
        builder.documentProcessingStatus(documentProcessingStatus == null ? model.getDocumentProcessingStatus() : documentProcessingStatus);
        builder.ackStatus(ackStatus == null ? model.getAckStatus() : ackStatus);
        builder.id(id == null ? model.getId() : id);
        builder.emailSubject(emailSubject == null ? model.getEmailSubject() : emailSubject);
        builder.comment(comment == null ? model.getComment() : comment);
        builder.createdDate(createdDate == null ? model.createdDate : createdDate);
        builder.lastModifiedDate(lastModifiedDate == null ? model.lastModifiedDate : lastModifiedDate);
        return builder.build();
    }
}