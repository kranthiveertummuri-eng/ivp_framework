package domain.web.featuresimpl.whole_test.actinium;
import data.picklists.GenderIdentificationPicklist;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.List;
public class GenderIdentificationOnNewPatientPage_Impl implements Feature {
    public GenderIdentificationOnNewPatientPage_Impl(List<String> genderIdentificationPickListValues) {
        this.genderIdentificationPickListValues = genderIdentificationPickListValues;
    }
    List<String> genderIdentificationPickListValues;

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewPatient()
                .verifyGenderIdentificationLabel()
                .verifyGenderIdentificationPickListValues(genderIdentificationPickListValues)
                .selectGenderIdentificationPickListValue(GenderIdentificationPicklist.VALUE_6.getValue())
                .clickSaveButton();

    }

}
