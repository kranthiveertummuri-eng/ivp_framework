package domain.web.featuresimpl.chromium;

import data.picklists.Section;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.List;

public class VerifyToggleIsEnabledForFieldsFeature implements Feature {

    private final Section section;
    private final String recordName;
    private final List<String> fields;

    public VerifyToggleIsEnabledForFieldsFeature(Section section, String recordName, List<String> fields) {
        this.section = section;
        this.recordName = recordName;
        this.fields = fields;
    }

    @Override
    public void init() {

    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseMergePage()
                .verifyToggleIsEnabledForFields(section, recordName, fields);
    }
}