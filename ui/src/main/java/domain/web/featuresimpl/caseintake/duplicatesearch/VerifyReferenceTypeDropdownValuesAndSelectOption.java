package domain.web.featuresimpl.caseintake.duplicatesearch;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.HashMap;

public class VerifyReferenceTypeDropdownValuesAndSelectOption implements Feature {
    private final HashMap<String, Integer> referenceTypeOptions;
    private final String fieldname;
    private final String referenceTypeValue;


    public VerifyReferenceTypeDropdownValuesAndSelectOption(String fieldname, HashMap<String, Integer> referenceTypeOptions, String referenceTypeValue) {
        this.fieldname = fieldname;
        this.referenceTypeOptions = referenceTypeOptions;
        this.referenceTypeValue = referenceTypeValue;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
            UnifiedPageFactory.getDuplicateSearchPage()
                    .verifyReferenceTypeDropdownValuesAndCount(fieldname, referenceTypeOptions)
                    .selectCodeListDropdownValueInSearchPage(fieldname, referenceTypeValue);
    }
}
