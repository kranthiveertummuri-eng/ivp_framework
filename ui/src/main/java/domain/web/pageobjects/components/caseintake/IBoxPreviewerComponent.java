package domain.web.pageobjects.components.caseintake;


import org.apache.commons.lang3.tuple.Triple;
import repository.e2b.TableRowData;

import java.io.File;
import java.util.List;
import java.util.Map;

public interface IBoxPreviewerComponent {
    IBoxPreviewerComponent verifyOpenInNewWindowButtonEnabled(boolean isEnabled);

    IBoxPreviewerComponent verifyBoxPreviewerComponentDisplayed(boolean isDisplayed);

    IBoxPreviewerComponent clickGenerateBtn();

    IBoxPreviewerComponent verifyGeneratingMessage();

    IBoxPreviewerComponent verifyNotificationMessage(String message);

    IBoxPreviewerComponent closeNotificationPopUp();
    IBoxPreviewerComponent verifyBoxDisplayText(String text);

    IBoxPreviewerComponent verifyE2BData(Map<String, String> expectedElementData);

    IBoxPreviewerComponent verifyE2BDataAll(List<Triple<String, String, String>> expectedElementData);

    IBoxPreviewerComponent verifyE2BAllData(List<String> expectedElementData);

    IBoxPreviewerComponent verifyE2BData(List<TableRowData> expectedRowData);

    File downloadPDF();
    String getBoxPreviewerHeaderMessage();
    IBoxPreviewerComponent verifyDVRReportData(Map<String, String> expectedElementData,boolean isDataPresent, boolean isCloseReport);
    IBoxPreviewerComponent verifyDVRReportDataWithSeverity(Map<String, String> expectedElementData,boolean isDataPresent, boolean isCloseReport, String Severity);

    IBoxPreviewerComponent verifyClickOnNewWindowBtn(boolean isDisplayed);
}
