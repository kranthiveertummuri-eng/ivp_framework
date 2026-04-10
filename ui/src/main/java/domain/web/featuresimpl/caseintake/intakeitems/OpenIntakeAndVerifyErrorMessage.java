package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import data.models.caseintake.IntakeComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.AbstractPage;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import lombok.extern.java.Log;

@Log
public class OpenIntakeAndVerifyErrorMessage extends IntakeRecordBaseFeature implements Feature {

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getIntakeItemPage()
                .openSearchedIntakeItem();
        verifyToasterMessage("You cannot open this record as this record's Business Unit is not the same that " +
                "you have logged in to. To view this record, Switch to the corresponding Business Unit.");
    }

}