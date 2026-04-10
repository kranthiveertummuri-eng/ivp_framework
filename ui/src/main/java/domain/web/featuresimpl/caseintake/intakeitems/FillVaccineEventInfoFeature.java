package domain.web.featuresimpl.caseintake.intakeitems;

import com.codeborne.selenide.Selenide;
import data.models.caseintake.ProductComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.Objects;

public class FillVaccineEventInfoFeature extends IntakeRecordBaseFeature implements Feature {
    ProductComponentModel vaccineModel;
    public FillVaccineEventInfoFeature(ProductComponentModel vaccineModel) {

        this.vaccineModel = vaccineModel;
    }

    @Override
    public void init() {

    }

    @Override
    public void execute() {
        UnifiedPageFactory.getProductFullView().clickOnVaccineEventInformationNewButton();
        UnifiedPageFactory.getVaccineEventInformationOverlay().verifyPopupOpen();
        fillProduct();
        Selenide.sleep(5000);
        UnifiedPageFactory.getVaccineEventInformationOverlay().save();
    }

    private void fillProduct() {
        if (Objects.nonNull(vaccineModel.getEventMedraPT()))
            UnifiedPageFactory.getVaccineEventInformationOverlay()
                    .fillEventMedraPT(vaccineModel.getEventMedraPT());
        if (Objects.nonNull(vaccineModel.getRecovered()))
            UnifiedPageFactory.getVaccineEventInformationOverlay()
                    .selectRecovered(vaccineModel.getRecovered());
        if (vaccineModel.isVisitToEmergencyRoom())
            UnifiedPageFactory.getVaccineEventInformationOverlay()
                    .checkVisitToEmergencyRoom();
        if (vaccineModel.isVisitToDoctorOffice())
            UnifiedPageFactory.getVaccineEventInformationOverlay()
                    .checkVisitToDoctorOffice();
        if (Objects.nonNull(vaccineModel.getHospitalizationDuration()))
            UnifiedPageFactory.getVaccineEventInformationOverlay()
                    .selectHospitalizationDuration(vaccineModel.getHospitalizationDuration());
    }
}