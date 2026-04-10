package domain.web.pageobjects.overlays.caseintake.recordinformation;

import data.models.caseintake.InboxComponentModel;
import data.dto.PrintDto;

import java.time.LocalDateTime;
import java.util.List;

public interface IFormPrintPreviewTab {

    IFormPrintPreviewTab verifyPrintFormPreviewDisplayed(boolean isCoded);

    IFormPrintPreviewTab verifyDownloadPDF();

    IFormPrintPreviewTab verifyPrintBtn();

    IFormPrintPreviewTab verifyPatientLabel(String labelName, String value);

    void closePrintForm();

    IFormPrintPreviewTab verifyCaseNarrativeLabel(String labelName, String value);

    IFormPrintPreviewTab verifyProductSectionLabel(String labelName, String value);

    IFormPrintPreviewTab verifyBlindedProductSectionLabel(String labelName, String value);

    IFormPrintPreviewTab verifyBulkPrintPDFSummarySection(List<InboxComponentModel> intakeList, boolean isCoded);

    IFormPrintPreviewTab verifyIntakeNumberInBulkPDFPage(String labelName, String value);

    IFormPrintPreviewTab verifyPatientLabelANdScrollToView(String labelName, String value, boolean isScrollToView);

    IFormPrintPreviewTab verifyCaseNumberInBulkPDFPage(String labelName, String value);

    IFormPrintPreviewTab verifyBulkCasePrintPDFSummarySection();

    IFormPrintPreviewTab verifyBulkPrintPDFTimestamp(LocalDateTime expectedDateTime);
    IFormPrintPreviewTab verifyPrintData(List<PrintDto> expectedData);
}
