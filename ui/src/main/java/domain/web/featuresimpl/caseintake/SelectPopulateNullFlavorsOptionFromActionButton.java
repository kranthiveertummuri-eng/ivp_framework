package domain.web.featuresimpl.caseintake;

import data.enums.AppUser;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.IntakeItem.IIntakeItemScreen;
import utils.TestContext;
import utils.wsc.api_query.CaseQuery;

public class SelectPopulateNullFlavorsOptionFromActionButton implements Feature {

    public void init() {

    }

    @Override
    public void execute() {

        CaseIntakePageFactory.getIntakeScreenPage().clickPopulateNullFlavor();

    }
}
