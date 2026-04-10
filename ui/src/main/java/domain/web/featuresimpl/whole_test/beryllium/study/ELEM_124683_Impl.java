package domain.web.featuresimpl.whole_test.beryllium.study;

import db.models.RefStudyHierarchyModel;
import db.objects.RefStudySnowflake;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.CaseProcessingPageFactory;

import java.util.List;

public class ELEM_124683_Impl implements Feature {

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        RefStudyHierarchyModel study = RefStudySnowflake.getStudyByStudyArmCodeWithLowestStudyArmSeqId(List.of(
                RefStudySnowflake.STUDY_DRUG_VS_PLACEBO_VS_COMPARATOR_ARM_002_PV_002,
                RefStudySnowflake.ABC_001_ARM_003_PV_002));

        UnifiedPageFactory.getCaseDetailsPage()
                .verifyStudyEncoding(study.getProtocolNum(), true)
                .verifyStudyArmsEncoding(study.getStudyArmNameLocalized(), true);
    }

}
