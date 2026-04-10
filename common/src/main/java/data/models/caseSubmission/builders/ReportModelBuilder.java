package data.models.caseSubmission.builders;

import data.enums.casesubmission.reportscheduler.*;
import data.models.caseSubmission.CaseModel;
import data.models.caseSubmission.ReportModel;
import data.picklists.OutputTypePicklist;
import data.picklists.ReportStatusPicklist;
import data.picklists.ReportTypePicklist;
import data.picklists.SchedulingMethodPicklist;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class ReportModelBuilder {

    private final ReportModel reportModel = new ReportModel();

    public ReportModelBuilder id(Integer id){
        reportModel.setId(id);
        return this;
    }

    public ReportModelBuilder submission(Integer submission) {
        reportModel.setSubmission(submission);
        return this;
    }

    public ReportModelBuilder displayName(String caseId, String version) {
        reportModel.setDisplayName("Report" + caseId
                + "_" + "Vnull"
                + "_" + reportModel.getSubmission());
        return this;
    }

    public ReportModelBuilder reportSpelialistGroup(ReportSpelialistGroup reportSpelialistGroup){
        reportModel.setReportSpelialistGroup(reportSpelialistGroup);
        return this;
    }

    public ReportModelBuilder primaryReporterCountry(Country country){
        reportModel.setPrimaryReporterCountry(country);
        return this;
    }

    public ReportModelBuilder reportDueIn(Integer days){
        reportModel.setReportDueIn(days);
        return this;
    }

    public ReportModelBuilder product(String productName){
        reportModel.setProduct(productName);
        return this;
    }

    public ReportModelBuilder outputType(String outputType){
        reportModel.setOutputType(outputType);
        return this;
    }

    public ReportModelBuilder reportCategory(String reportCategory){
        reportModel.setReportCategory(reportCategory);
        return this;
    }

    public ReportModelBuilder reportSeriousness(String seriousness){
        reportModel.setSeriousness(seriousness);
        return this;
    }

    public ReportModelBuilder followUp(CaseInitialFU followUp){
        reportModel.setFollowUp(followUp);
        return this;
    }

    public ReportModelBuilder license(String license){
        reportModel.setLicense(license);
        return this;
    }

    public ReportModelBuilder licenseNumber(String licenseNumber){
        reportModel.setLicenseNumber(licenseNumber);
        return this;
    }

    public ReportModelBuilder licenseType(String licenseType){
        reportModel.setLicenseType(licenseType);
        return this;
    }

    public ReportModelBuilder productType(String type){
        reportModel.setProductType(type);
        return this;
    }

    public ReportModelBuilder justification(String type){
        reportModel.setJustification(type);
        return this;
    }

    public ReportModelBuilder day0(LocalDate day0){
        reportModel.setDay0(day0);
        return this;
    }

    public ReportModelBuilder reportForm(String reportForm){
        reportModel.setReportForm(reportForm);
        return this;
    }

    public ReportModelBuilder reportVersion(String reportVersion){
        reportModel.setReportVersion(reportVersion);
        return this;
    }

    public ReportModelBuilder caseVersion(String caseVersion){
        reportModel.setCaseVersion(caseVersion);
        return this;
    }

    public ReportModelBuilder destination(String destination){
        reportModel.setDestination(destination);
        return this;
    }

    public ReportModelBuilder caseId(String caseId){
        reportModel.setCaseId(caseId);
        return this;
    }

    public ReportModelBuilder timeline(String timeline){
        reportModel.setTimeline(timeline);
        return this;
    }
    public ReportModelBuilder predefinedTimeline(Boolean predefinedTimeline){
        reportModel.setPredefinedTimeline(predefinedTimeline);
        return this;
    }

    public ReportModelBuilder profileName(ProfileName profileName){
        reportModel.setProfileName(profileName);
        return this;
    }

    public ReportModelBuilder approvalRequired(boolean state){
        reportModel.setApprovalRequirement(state);
        return this;
    }

    public ReportModelBuilder approvalRequiredText(String state){
        reportModel.setApprovalRequirementText(state);
        return this;
    }

    public ReportModelBuilder protectConfidentiality(boolean state){
        reportModel.setProtectConfidentiality(state);
        return this;
    }

    public ReportModelBuilder protectStudyInformation(Boolean state){
        reportModel.setProtectStudyInformation(state);
        return this;
    }

    public ReportModelBuilder dueDate(LocalDateTime date){
        reportModel.setDueDate(date);
        return this;
    }

    public ReportModelBuilder reportSequence(ReportSequence reportSequence){
        reportModel.setReportCategory(reportSequence.getReportSequence());
        return this;
    }

    public ReportModelBuilder status(String status){
        reportModel.setStatus(status);
        return this;
    }

    public ReportModelBuilder reportId(String reportId){
        reportModel.setReportId(reportId);
        return this;
    }

    public ReportModelBuilder ackId(String ackId){
        reportModel.setAckId(ackId);
        return this;
    }
    public ReportModelBuilder ackStatus(String ackStatus){
        reportModel.setAckStatus(ackStatus);
        return this;
    }

    public ReportModelBuilder submitted(LocalDate date){
        reportModel.setSubmitted(date);
        return this;
    }

    public ReportModelBuilder type(Type type){
        reportModel.setType(type);
        return this;
    }

    public ReportModelBuilder reportName(String name){
        reportModel.setReportName(name);
        return this;
    }

    public ReportModelBuilder centralReceiptDate(LocalDateTime centralReceiptDate){
        reportModel.setCentralReceiptDate(centralReceiptDate);
        return this;
    }

   public ReportModelBuilder scheduledDate(LocalDateTime scheduledDate){
        reportModel.setScheduledDate(scheduledDate);
        return this;
    }

   public ReportModelBuilder acknowledgmentDate(LocalDateTime acknowledgmentDate){
        reportModel.setReportDateAcknowledged(acknowledgmentDate);
        return this;
    }

   public ReportModelBuilder reportDateSubmitted(LocalDateTime reportDateSubmitted){
        reportModel.setReportDateSubmitted(reportDateSubmitted);
        return this;
    }

   public ReportModelBuilder reportDateApproved(LocalDateTime reportDateApproved){
        reportModel.setReportDateApproved(reportDateApproved);
        return this;
    }

   public ReportModelBuilder reportDateTransmitted(LocalDateTime reportDateTransmitted){
        reportModel.setReportDateTransmitted(reportDateTransmitted);
        return this;
    }

    public ReportModelBuilder reportGeneratedDate(LocalDateTime reportGeneratedDate) {
        reportModel.setReportGeneratedDate(reportGeneratedDate);
        return this;
    }

    public ReportModelBuilder mdnReceivedDate(LocalDateTime mdnReceivedDate){
        reportModel.setMdnReceivedDate(mdnReceivedDate);
        return this;
    }

    public ReportModelBuilder submissionInitiatedDate(LocalDateTime submissionInitiatedDate){
        reportModel.setReportDateSubmissionInitiated(submissionInitiatedDate);
        return this;
    }

    public ReportModelBuilder transmittedGatewayDate(LocalDateTime transmittedGatewayDate){
        reportModel.setReportDateTransmittedGateway(transmittedGatewayDate);
        return this;
    }

    public ReportModelBuilder documentDateAdded(LocalDateTime documentDateAdded){
        reportModel.setReportDateDocumentAdded(documentDateAdded);
        return this;
    }

   public ReportModelBuilder documentName(String documentName){
        reportModel.setDocumentName(documentName);
        return this;
    }

   public ReportModelBuilder nonSubmissionReason(String nonSubmissionReason){
        reportModel.setNonSubmissionReason(nonSubmissionReason);
        return this;
    }

   public ReportModelBuilder justificationTextEN(String justificationTextEN){
        reportModel.setJustificationTextEN(justificationTextEN);
        return this;
    }

   public ReportModelBuilder approvalJustification(String approvalJustification){
        reportModel.setApprovalNotes(approvalJustification);
        return this;
    }

   public ReportModelBuilder acknowledgmentStatus(String acknowledgmentStatus){
        reportModel.setAcknowledgmentStatus(acknowledgmentStatus);
        return this;
    }

   public ReportModelBuilder timeFrame(String timeFrame){
        reportModel.setTimeFrame(timeFrame);
        return this;
    }

   public ReportModelBuilder versionType(String versionType){
        reportModel.setVersionType(versionType);
        return this;
    }

   public ReportModelBuilder submitNotes(String submitNotes){
        reportModel.setSubmitNotes(submitNotes);
        return this;
    }

   public ReportModelBuilder reportType(String reportType){
        reportModel.setReportType(reportType);
        return this;
    }

    public ReportModelBuilder reportTypePicklist(ReportTypePicklist reportTypePicklist){
        reportModel.setReportTypePicklist(reportTypePicklist);
        return this;
    }

    public ReportModelBuilder outputTypePicklist(OutputTypePicklist outputTypePicklist){
        reportModel.setOutputTypePicklist(outputTypePicklist);
        return this;
    }

    public ReportModelBuilder reportStatusPicklist(ReportStatusPicklist statusPicklist){
        reportModel.setReportStatusPicklist(statusPicklist);
        return this;
    }

    public ReportModelBuilder schedulingMethodPicklist(SchedulingMethodPicklist schedulingMethodPicklist){
        reportModel.setSchedulingMethodPicklist(schedulingMethodPicklist);
        return this;
    }

    public ReportModelBuilder businessUnit(String businessUnit){
        reportModel.setBusinessUnit(businessUnit);
        return this;
    }

    public ReportModel build() {
        return reportModel;
    }
}