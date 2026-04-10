package data.models.caseSubmission.builders;

import data.enums.casesubmission.reportscheduler.*;
import data.models.caseSubmission.ReportParametersModel;

import java.time.LocalDate;

public class ReportParametersBuilder {

    private final ReportParametersModel reportParametersModel = new ReportParametersModel();

    public ReportParametersBuilder id(Integer id) {
        this.reportParametersModel.setId(id);
        return this;
    }

    public ReportParametersBuilder productName(ProductName productName) {
        reportParametersModel.setProductName(productName);
        return this;
    }

    public ReportParametersBuilder license(License license) {
        reportParametersModel.setLicense(license);
        return this;
    }

    public ReportParametersBuilder reportForm(ReportForm reportForm) {
        reportParametersModel.setReportForm(reportForm);
        return this;
    }

    public ReportParametersBuilder destination(Destination destination) {
        reportParametersModel.setDestination(destination);
        return this;
    }

    public ReportParametersBuilder reportSpelialistGroup(ReportSpelialistGroup reportSpelialistGroup) {
        reportParametersModel.setReportSpelialistGroup(reportSpelialistGroup);
        return this;
    }

    public ReportParametersBuilder reportDueIn(Integer reportDueIn) {
        reportParametersModel.setReportDueIn(reportDueIn);
        return this;
    }

    public ReportParametersBuilder reportDueOn(LocalDate date) {
        reportParametersModel.setReportDueOn(date);
        return this;
    }

    public ReportParametersModel build() {
        return reportParametersModel;
    }
}