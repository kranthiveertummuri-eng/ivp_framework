package domain.web.featuresimpl.caseintake.intakeitems;

import data.constans.UIMessages;
import data.constans.UIStrings;
import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import data.models.caseintake.InboxComponentModel;
import utils.LocalizationUtils;

import java.util.Objects;

import static data.enums.caseintake.ItemStatus.IN_PROGRESS;

public class ReleaseHoldIntakeFeature extends IntakeRecordBaseFeature implements Feature {

    private InboxComponentModel model;
    private String intakeNumber;

    public ReleaseHoldIntakeFeature(InboxComponentModel model) {
        this.intakeNumber = model.getIntakeItem();
        this.model = model;
    }

    public ReleaseHoldIntakeFeature(String intakeNumber) {
        this.intakeNumber = intakeNumber;
    }

    @Override
    public void init() {
        if (Objects.nonNull(model)) {
            openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
        }
    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getWrappedIntakeItemRecord()
                .recordPageHeader()
                .releaseHold()
                .verifyReleaseToasterMessage(UIMessages.successfullyReleasedFromHold(intakeNumber));

        CaseIntakePageFactory.getWrappedIntakeItemRecord()
                .recordPageHeader()
                .verifyIntakeStatus(IN_PROGRESS)
                .verifyOnHoldBtnDisplayed(true);
    }
}