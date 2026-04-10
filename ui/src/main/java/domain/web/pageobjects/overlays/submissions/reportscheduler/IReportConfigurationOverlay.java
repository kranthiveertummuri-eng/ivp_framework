package domain.web.pageobjects.overlays.submissions.reportscheduler;

import com.codeborne.selenide.Condition;
import domain.web.pageobjects.components.caseSubmission.IDatePicker;
import domain.web.pageobjects.pages.submissions.repostscheduler.IReportSchedulerCaseList;

import java.time.LocalDate;
import java.util.Map;


public interface IReportConfigurationOverlay {

    IReportConfigurationOverlay selectValue(Integer rowNumber, String columnName, String value);

    IReportConfigurationOverlay selectDate(Integer rowNumber, String columnName, LocalDate value);

    IReportConfigurationOverlay deleteParameter(Integer rowNumber);

    IDatePicker<ReportConfigurationOverlay> datePicker();

    IReportConfigurationOverlay add();

    IReportSchedulerCaseList cancel();

    IReportSchedulerCaseList save();

    IReportConfigurationOverlay verifyTableValues(Map<String, String> value);

    IReportConfigurationOverlay setCheckbox(Integer rowNumber, String columnName, boolean state);

    IReportConfigurationOverlay verifyCheckbox(Integer rowNumber, String columnName, boolean state);

    IReportConfigurationOverlay verifyCaseId(String caseID);

    IReportConfigurationOverlay verifyDeleteButtonStatus(Integer rowNumber, Condition condition);

    IReportConfigurationOverlay verifyVersion(String version);

    IReportConfigurationOverlay verifyDuplicateRecordAlert();

    IReportConfigurationOverlay verifyAlertToFillRequiredFieldsRecords();
}