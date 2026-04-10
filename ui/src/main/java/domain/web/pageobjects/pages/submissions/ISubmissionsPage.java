package domain.web.pageobjects.pages.submissions;

import data.dto.SubmissionsSearchParametersDto;
import domain.web.pageobjects.components.caseSubmission.INewPicklist;
import domain.web.pageobjects.overlays.submissions.ISubmissionsSchedulerOverlay;
import domain.web.pageobjects.overlays.submissions.reportscheduler.IReportOverlay;

import java.util.List;
import java.util.Map;

public interface ISubmissionsPage {
    ISubmissionsPage fillSearchFields(SubmissionsSearchParametersDto submissionsSearchParametersDto);

    ISubmissionsPage expandSearchParameters();

    ISubmissionsPage clickSearchButton();
    ISubmissionsPage clickClearButton();

    ISubmissionsSchedulerOverlay clickNewButton(String caseNumber);
    IReportOverlay addNewReport(String caseNumber);

    ISubmissionsPage verifyReportWasSuccessfullyCreatedMessage();

    ISubmissionsPage selectICSRSignificantReportFilter(Map<String, String> valuesToSelect);

    INewPicklist openIcsrSigninficantPicklist();

    ISubmissionsPage selectDestinationFilter(Map<String, String> valuesToSelect);

    INewPicklist openDestinationPicklist();

    ISubmissionsPage switchOnShowAllToggle();
}
