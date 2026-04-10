package domain.web.featuresimpl.api;

import com.codeborne.selenide.Selenide;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.APIPageFactory;
import utils.TestContext;


public class CreateParentRecordWithEmptyDetailsToIntakeWithAPI_Impl implements Feature {


    @Override
    public void init() {
    }

    @Override
    public void execute() {

        APIPageFactory.getAPIInsert().createParentForIntake(TestContext.getIntakeId(), "");
        Selenide.refresh();
    }
}
