package domain.web.featuresimpl.whole_test.actinium;

import data.picklists.TypeofReportableEvent;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ELEM157797_Impl implements Feature {


    List<String> typeOfReportedEventValues = Arrays.stream(TypeofReportableEvent.values()).map(e -> e.getText()).collect(Collectors.toList());

    private String productName;


    public ELEM157797_Impl(String productName) {
        this.productName = productName;
    }


    @Override
    public void init() {
    }

    @Override
    public void execute() {


        UnifiedPageFactory.getCaseDetailsPage()
                .clickOnProductInGrid(productName)
                .verifyTypeofReportableEventLabel()
                .clickOnEditButtonFullView()
                .verifyTypeofReportableEventLabel()
                .verifyTypeofReportableEventValues(typeOfReportedEventValues)
                .selectTypeofReportableEvent(typeOfReportedEventValues.get(0))
                .clickSave();

        UnifiedPageFactory.getProductFullView()
                .verifyTypeofReportableEventLabel()
                .verifyTypeofReportableEventValue(typeOfReportedEventValues.get(0))
                .clickOnEditButtonFullView()
                .verifyTypeofReportableEventLabel()
                .selectTypeofReportableEvent(typeOfReportedEventValues.get(1))
                .clickSave();

        UnifiedPageFactory.getProductFullView()
                .verifyTypeofReportableEventLabel()
                .verifyTypeofReportableEventValue(typeOfReportedEventValues.get(0) + ";" + typeOfReportedEventValues.get(1));

    }
}
