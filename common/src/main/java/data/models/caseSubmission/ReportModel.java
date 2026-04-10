package data.models.caseSubmission;

import data.enums.casesubmission.reportscheduler.*;
import data.picklists.OutputTypePicklist;
import data.picklists.ReportStatusPicklist;
import data.picklists.ReportTypePicklist;
import data.picklists.SchedulingMethodPicklist;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;


@Getter
@EqualsAndHashCode
@ToString
@Setter
public class ReportModel {
    private Integer id;
    private String displayName;
    private String reportName;
    private Integer submission;
    private ReportSpelialistGroup reportSpelialistGroup;
    private Integer reportDueIn;
    private Country primaryReporterCountry;
    private String license;
    private String licenseNumber;
    private String licenseType;
    private String productType;
    private String justification;
    private String product;
    private String outputType;
    private CaseInitialFU followUp;
    private String reportForm;
    private ProfileName profileName;
    private String destination;
    private String timeline;
    private Boolean predefinedTimeline;
    private LocalDateTime dueDate;
    private LocalDate day0;
    private LocalDate awareDate;
    private String status;
    private String reportId;
    private String caseId;
    private LocalDate submitted;
//    private LocalDate transmittedDate;
    private Type type;
    private String ackId;
    private String ackStatus;
    private Boolean approvalRequirement;
    private String approvalRequirementText;
    private Boolean protectConfidentiality;
    private Boolean protectStudyInformation;
    private String reportCategory;
    private LocalDateTime reportGeneratedDate;
    private LocalDateTime centralReceiptDate;
    private LocalDateTime mdnReceivedDate;
    private LocalDateTime scheduledDate;
    private LocalDateTime reportDateAcknowledged;
    private LocalDateTime reportDateSubmissionInitiated;
    private LocalDateTime reportDateTransmittedGateway;
    private LocalDateTime reportDateDocumentAdded;
    private LocalDateTime reportDateSubmitted;
    private LocalDateTime reportDateApproved;
    private LocalDateTime reportDateTransmitted;
    private String documentName;
    private String nonSubmissionReason;
    private String justificationTextEN;
    private String approvalNotes;
    private String acknowledgmentStatus;
    private String timeFrame;
    private String versionType;
    private String submitNotes;
    private String reportType;
    private String seriousness;
    private String reportVersion;
    private String caseVersion;
    private String sequenceNumber;
    private ReportTypePicklist reportTypePicklist;
    private OutputTypePicklist outputTypePicklist;
    private ReportStatusPicklist reportStatusPicklist;
    private SchedulingMethodPicklist schedulingMethodPicklist;
    private String businessUnit;
}