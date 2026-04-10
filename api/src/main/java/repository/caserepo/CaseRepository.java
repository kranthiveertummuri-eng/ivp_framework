package repository.caserepo;

public class CaseRepository {

    private CaseRepository() {
    }

    public static ICaseDataRepo getCaseTemplateReposirory() {
        return CaseTemplate.INSTANCE_HOLDER;
    }


    private static class CaseTemplate {

        static final ICaseDataRepo INSTANCE_HOLDER = new TemplateCSRecordRepo();
    }
}