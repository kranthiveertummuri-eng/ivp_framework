package domain.web.featuresimpl.whole_test.actinium;

import data.constans.UIStrings;
import data.enums.caseintake.VaccineDosageInformationTooltips;
import data.picklists.DoseSequenceSnowflake;
import data.picklists.NF;
import data.picklists.VaccinationSitePicklist;
import data.picklists.YesNoUnknownNotApplicable;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.IProdDosageFullView;
import domain.web.page_objects_unified.pages.IProdDosageFullViewEdit;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import helpers.DateHelper;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ELEM158464_Impl implements Feature {

    List<String> labels = List.of(
            UIStrings.START_DATE,
            UIStrings.DURATION_OF_DRUG_ADMINISTRATION,
            UIStrings.DURATION_OF_DRUG_ADMINISTRATION_UNIT,
            UIStrings.DOSAGE,
            UIStrings.DOSE,
            UIStrings.DOSE_UNIT,
            UIStrings.FREQUENCY,
            UIStrings.ROUTE_OF_ADMINISTRATION,
            UIStrings.ROUTE_OF_ADMINISTRATION_EDQM,
            UIStrings.PARENT_ROUTE_OF_ADMINISTRATION,
            UIStrings.PARENT_ROUTE_OF_ADMINISTRATION_EDQM,
            UIStrings.DOSE_SEQUENCE,
            UIStrings.HOME_INFUSION,
            UIStrings.DOSE_NUMBER,
            UIStrings.VACCINATION_SITE,
            UIStrings.CYCLE_SERIES
    );

    private List<String> doseSequence = Stream.of(DoseSequenceSnowflake.values()).map(tp -> tp.getLabelLocalized()).collect(Collectors.toList());
    private List<String> vcaccinationSitePicklist = Stream.of(VaccinationSitePicklist.values()).map(tp -> tp.getValue()).collect(Collectors.toList());
    private List<String> homeInfusion = List.of(YesNoUnknownNotApplicable.YES.getText(),
            YesNoUnknownNotApplicable.NO.getText(),
            YesNoUnknownNotApplicable.UNKNOWN.getText());

    private String doseSequenceLabel = UiSheetLabelsFromSnowflake_D_L.DOSE_SEQUENCE__DRUG_VACCINE_COSMETIC__DOSAGE_INFORMATION.getLocalizedLabel();

    String pastDate = DateHelper.dateFormDMYWithDash.format(LocalDateTime.now().minusDays(1));
    String futureDate = DateHelper.dateFormDMYWithDash.format(LocalDateTime.now().plusDays(1));

    Map<String,String> toolTipLabelMessage = new LinkedHashMap<String,String>();

    IProdDosageFullView prodDosageFullView = UnifiedPageFactory.getProdDosageFullViewPage();

    public ELEM158464_Impl() {


    }

    String product;

    public ELEM158464_Impl(String product) {
        this.product = product;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
       IProdDosageFullViewEdit prodDosageFullViewEdit = UnifiedPageFactory.getCaseDetailsPage()
                .clickOnProductInGrid(product)
                .clickNewDosageInformation().clickProdDosageSaveButton();

        prodDosageFullViewEdit
                .clickProdDosageGridLink(UIStrings.CLICK_TO_VIEW);

        labels.forEach(label->prodDosageFullView.verifyLabel(label));

        for(VaccineDosageInformationTooltips value : VaccineDosageInformationTooltips.values())
        {
            toolTipLabelMessage.put(value.getLabel(),value.getTootTip());
        }

        toolTipLabelMessage.forEach( (label,msg)-> prodDosageFullViewEdit.verifyToolTip(label,msg));

        UnifiedPageFactory.getProdDosageFullViewPage()
                .clickOnEditButtonFullView();

        UnifiedPageFactory.getProdDosageFullViewEditPage()
                .enterDoseStartDate(DateHelper.dateFormDMYWithDash.format(LocalDateTime.now().plusDays(1)).replaceAll("-",""))
                .verifyHelperMessageExist(UIStrings.START_DATE_CANNOT_BE_A_FUTURE_DATE_ERROR)
                .clearDoseStartDate()
                .enterDoseStartDate(DateHelper.dateFormDMYWithDash.format(LocalDateTime.now().minusDays(1)).replaceAll("-",""))
                .enterDurationOfDrugAdministration("6")
                .enterDose("6")
                .setFrequency("Month")
                .setRouteAdministration("Auricular")
                .setParentRouteAdministration("Buccal")
                .verifyNFListAndSelectRouteAdministrationNFValue(NF.NASK.getText())
                .verifyNFListAndSelectParentRouteAdministrationNFValue(NF.NASK.getText())
                .verifyParentRouteAdministrationEDQMIsDisabled()
                .verifyRouteAdministrationEDQMIsDisabled()
                .enterDosage("Test1234")
                .verifyDoseSequencePickListValue(doseSequenceLabel,doseSequence)
                .verifyHomeInfusionPickListValue(homeInfusion)
                .selectDoseSequencePickListValue(doseSequence.get(0))
                .selectHomeInfusionPickListValue(homeInfusion.get(0))
                .enterDoseNumber("100")
                .verifyVaccinationSitePickListValue(UIStrings.VACCINATION_SITE,vcaccinationSitePicklist)
                .selectVaccinationSitePickListValue(vcaccinationSitePicklist.get(0))
                .setCycleSeries("Test1234")
                .clickOnSaveButtonToVerifyDVC()
                .verifyHelperMessageExist(UIStrings.DOSE_NUMBER_VALUE_OUTSIDE_OF_VALID_RANGE_ON_NUMERIC_FIELD)
                .clearDoseNumber()
                .enterDoseNumber("10")
                .clickProdDosageSaveButton();

        UnifiedPageFactory.getProdDosageFullViewPage()
                .clickOnEditButtonFullView();

        UnifiedPageFactory.getProdDosageFullViewEditPage()
                .verifyWarningDVC(UIStrings.DURATION_OF_DRUG_ADMINISTRATION,UIStrings.DURATION_OF_DRUG_ADMINISTRATION_WITH_UNIT_ASSOCIATED_IS_ENTERED_BUT_NO_UNIT_IS_SELECTED)
                .verifyWarningDVC(UIStrings.DOSE,UIStrings.DOSE_WITH_UNIT_ASSOCIATED_IS_ENTERED_BUT_NO_UNIT_IS_SELECTED)
                .selectDurationOfDrugAdminUnitPickListValue("Month")
                .selectDoseUnitPickListValue("%")
                .clickProdDosageSaveButton();



    }
}
