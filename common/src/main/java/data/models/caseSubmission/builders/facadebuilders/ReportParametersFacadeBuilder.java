package data.models.caseSubmission.builders.facadebuilders;

import data.enums.casesubmission.reportscheduler.*;
import data.models.caseSubmission.builders.ReportParametersBuilder;

import java.time.LocalDate;

public class ReportParametersFacadeBuilder {

    private final VersionModelFacadeBuilder versionModelBuilder;

    private final ReportParametersBuilder reportParametersBuilder = new ReportParametersBuilder();

    ReportParametersFacadeBuilder(VersionModelFacadeBuilder versionModelBuilder) {
        this.versionModelBuilder = versionModelBuilder;
    }

    public ReportParametersFacadeBuilder id(Integer id) {
        reportParametersBuilder.id(id);
        return this;
    }

    public ReportParametersFacadeBuilder productName(ProductName productName) {
        reportParametersBuilder.productName(productName);
        return this;
    }

    public ReportParametersFacadeBuilder license(License license) {
        reportParametersBuilder.license(license);
        return this;
    }

    public ReportParametersFacadeBuilder reportForm(ReportForm reportForm) {
        reportParametersBuilder.reportForm(reportForm);
        return this;
    }

    public ReportParametersFacadeBuilder destination(Destination destination) {
        reportParametersBuilder.destination(destination);
        return this;
    }

    public ReportParametersFacadeBuilder reportSpelialistGroup(ReportSpelialistGroup reportSpelialistGroup) {
        reportParametersBuilder.reportSpelialistGroup(reportSpelialistGroup);
        return this;
    }

    public ReportParametersFacadeBuilder reportDueIn(Integer reportDueIn) {
        reportParametersBuilder.reportDueIn(reportDueIn);
        return this;
    }

    public ReportParametersFacadeBuilder reportDueOn(LocalDate date) {
        reportParametersBuilder.reportDueOn(date);
        return this;
    }

    public VersionModelFacadeBuilder buildReportParameter() {
        return versionModelBuilder;
    }
}