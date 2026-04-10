package domain.web.featuresimpl.chromium;

import data.dto.ReportFieldsDto;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

public class VerifyFieldValuesForCaseAndIntakeOnDifferenceOrSummaryReportFeature implements Feature {

    private final ReportFieldsDto reportFieldsDto;

    public VerifyFieldValuesForCaseAndIntakeOnDifferenceOrSummaryReportFeature(ReportFieldsDto reportFieldsDto) {
        this.reportFieldsDto = reportFieldsDto;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getCaseProcessingComponents()
                .verifyThatFieldUnderSubSectionOfDifferenceReportHasTextEqualTo(reportFieldsDto.getSection(), reportFieldsDto.getSubsection(), reportFieldsDto.getFieldLabel(), 1, reportFieldsDto.getCaseValue())
                .verifyThatFieldUnderSubSectionOfDifferenceReportHasTextEqualTo(reportFieldsDto.getSection(), reportFieldsDto.getSubsection(), reportFieldsDto.getFieldLabel(), 2, reportFieldsDto.getIntakeValue());
    }
}