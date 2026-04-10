package data.models.caseintake;


import data.picklists.ACKStatus;
import data.picklists.BusinessUnit;
import data.picklists.DocumentExtractionStatusCIIB;
import data.enums.caseintake.ItemStatus;
import data.picklists.IntakeJustificationType;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Builder
@Getter
@Setter
@EqualsAndHashCode
@ToString
public class IntakeComponentModel {

    String intakeId;
    String intakeNumber;
    String archiveJustification;
    String ownerId;
    String countryOfIncidence;
    String caseType;
    String caseCategory;
    String caseSerious;
    String periodicReportingCaseType;
    String status;
    LocalDateTime archiveDate;
    LocalDate manufacturerReceiptDate;
    LocalDate localReceiptDate;
    LocalDate centralReceiptDate;
    BusinessUnit businessUnits;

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

    private String mrdJustification;

    private String justificationText;
    private IntakeJustificationType justificant_type;
}