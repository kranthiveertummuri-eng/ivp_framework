package domain.web.featuresimpl.intakesearch;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.ArrayList;


public class ClickOnSearchButtonAndVerifyIntakesFoundInIntakeSearchPage implements Feature {

    private final ArrayList<String> listOfIntakes;

    public  ClickOnSearchButtonAndVerifyIntakesFoundInIntakeSearchPage(ArrayList<String> listOfIntakes) {
        this.listOfIntakes = listOfIntakes;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getIntakeSearchPage().clickOnSearchButton();
        listOfIntakes.forEach((intake) -> UnifiedPageFactory.getIntakeSearchPage().verifyRecordFound(intake));
    }
}
