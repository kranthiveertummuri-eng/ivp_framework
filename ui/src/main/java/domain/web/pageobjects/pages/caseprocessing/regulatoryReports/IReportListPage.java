package domain.web.pageobjects.pages.caseprocessing.regulatoryReports;

import com.codeborne.selenide.ElementsCollection;
import domain.web.pageobjects.components.caseSubmission.ICaseGrid;
import domain.web.pageobjects.components.caseSubmission.INewPicklist;
import domain.web.pageobjects.components.caseSubmission.ISearch;
import domain.web.pageobjects.overlays.submissions.reportscheduler.IGenerationErrorOverlay;
import domain.web.pageobjects.overlays.submissions.reportscheduler.IReportOverlay;
import domain.web.pageobjects.overlays.submissions.reportsubmission.INoSubmissionOverlay;

import java.util.Map;


public interface IReportListPage<T> {

    IReportListPage expandReportList();

    ElementsCollection getERows();

    ICaseGrid caseGrid();

    IReportListPage verifyScheduleStatusChanged(String status);

    IGenerationErrorOverlay clickOnIScheduleStatus();

    IReportListPage verifyReportsNotExists();

    IReportOverlay addNewReport();

    IReportListPage clickNoSubmitButton();

    IReportListPage draftButton();

    IReportListPage clickOniScheduleButton();

    IRegulatoryReportPage verifyAddNewButtonDisabled();

    IRegulatoryReportPage verifyHelpIconExists();

    INoSubmissionOverlay noSubmitButton();

    ICaseGrid verifyDraftButtonDisabled();

    void closeRegulatoryReportsTab();

    INoSubmissionOverlay getNoSubmissionOverlay();

    IRegulatoryReportPage verifyAlertMessage(String message);

    INewPicklist openReportTypeSearchBox();
    IReportListPage selectReportTypeFilter(Map<String, Boolean> items);

    IReportListPage selectReportingDestinationFilter(String valueToSelect);

    IReportListPage clickSearch();
}

