package domain.web.featuresimpl.whole_test.actinium;

import data.constans.UIStrings;
import data.enums.caseintake.ProductEncodingTerms;
import data.picklists.AvailabilityOfDeviceForEvaluationPicklist;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ELEM157824_Impl implements Feature {

    List<String> availabilityOfDeviceEvaluation =
            Stream.of(AvailabilityOfDeviceForEvaluationPicklist.values()).map(value->value.getValue()).collect(Collectors.toList());


    @Override
    public void init() {

    }

    @Override
    public void execute() {

        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewProduct()
                .selectProductIndicator(UIStrings.DEVICE)

                .verifyWasTheDeviceLabeledSterileLabel()
                .verifyAvailabilityDeviceForEvaluationLabel()
                .verifyNonEvaluationJustificationLabelAndFieldIsDisabled()


                .verifyAvailabilityDeviceForEvaluationValues(availabilityOfDeviceEvaluation)


                .setProductNameAsReportedPressEnterAndVerifyEncodingMessage(ProductEncodingTerms.ALCOHOL_PAD)


                .selectAvailabilityDeviceForEvaluationPickList(availabilityOfDeviceEvaluation.get(3))
                .checkWasTheDeviceLabeledSterileCheckBox(true)
                .verifyNonEvaluationJustificationLabelAndFieldIsEnabled()

                .clickSave()
                .clickOnProductInGrid(ProductEncodingTerms.ALCOHOL_PAD)


                .verifyWasTheDeviceLabeledSterile(true)
                .verifyAvailabilityDeviceForEvaluationValue(availabilityOfDeviceEvaluation.get(3))
                .verifyWarningMessageForNonEvaluationJustification(UIStrings.AVAILABILITY_DEVICE_FOREVALUATION_JUSTIFICATION_IS_MISSING)
                .clickOnEditButtonFullView()
                .verifyMaxLengthForNonEvaluationJustification("100")
                .setNonEvaluationJustificationLabel("Test")
                .clickSave();

    }
}
