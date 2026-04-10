package domain.web.pageobjects.overlays.caseintake.recordinformation;

import box.Ichicsrack;

import java.util.Map;

public interface IAckPrintPreviewTab {

    IAckPrintPreviewTab verifyPrintFormPreviewDisplayed(boolean isCoded);

    IAckPrintPreviewTab verifyACKDecodedViewerReportForR2Feature();

    IAckPrintPreviewTab clickOKBtn();

    IAckPrintPreviewTab verifyACKDecodedViewerReportForR3Feature();

    IAckPrintPreviewTab verifyACKDecodedDataForR3(Map<String, String> expectedDate);

    IAckPrintPreviewTab verifyACKDecodedDataForR2(Map<String, String> expectedDate);

}