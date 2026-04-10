package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;

import static utils.JavaScriptFunction.waitForHTML;

public class VerifyProductCodingBrowserColorFeature extends IntakeRecordBaseFeature implements Feature {
    private final InboxComponentModel intakeModel;
    private IIntakeItemRecordPage page;
    private boolean isCPDCoded;
    private boolean isWDBCoded;
    private int productNumber;

    public VerifyProductCodingBrowserColorFeature(InboxComponentModel intakeModel, int productNumber, boolean isCPDCoded, boolean isWDBCoded) {
        this.intakeModel = intakeModel;
        this.isWDBCoded = isWDBCoded;
        this.isCPDCoded = isCPDCoded;
        this.productNumber = productNumber;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, intakeModel);
    }

    @Override
    public void execute() {
        waitForHTML();
        page.getProductComponent()
                .editRow(productNumber)
                .verifyPopupOpened()
                .verifyWDBrowserCoded(isWDBCoded)
                .verifyCPDBrowserCoded(isCPDCoded)
                .cancel();
        waitForHTML();
    }
}
