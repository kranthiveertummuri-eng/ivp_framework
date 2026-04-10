package data.models.caseSubmission.builders.facadebuilders;

import data.enums.casesubmission.reportscheduler.*;
import data.models.caseSubmission.builders.ReportModelBuilder;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class ReportModelFacadeBuilder {

    private final VersionModelFacadeBuilder versionModelBuilder;

    private final ReportModelBuilder reportModelBuilder = new ReportModelBuilder();

    ReportModelFacadeBuilder(VersionModelFacadeBuilder versionModelBuilder) {
        this.versionModelBuilder = versionModelBuilder;
    }

    public ReportModelFacadeBuilder submission(Integer submission) {
        reportModelBuilder.submission(submission);
        return this;
    }

    public ReportModelFacadeBuilder id(Integer id){
        reportModelBuilder.id(id);
        return this;
    }

    public ReportModelFacadeBuilder primaryReporterCountry(Country country){
        reportModelBuilder.primaryReporterCountry(country);
        return this;
    }

    public ReportModelFacadeBuilder product(String productName){
        reportModelBuilder.product(productName);
        return this;
    }

    public ReportModelFacadeBuilder followUp(CaseInitialFU followUp){
        reportModelBuilder.followUp(followUp);
        return this;
    }

    public ReportModelFacadeBuilder license(String license){
        reportModelBuilder.license(license);
        return this;
    }

    public ReportModelFacadeBuilder reportForm(String reportForm){
        reportModelBuilder.reportForm(reportForm);
        return this;
    }

    public ReportModelFacadeBuilder timeline(String timeline){
        reportModelBuilder.timeline(timeline);
        return this;
    }

    public ReportModelFacadeBuilder profileName(ProfileName profileName){
        reportModelBuilder.profileName(profileName);
        return this;
    }

    public ReportModelFacadeBuilder dueDate(LocalDateTime date){
        reportModelBuilder.dueDate(date);
        return this;
    }

    public ReportModelFacadeBuilder reportSequence(ReportSequence reportSequence){
        reportModelBuilder.reportSequence(reportSequence);
        return this;
    }

    public ReportModelFacadeBuilder approvalRequired(boolean state){
        reportModelBuilder.approvalRequired(state);
        return this;
    }

    public ReportModelFacadeBuilder protectConfidentiality(boolean state){
        reportModelBuilder.protectConfidentiality(state);
        return this;
    }


    public ReportModelFacadeBuilder reportSpelialistGroup(ReportSpelialistGroup reportSpelialistGroup){
        reportModelBuilder.reportSpelialistGroup(reportSpelialistGroup);
        return this;
    }

    public ReportModelFacadeBuilder status(String status){
        reportModelBuilder.status(status);
        return this;
    }

    public ReportModelFacadeBuilder reportId(String reportId){
        reportModelBuilder.reportId(reportId);
        return this;
    }

    public ReportModelFacadeBuilder ackId(String ackId){
        reportModelBuilder.ackId(ackId);
        return this;
    }

    public ReportModelFacadeBuilder submitted(LocalDate date){
        reportModelBuilder.submitted(date);
        return this;
    }

    public ReportModelFacadeBuilder type(Type type){
        reportModelBuilder.type(type);
        return this;
    }

    public ReportModelFacadeBuilder reportName(String name){
        reportModelBuilder.reportName(name);
        return this;
    }

    public VersionModelFacadeBuilder buildReport() {
        reportModelBuilder.displayName(versionModelBuilder.caseBuilder.caseModel.getCaseNumber(),
                versionModelBuilder.versionModel.getVersion());
        versionModelBuilder.setReports(reportModelBuilder.build());
        return versionModelBuilder;
    }
}