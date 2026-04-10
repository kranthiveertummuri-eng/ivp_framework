package domain.web.featuresimpl.caseintake.intakeitems;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.overlays.caseintake.recordinformation.IEventProductAssessmentFullView;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.ProductComponentModel;

import java.util.Objects;

public class VerifyProductAllFieldsOnEventProductAssessmentPageFeature extends IntakeRecordBaseFeature implements Feature {
    private final ProductComponentModel productModel;
    private final String eventName;
    private IIntakeItemRecordPage page = CaseIntakePageFactory.getWrappedIntakeItemRecord();

    public VerifyProductAllFieldsOnEventProductAssessmentPageFeature(String eventName, ProductComponentModel productModel) {
        this.eventName = eventName;
        this.productModel = productModel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        IEventProductAssessmentFullView iEventProductAssessmentFullView = CaseIntakePageFactory.getIntakeItemPage()
                .clickOnEventProductAssessmentInGrid(eventName);

        if (Objects.nonNull(productModel.getFormulation())) {
            iEventProductAssessmentFullView.verifyProductInformationFormulation(productModel.getFormulation());
        }

        if (Objects.nonNull(productModel.getConcentration())) {
            iEventProductAssessmentFullView.verifyProductInformationConcentration(productModel.getConcentration());
        }
        if (Objects.nonNull(productModel.getConcentrationUnit())) {
            iEventProductAssessmentFullView.verifyProductInformationConcentrationUnit(productModel.getConcentrationUnit());
        }
        if (Objects.nonNull(productModel.getLicenseNumber())) {
            iEventProductAssessmentFullView.verifyProductInformationLicenseNumber(productModel.getLicenseNumber());
        }
        if (Objects.nonNull(productModel.getLicenseNumberType())) {
            iEventProductAssessmentFullView.verifyProductInformationLicenseCodeType(productModel.getLicenseNumberType());
        }
        if (Objects.nonNull(productModel.getLicenseCountry())) {
            iEventProductAssessmentFullView.verifyProductInformationLicenseCountry(productModel.getLicenseCountry());
        }
        iEventProductAssessmentFullView.closeRecordTab();
    }

}
