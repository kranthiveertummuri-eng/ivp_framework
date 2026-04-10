package domain.web.pageobjects.pages.submissions.report;

import domain.web.pageobjects.components.caseSubmission.IDropDownMenu;

import java.util.Map;

public interface IReportPage {

    IReportPage expandCollapseReportDetails();

    IReportPage verifyReportStatusWithWaits(String status);

    IReportPage clickGenerateInSettingGearButton();

    IReportPage verifyUploadButtonDisabled();

    IDropDownMenu<IReportPage> clickOnActionButton(Map<String, String> row);
}
