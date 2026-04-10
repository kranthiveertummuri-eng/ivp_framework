package web.caseintake.intakeitems;

import domain.web.featuresimpl.caseintake.intakeitems.FillReferenceComponentFeature;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.ReferenceComponentModel;
import org.assertj.core.internal.bytebuddy.utility.RandomString;
import web.caseintake.CIBaseWebTest;

import static domain.web.pageobjects.overlays.caseintake.itemoverlay.CaseReferenceTestOverlay.InternalExternalEnum.INTERNAL;

public class ReferenceSectionTest extends CIBaseWebTest {

    private static final String REFERENCE = RandomString.make(5);
    private static final String NOTE = RandomString.make(5);

    @TmsLinks(@TmsLink(""))
    @Description("Reference section test")
    public void referenceSectionTest() {
        InboxComponentModel intakeItemModel = IntakeItemsHelper.IntakeItem.createIntakeItem();

        add(new FillReferenceComponentFeature(intakeItemModel, getReferenceModel()))
                .trigger();
    }


    private ReferenceComponentModel getReferenceModel() {
        return ReferenceComponentModel.builder()
                .internalExternalId(INTERNAL.getValue())
                .referenceId(REFERENCE)
                .note(NOTE)
                .type("Call Center Number")
                .build();
    }
}
