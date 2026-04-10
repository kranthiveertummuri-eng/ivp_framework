package web.caseintake.intakeitems.ELEM_153402;

import data.constans.UIStrings;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyIntakeListViewColumnsFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import java.util.List;

import static data.enums.caseintake.ItemsCategory.GENERAL;
import static data.enums.caseintake.ItemsCategory.INVALID;


public class VerifyIntakeColumnsInWorkListsTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-156678"), @TmsLink("ELEM-156645")})
    @Description("[U] CI Only | intake worklist | Verify the unnecessary columns or buttons removed from the Inbox into General worklist and invalid worklist")
    @Test(groups = {"ELEM-156678", "ELEM-156645", "SanityV8", "Formal"})
    public void verifyIntakeColumnsInWorkListsTest() {
        add(new VerifyIntakeListViewColumnsFeature(INVALID, getColumnList1()))
                .add(new VerifyIntakeListViewColumnsFeature(GENERAL, getColumnList2()))
                .trigger();
    }
    private List<String> getColumnList1() {
        return List.of(UIStrings.INTAKE_ITEM_NO,
                UIStrings.ASSIGNEE,
                UIStrings.INVALID_DATE,
                UIStrings.INVALID_BY,
                UIStrings.SOURCE_OF_CASE,
                UIStrings.CASE_CATEGORY,
                UIStrings.LOCAL_RECEIPT_DATE,
                UIStrings.REPORTER_COUNTRY,
                UIStrings.MANUFACTURER_RECEIPT_DATE,
                UIStrings.JUSTIFICATION,
                UIStrings.RECORD_BU
        );
    }
    private List<String> getColumnList2() {
        return List.of(UIStrings.INTAKE_ITEM_NO,
                UIStrings.ASSIGNEE,
                UIStrings.SOURCE_OF_CASE,
                UIStrings.STATUS,
                UIStrings.E2B_FORM_TYPE,
                UIStrings.CASE_CATEGORY,
                UIStrings.LOCAL_RECEIPT_DATE,
                UIStrings.REPORTER_COUNTRY,
                UIStrings.MANUFACTURER_RECEIPT_DATE,
                UIStrings.JUSTIFICATION,
                UIStrings.RECORD_BU
        );
    }
}