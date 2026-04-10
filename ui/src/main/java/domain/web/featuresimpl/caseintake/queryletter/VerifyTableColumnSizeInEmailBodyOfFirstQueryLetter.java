package domain.web.featuresimpl.caseintake.queryletter;

import data.constans.UIStrings;
import data.dto.QueryLetterWidgetDto;
import data.models.caseintake.QueryLetterComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.APIPageFactory;
import utils.TestContext;

import static data.SystemProperties.EMAILINTAKE_FROMEMAILADDRESS;

public class VerifyTableColumnSizeInEmailBodyOfFirstQueryLetter implements Feature {
    private final int count;

    public VerifyTableColumnSizeInEmailBodyOfFirstQueryLetter(int count) {
        this.count = count;
        }
    @Override
    public void init() {
    }

    @Override
    public void execute() {

        UnifiedPageFactory.getCaseDetailsPage()
                .clickFirstQueryLetterInSidePanel()
                .verifyTableColumnSizeInEmailBody(UIStrings.PATIENT,count);


    }

}
