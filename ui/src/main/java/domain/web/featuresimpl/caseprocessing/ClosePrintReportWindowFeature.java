package domain.web.featuresimpl.caseprocessing;

import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.intakeitems.IntakeRecordBaseFeature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

public class ClosePrintReportWindowFeature extends IntakeRecordBaseFeature implements Feature {

    @Override
    public void init() {
        CaseIntakePageFactory.getFormPrintPreviewTab().closePrintForm();
    }

    @Override
    public void execute() {
    }
}