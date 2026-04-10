package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.components.caseintake.itemcomponents.ISubstanceInformationComponent;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;

public class VerifySubstanceInformationCountFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private IIntakeItemRecordPage page;
    private ISubstanceInformationComponent substanceInformationComponent;
    private int recordCount;


    public VerifySubstanceInformationCountFeature(InboxComponentModel model, int recordCount) {
        this.model = model;
        this.recordCount= recordCount;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        substanceInformationComponent = page.getSubstanceInformationComponent().verifySubstanceInformationRecords(recordCount);
    }
}