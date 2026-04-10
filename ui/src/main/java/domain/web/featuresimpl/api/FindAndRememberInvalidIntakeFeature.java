package domain.web.featuresimpl.api;

import data.enums.AppUser;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.APIPageFactory;
import utils.TestContext;

public class FindAndRememberInvalidIntakeFeature implements Feature {


    private final AppUser appUser;

    public FindAndRememberInvalidIntakeFeature(AppUser appUser) {
        this.appUser = appUser;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        TestContext.setIntakeId(APIPageFactory.getIntakeQuery().getInvalidIntakeId(appUser));
        TestContext.setIntakeNumber(APIPageFactory.getIntakeQuery().getIntakeNameById(appUser, TestContext.getIntakeId()));
    }
}
