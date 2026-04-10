package domain.web.featuresimpl.whole_test.beryllium.query_letter;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.APIPageFactory;
import utils.TestContext;

import static data.SystemProperties.EMAILINTAKE_FROMEMAILADDRESS;

public class ELEM146787_146153_Impl implements Feature {

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getWrappedGlobalHeader()
                .openMultifunctionalMenuAndClickSendQueryLetter()
                .setTo(EMAILINTAKE_FROMEMAILADDRESS)
                .selectFrom(APIPageFactory.getUserQuery().getUserEmail(TestContext.getAppUser()))
                .clickSend()
                .verifyQueryLetterWasSentSuccessfullyPopUpIsDisplayed();
    }

}
