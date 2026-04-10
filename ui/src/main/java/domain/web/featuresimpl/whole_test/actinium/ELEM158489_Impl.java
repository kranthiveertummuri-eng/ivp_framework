package domain.web.featuresimpl.whole_test.actinium;

import data.enums.caseintake.VaccinePhysicianDetailsTooltips;
import data.picklists.MilitaryFlag;
import data.picklists.VaccineFacilityTypeSnowflake;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ELEM158489_Impl implements Feature {

    private List<String> Vaccination_Facility_Type = Stream.of(VaccineFacilityTypeSnowflake.values()).map(tp -> tp.getValue()).sorted().collect(Collectors.toList());
    private List<String> Military_Flag = Stream.of(MilitaryFlag.values()).map(tp -> tp.getValue()).collect(Collectors.toList());



    public ELEM158489_Impl() {

    }

    String product;

    public ELEM158489_Impl(String product) {
        this.product = product;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewReporter()
                .enterTitleSalutation("Mr")
                .enterFirstName("Reporter")
                .enterLastName("Test")
                .clickSave()
                .clickOnProductInGrid(product)
                .verifyVaccinationFacilityLabel()
                .verifyVaccinationFacilityTypeLabel()
                .verifyMilitaryFlagLabel()
                .verifyToolTip(VaccinePhysicianDetailsTooltips.VACCINATION_FACILITY.getLabel(), VaccinePhysicianDetailsTooltips.VACCINATION_FACILITY.getTootTip())
                .verifyToolTip(VaccinePhysicianDetailsTooltips.VACCINATION_FACILITY_TYPE.getLabel(), VaccinePhysicianDetailsTooltips.VACCINATION_FACILITY_TYPE.getTootTip())
                .verifyToolTip(VaccinePhysicianDetailsTooltips.MILITARY_FLAG.getLabel(), VaccinePhysicianDetailsTooltips.MILITARY_FLAG.getTootTip())
                .clickOnEditButtonFullView()


                .verifyVaccinationFacility(List.of("Mr Reporter Test"))
                .verifyVaccinationFacilityType(Vaccination_Facility_Type)
                .verifyMilitaryFlag(Military_Flag)
                .selectVaccinationFacility("Mr Reporter")
                .selectVaccinationFacilityType(VaccineFacilityTypeSnowflake.PHARMACY.getValue())
                .selectMilitaryFlag(MilitaryFlag.YES.getValue())
                .clickSave();

        UnifiedPageFactory.getProductFullView()
                .verifyVaccinationFacilityLabel()
                .verifyVaccinationFacilityTypeLabel()
                .verifyMilitaryFlagLabel()


                .verifyVaccinationFacilityTypeValue(VaccineFacilityTypeSnowflake.PHARMACY.getValue())
                .verifyMilitaryFlagValue(MilitaryFlag.YES.getValue())
                .verifyVaccinationFacilityValue("Mr Reporter Test");



    }
}
