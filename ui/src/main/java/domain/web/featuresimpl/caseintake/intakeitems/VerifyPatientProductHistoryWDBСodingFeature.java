package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.overlays.caseintake.IPatientProductHistoryOverlay;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;

public class VerifyPatientProductHistoryWDBСodingFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private IIntakeItemRecordPage page;
    private IPatientProductHistoryOverlay productHistoryOverlay;
    private boolean isWDBCoded;
    private int productNumber;

    public VerifyPatientProductHistoryWDBСodingFeature(InboxComponentModel model, boolean isWDBCoded, int productNumber) {
        this.model = model;
        this.isWDBCoded = isWDBCoded;
        this.productNumber = productNumber;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        page.getPatientProductHistoryComponent()
                .editRow(productNumber)
                .verifyPopupOpen()
                .verifyWDBrowserCoded(isWDBCoded)
                .cancel();

    }

}