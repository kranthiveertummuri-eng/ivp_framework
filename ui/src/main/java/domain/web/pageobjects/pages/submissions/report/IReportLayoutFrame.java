package domain.web.pageobjects.pages.submissions.report;

public interface IReportLayoutFrame {

    IReportLayoutFrame dragAndDropReportField();

    IReportLayoutFrame dragAndDropAcknowledgementField();

    IReportLayoutFrame verifyIsReportElementElementDrag();

    IReportLayoutFrame verifyIsAcknowledgementElementDrag();

    IReportLayoutPage save();
}
