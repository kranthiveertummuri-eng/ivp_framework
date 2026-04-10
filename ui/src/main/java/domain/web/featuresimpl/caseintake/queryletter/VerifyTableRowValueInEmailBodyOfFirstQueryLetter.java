package domain.web.featuresimpl.caseintake.queryletter;

import data.dto.QueryLetterWidgetDto;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.List;
import java.util.Objects;

public class VerifyTableRowValueInEmailBodyOfFirstQueryLetter implements Feature {

    private final String productName;
    private final String tableName;
    private final String expectedRowValue;
     public VerifyTableRowValueInEmailBodyOfFirstQueryLetter(String tableName, String productName, String expected)
    {
        this.tableName=tableName;
        this.productName=productName;
        this.expectedRowValue=expected;
    }
     @Override
    public void init() {
    }

    @Override
    public void execute() {

        UnifiedPageFactory.getCaseDetailsPage()
                .clickFirstQueryLetterInSidePanel()
                .verifyTableRowValueInEmailBody(tableName, productName,expectedRowValue);

    }

}
