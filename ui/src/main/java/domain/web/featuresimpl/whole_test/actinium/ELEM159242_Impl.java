package domain.web.featuresimpl.whole_test.actinium;

import data.constans.UIStrings;
import data.enums.caseintake.ProductAdministrationTooltips;
import data.picklists.CumulativeDoseFirstEventUnit;
import data.picklists.GestationPeriodExposureUnit;
import data.picklists.TimeBetweenDoseSnowflake;
import data.picklists.VaccineFacilityTypeSnowflake;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static data.constans.UIStrings.*;

public class ELEM159242_Impl implements Feature {


    private String vaccine;
    private List<String> TimeBetweenDose_Type = Stream.of(TimeBetweenDoseSnowflake.values()).map(tp -> tp.getValue()).sorted().collect(Collectors.toList());
    private List<String> GestationPeriodExposureUnit_Type = Stream.of(GestationPeriodExposureUnit.values()).map(tp -> tp.getValue()).sorted().collect(Collectors.toList());
    private List<String> CumulativeDoseFirstEventUnit_Type = Stream.of(CumulativeDoseFirstEventUnit.values()).map(tp -> tp.getValue()).sorted().collect(Collectors.toList());

    public ELEM159242_Impl(String vaccine) {
         this.vaccine = vaccine;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {


        // verifying vaccine  full edit/overlay
        UnifiedPageFactory.getCaseDetailsPage().clickProductEditIcon(vaccine)
                .verifyProductAdministrationSectionLabel(CUMULATIVE_DOSE_TO_FIRST_EVENT)
                .verifyProductAdministrationSectionLabel(CUMULATIVE_DOSE_TO_FIRST_EVENT_UNIT)
                .verifyProductAdministrationSectionLabel(TIME_BETWEEN_FIRST_DOSE_PRIMARY_EVENT)
                .verifyProductAdministrationSectionLabel(TIME_BETWEEN_FIRST_DOSE_PRIMARY_EVENT_UNIT)
                .verifyProductAdministrationSectionLabel(TIME_BETWEEN_LAST_DOSE_PRIMARY_EVENT)
                .verifyProductAdministrationSectionLabel(TIME_BETWEEN_LAST_DOSE_PRIMARY_EVENT_UNIT)
                .verifyProductAdministrationSectionLabel(GESTATION_PERIOD_AT_EXPOSURE)
                .verifyProductAdministrationSectionLabel(GESTATION_PERIOD_AT_EXPOSURE_UNIT)
                .verifyProductAdministrationSectionFieldType(CUMULATIVE_DOSE_TO_FIRST_EVENT,"decimal")
                .verifyProductAdministrationSectionFieldType(TIME_BETWEEN_FIRST_DOSE_PRIMARY_EVENT,"decimal")
                .verifyProductAdministrationSectionFieldType(TIME_BETWEEN_LAST_DOSE_PRIMARY_EVENT,"decimal")
                .verifyProductAdministrationSectionFieldType(GESTATION_PERIOD_AT_EXPOSURE,"decimal")
                .verifyTimeBetweenFirstDosePrimaryEventUnitPickList(TimeBetweenDose_Type)
                .verifyTimeBetweenLastDosePrimaryEventUnitPickList(TimeBetweenDose_Type)
                .verifyGestationPeriodExposureUnitPickList(GestationPeriodExposureUnit_Type)
                .verifyCumulativeDoseFirstEventPickList(CumulativeDoseFirstEventUnit_Type)
                .verifyToolTip(TIME_BETWEEN_FIRST_DOSE_PRIMARY_EVENT, ProductAdministrationTooltips.TIME_BETWEEN_FIRST_DOSE_PRIMARY_EVENT.getTootTip())
                .verifyToolTip(TIME_BETWEEN_FIRST_DOSE_PRIMARY_EVENT_UNIT, ProductAdministrationTooltips.TIME_BETWEEN_FIRST_DOSE_PRIMARY_EVENT_UNIT.getTootTip())
                .verifyToolTip(TIME_BETWEEN_LAST_DOSE_PRIMARY_EVENT, ProductAdministrationTooltips.TIME_BETWEEN_LAST_DOSE_PRIMARY_EVENT.getTootTip())
                .verifyToolTip(TIME_BETWEEN_LAST_DOSE_PRIMARY_EVENT_UNIT, ProductAdministrationTooltips.TIME_BETWEEN_LAST_DOSE_PRIMARY_EVENT_UNIT.getTootTip())
                .verifyToolTip(GESTATION_PERIOD_AT_EXPOSURE, ProductAdministrationTooltips.GESTATION_PERIOD_AT_EXPOSURE.getTootTip())
                .verifyToolTip(GESTATION_PERIOD_AT_EXPOSURE_UNIT, ProductAdministrationTooltips.GESTATION_PERIOD_AT_EXPOSURE_UNIT.getTootTip())
                .setValueToInputField(CUMULATIVE_DOSE_TO_FIRST_EVENT,"11")
                .setValueToInputField(TIME_BETWEEN_FIRST_DOSE_PRIMARY_EVENT,"22")
                .setValueToInputField(TIME_BETWEEN_LAST_DOSE_PRIMARY_EVENT,"33")
                .setValueToInputField(GESTATION_PERIOD_AT_EXPOSURE,"44")
                .selectPickListValue(TIME_BETWEEN_FIRST_DOSE_PRIMARY_EVENT_UNIT,TimeBetweenDose_Type.get(1))
                .selectPickListValue(TIME_BETWEEN_LAST_DOSE_PRIMARY_EVENT_UNIT,TimeBetweenDose_Type.get(1))
                .selectPickListValue(CUMULATIVE_DOSE_TO_FIRST_EVENT_UNIT,CumulativeDoseFirstEventUnit_Type.get(1))
                .selectPickListValue(GESTATION_PERIOD_AT_EXPOSURE_UNIT,GestationPeriodExposureUnit_Type.get(1))
                .clickSave();

       UnifiedPageFactory.getCaseDetailsPage().verifyProductNameInProductsGrid(vaccine);
        UnifiedPageFactory.getCaseDetailsPage().clickOnProductInGrid(vaccine)
                .verifyValueOfNumberField(CUMULATIVE_DOSE_TO_FIRST_EVENT,"11")
                .verifyValueOfNumberField(TIME_BETWEEN_FIRST_DOSE_PRIMARY_EVENT,"22")
                .verifyValueOfNumberField(TIME_BETWEEN_LAST_DOSE_PRIMARY_EVENT,"33")
                .verifyValueOfNumberField(GESTATION_PERIOD_AT_EXPOSURE,"44")
                .verifyValueOfTextField(CUMULATIVE_DOSE_TO_FIRST_EVENT_UNIT,CumulativeDoseFirstEventUnit_Type.get(1))
                .verifyValueOfTextField(TIME_BETWEEN_FIRST_DOSE_PRIMARY_EVENT_UNIT,TimeBetweenDose_Type.get(1))
                .verifyValueOfTextField(TIME_BETWEEN_LAST_DOSE_PRIMARY_EVENT_UNIT,TimeBetweenDose_Type.get(1))
                .verifyValueOfTextField(GESTATION_PERIOD_AT_EXPOSURE_UNIT,GestationPeriodExposureUnit_Type.get(1));

    }
}
