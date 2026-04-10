package data.models.caseintake.modelrepository;

import data.models.caseintake.InboxComponentModel;
import utils.SerializationUtilsInternal;

public class ModelRepositorySerialize implements IModelRepository {
    /**
     * This class should implement {@link ModelRepository} and contain the instance of
     * {@link ModelRepository yImpl}.
     * Every implemented method should serialize object obtained from appropriated method of
     * {@link ModelRepository} before returned it.de
     * File paths are located in {@link ModelPaths}.
     * If file already exists then rewrite it.
     */
    private final ModelRepository REPOSITORY = new ModelRepository();

    @Override
    public InboxComponentModel globalNewInboxRecord(String inboxItem) {
        SerializationUtilsInternal.serialize(REPOSITORY.globalNewInboxRecord(inboxItem), ModelPaths.GLOBAL_NEW.getPath().toFile());
        return REPOSITORY.globalNewInboxRecord(inboxItem);
    }

    @Override
    public InboxComponentModel globalInvalidSupervisorRecord(String inboxItem) {
        SerializationUtilsInternal.serialize(REPOSITORY.globalNewInboxRecord(inboxItem), ModelPaths.GLOBAL_INVALID_SUPERVISOR.getPath().toFile());
        return REPOSITORY.globalNewInboxRecord(inboxItem);
    }

    @Override
    public InboxComponentModel globalInvalidIntakeRecord(String inboxItem) {
        SerializationUtilsInternal.serialize(REPOSITORY.globalNewInboxRecord(inboxItem), ModelPaths.GLOBAL_INVALID_INTAKE.getPath().toFile());
        return REPOSITORY.globalNewInboxRecord(inboxItem);
    }

    @Override
    public InboxComponentModel globalInProgressSupervisorRecord(String inboxItem) {
        SerializationUtilsInternal.serialize(REPOSITORY.globalInProgressSupervisorRecord(inboxItem), ModelPaths.GLOBAL_IN_PROGRESS_SUPERVISOR.getPath().toFile());
        return REPOSITORY.globalNewInboxRecord(inboxItem);
    }

    @Override
    public InboxComponentModel globalInProgressIntakeRecord(String inboxItem) {
        SerializationUtilsInternal.serialize(REPOSITORY.globalNewInboxRecord(inboxItem), ModelPaths.GLOBAL_IN_PROGRESS_INTAKE.getPath().toFile());
        return REPOSITORY.globalNewInboxRecord(inboxItem);
    }

    @Override
    public InboxComponentModel globalAcceptedSupervisorRecord(String inboxItem) {
        SerializationUtilsInternal.serialize(REPOSITORY.globalNewInboxRecord(inboxItem), ModelPaths.GLOBAL_ACCEPTED_SUPERVISOR.getPath().toFile());
        return REPOSITORY.globalNewInboxRecord(inboxItem);
    }

    @Override
    public InboxComponentModel affiliateCompleteSupervisorRecord(String inboxItem) {
        SerializationUtilsInternal.serialize(REPOSITORY.globalNewInboxRecord(inboxItem), ModelPaths.AFFILIATE_COMPLETE.getPath().toFile());
        return REPOSITORY.globalNewInboxRecord(inboxItem);
    }

    @Override
    public InboxComponentModel affiliateInProgressIntakeRecord(String inboxItem) {
        SerializationUtilsInternal.serialize(REPOSITORY.globalNewInboxRecord(inboxItem), ModelPaths.AFFILIATE_IN_PROGRESS_INTAKE.getPath().toFile());
        return REPOSITORY.globalNewInboxRecord(inboxItem);
    }

    @Override
    public InboxComponentModel affiliateInProgressSupervisorRecord(String inboxItem) {
        SerializationUtilsInternal.serialize(REPOSITORY.globalNewInboxRecord(inboxItem), ModelPaths.AFFILIATE_IN_PROGRESS_SUPERVISOR.getPath().toFile());
        return REPOSITORY.globalNewInboxRecord(inboxItem);
    }

    @Override
    public InboxComponentModel affiliateAcceptedIntakeRecord(String inboxItem) {
        SerializationUtilsInternal.serialize(REPOSITORY.globalNewInboxRecord(inboxItem), ModelPaths.AFFILIATE_ACCEPTED_INTAKE.getPath().toFile());
        return REPOSITORY.globalNewInboxRecord(inboxItem);
    }

    @Override
    public InboxComponentModel affiliateAcceptedSupervisorRecord(String inboxItem) {
        SerializationUtilsInternal.serialize(REPOSITORY.globalNewInboxRecord(inboxItem), ModelPaths.AFFILIATE_ACCEPTED_SUPERVISOR.getPath().toFile());
        return REPOSITORY.globalNewInboxRecord(inboxItem);
    }

    @Override
    public InboxComponentModel globalDuplicateIntakeRecord(String inboxItem) {
        SerializationUtilsInternal.serialize(REPOSITORY.globalNewInboxRecord(inboxItem), ModelPaths.GLOBAL_DUPLICATE_INTAKE.getPath().toFile());
        return REPOSITORY.globalNewInboxRecord(inboxItem);
    }

    @Override
    public InboxComponentModel globalDuplicateSupervisorGroupRecord(String inboxItem) {
        SerializationUtilsInternal.serialize(REPOSITORY.globalNewInboxRecord(inboxItem), ModelPaths.GLOBAL_DUPLICATE_SUPERVISOR_GROUP.getPath().toFile());
        return REPOSITORY.globalNewInboxRecord(inboxItem);
    }

    @Override
    public InboxComponentModel globalDuplicateSupervisorRecord(String inboxItem) {
        SerializationUtilsInternal.serialize(REPOSITORY.globalNewInboxRecord(inboxItem), ModelPaths.GLOBAL_DUPLICATE_SUPERVISOR.getPath().toFile());
        return REPOSITORY.globalNewInboxRecord(inboxItem);
    }

    @Override
    public InboxComponentModel globalDuplicateIntakeGroupRecord(String inboxItem) {
        SerializationUtilsInternal.serialize(REPOSITORY.globalNewInboxRecord(inboxItem), ModelPaths.GLOBAL_DUPLICATE_INTAKE_GROUP.getPath().toFile());
        return REPOSITORY.globalNewInboxRecord(inboxItem);
    }

    @Override
    public InboxComponentModel affiliateDuplicateIntakeRecord(String inboxItem) {
        SerializationUtilsInternal.serialize(REPOSITORY.globalNewInboxRecord(inboxItem), ModelPaths.AFFILIATE_DUPLICATE_INTAKE.getPath().toFile());
        return REPOSITORY.globalNewInboxRecord(inboxItem);
    }

    @Override
    public InboxComponentModel affiliateDuplicateSupervisorGroupRecord(String inboxItem) {
        SerializationUtilsInternal.serialize(REPOSITORY.globalNewInboxRecord(inboxItem), ModelPaths.AFFILIATE_DUPLICATE_SUPERVISOR_GROUP.getPath().toFile());
        return REPOSITORY.globalNewInboxRecord(inboxItem);
    }

    @Override
    public InboxComponentModel affiliateDuplicateSupervisorRecord(String inboxItem) {
        SerializationUtilsInternal.serialize(REPOSITORY.globalNewInboxRecord(inboxItem), ModelPaths.AFFILIATE_DUPLICATE_SUPERVISOR.getPath().toFile());
        return REPOSITORY.globalNewInboxRecord(inboxItem);
    }

    @Override
    public InboxComponentModel affiliateDuplicateIntakeGroupRecord(String inboxItem) {
        SerializationUtilsInternal.serialize(REPOSITORY.globalNewInboxRecord(inboxItem), ModelPaths.AFFILIATE_DUPLICATE_INTAKE_GROUP.getPath().toFile());
        return REPOSITORY.globalNewInboxRecord(inboxItem);
    }

    @Override
    public InboxComponentModel affiliateIntakeIntakeRecord(String inboxItem) {
        SerializationUtilsInternal.serialize(REPOSITORY.globalNewInboxRecord(inboxItem), ModelPaths.AFFILIATE_INTAKE_INTAKE.getPath().toFile());
        return REPOSITORY.globalNewInboxRecord(inboxItem);
    }

    @Override
    public InboxComponentModel affiliateIntakeSupervisorRecord(String inboxItem) {
        SerializationUtilsInternal.serialize(REPOSITORY.globalNewInboxRecord(inboxItem), ModelPaths.AFFILIATE_INTAKE_SUPERVISOR.getPath().toFile());
        return REPOSITORY.globalNewInboxRecord(inboxItem);
    }

    @Override
    public InboxComponentModel affiliateInvalidIntakeRecord(String inboxItem) {
        SerializationUtilsInternal.serialize(REPOSITORY.globalNewInboxRecord(inboxItem), ModelPaths.AFFILIATE_INVALID_INTAKE.getPath().toFile());
        return REPOSITORY.globalNewInboxRecord(inboxItem);
    }

    @Override
    public InboxComponentModel affiliateInvalidSupervisorRecord(String inboxItem) {
        SerializationUtilsInternal.serialize(REPOSITORY.globalNewInboxRecord(inboxItem), ModelPaths.AFFILIATE_INVALID_SUPERVISOR.getPath().toFile());
        return REPOSITORY.globalNewInboxRecord(inboxItem);
    }

    @Override
    public InboxComponentModel affiliateNewInboxRecord(String inboxItem) {
        SerializationUtilsInternal.serialize(REPOSITORY.globalNewInboxRecord(inboxItem), ModelPaths.AFFILIATE_NEW.getPath().toFile());
        return REPOSITORY.globalNewInboxRecord(inboxItem);
    }

    @Override
    public InboxComponentModel globalNewInboxGroupRecord(String inboxItem) {
        SerializationUtilsInternal.serialize(REPOSITORY.globalNewInboxRecord(inboxItem), ModelPaths.GLOBAL_NEW_GROUP.getPath().toFile());
        return REPOSITORY.globalNewInboxRecord(inboxItem);
    }

    @Override
    public InboxComponentModel globalInvalidSupervisorGroupRecord(String inboxItem) {
        SerializationUtilsInternal.serialize(REPOSITORY.globalNewInboxRecord(inboxItem), ModelPaths.GLOBAL_INVALID_SUPERVISOR_GROUP.getPath().toFile());
        return REPOSITORY.globalNewInboxRecord(inboxItem);
    }

    @Override
    public InboxComponentModel globalInvalidIntakeGroupRecord(String inboxItem) {
        SerializationUtilsInternal.serialize(REPOSITORY.globalNewInboxRecord(inboxItem), ModelPaths.GLOBAL_INVALID_INTAKE_GROUP.getPath().toFile());
        return REPOSITORY.globalNewInboxRecord(inboxItem);
    }

    @Override
    public InboxComponentModel globalInProgressSupervisorGroupRecord(String inboxItem) {
        SerializationUtilsInternal.serialize(REPOSITORY.globalInProgressSupervisorGroupRecord(inboxItem), ModelPaths.GLOBAL_IN_PROGRESS_SUPERVISOR_GROUP.getPath().toFile());
        return REPOSITORY.globalNewInboxGroupRecord(inboxItem);
    }

    @Override
    public InboxComponentModel globalInProgressIntakeGroupRecord(String inboxItem) {
        SerializationUtilsInternal.serialize(REPOSITORY.globalNewInboxGroupRecord(inboxItem), ModelPaths.GLOBAL_IN_PROGRESS_INTAKE_GROUP.getPath().toFile());
        return REPOSITORY.globalNewInboxGroupRecord(inboxItem);
    }

    @Override
    public InboxComponentModel globalAcceptedSupervisorGroupRecord(String inboxItem) {
        SerializationUtilsInternal.serialize(REPOSITORY.globalNewInboxGroupRecord(inboxItem), ModelPaths.GLOBAL_ACCEPTED_SUPERVISOR_GROUP.getPath().toFile());
        return REPOSITORY.globalNewInboxGroupRecord(inboxItem);
    }

    @Override
    public InboxComponentModel globalAcceptedIntakeGroupRecord(String inboxItem) {
        SerializationUtilsInternal.serialize(REPOSITORY.globalNewInboxGroupRecord(inboxItem), ModelPaths.GLOBAL_ACCEPTED_INTAKE_GROUP.getPath().toFile());
        return REPOSITORY.globalNewInboxGroupRecord(inboxItem);
    }

    @Override
    public InboxComponentModel globalAcceptedIntakeRecord(String inboxItem) {
        SerializationUtilsInternal.serialize(REPOSITORY.globalNewInboxGroupRecord(inboxItem), ModelPaths.GLOBAL_ACCEPTED_INTAKE.getPath().toFile());
        return REPOSITORY.globalNewInboxGroupRecord(inboxItem);
    }

    @Override
    public InboxComponentModel affiliateCompleteSupervisorGroupRecord(String inboxItem) {
        SerializationUtilsInternal.serialize(REPOSITORY.globalNewInboxGroupRecord(inboxItem), ModelPaths.AFFILIATE_COMPLETE_GROUP.getPath().toFile());
        return REPOSITORY.globalNewInboxGroupRecord(inboxItem);
    }

    @Override
    public InboxComponentModel affiliateInProgressIntakeGroupRecord(String inboxItem) {
        SerializationUtilsInternal.serialize(REPOSITORY.globalNewInboxGroupRecord(inboxItem), ModelPaths.AFFILIATE_IN_PROGRESS_INTAKE_GROUP.getPath().toFile());
        return REPOSITORY.globalNewInboxGroupRecord(inboxItem);
    }

    @Override
    public InboxComponentModel affiliateInProgressSupervisorGroupRecord(String inboxItem) {
        SerializationUtilsInternal.serialize(REPOSITORY.globalNewInboxGroupRecord(inboxItem), ModelPaths.AFFILIATE_IN_PROGRESS_SUPERVISOR_GROUP.getPath().toFile());
        return REPOSITORY.globalNewInboxGroupRecord(inboxItem);
    }

    @Override
    public InboxComponentModel affiliateAcceptedIntakeGroupRecord(String inboxItem) {
        SerializationUtilsInternal.serialize(REPOSITORY.globalNewInboxRecord(inboxItem), ModelPaths.AFFILIATE_ACCEPTED_INTAKE_GROUP.getPath().toFile());
        return REPOSITORY.globalNewInboxRecord(inboxItem);
    }

    @Override
    public InboxComponentModel affiliateAcceptedSupervisorGroupRecord(String inboxItem) {
        SerializationUtilsInternal.serialize(REPOSITORY.globalNewInboxRecord(inboxItem), ModelPaths.AFFILIATE_ACCEPTED_SUPERVISOR_GROUP.getPath().toFile());
        return REPOSITORY.globalNewInboxRecord(inboxItem);
    }

    @Override
    public InboxComponentModel affiliateIntakeIntakeGroupRecord(String inboxItem) {
        SerializationUtilsInternal.serialize(REPOSITORY.globalNewInboxGroupRecord(inboxItem), ModelPaths.AFFILIATE_INTAKE_INTAKE_GROUP.getPath().toFile());
        return REPOSITORY.globalNewInboxGroupRecord(inboxItem);
    }

    @Override
    public InboxComponentModel affiliateIntakeSupervisorGroupRecord(String inboxItem) {
        SerializationUtilsInternal.serialize(REPOSITORY.globalNewInboxGroupRecord(inboxItem), ModelPaths.AFFILIATE_INTAKE_SUPERVISOR_GROUP.getPath().toFile());
        return REPOSITORY.globalNewInboxGroupRecord(inboxItem);
    }

    @Override
    public InboxComponentModel affiliateInvalidIntakeGroupRecord(String inboxItem) {
        SerializationUtilsInternal.serialize(REPOSITORY.globalNewInboxGroupRecord(inboxItem), ModelPaths.AFFILIATE_INVALID_INTAKE_GROUP.getPath().toFile());
        return REPOSITORY.globalNewInboxGroupRecord(inboxItem);
    }

    @Override
    public InboxComponentModel affiliateInvalidSupervisorGroupRecord(String inboxItem) {
        SerializationUtilsInternal.serialize(REPOSITORY.globalNewInboxGroupRecord(inboxItem), ModelPaths.AFFILIATE_INVALID_SUPERVISOR_GROUP.getPath().toFile());
        return REPOSITORY.globalNewInboxGroupRecord(inboxItem);
    }

    @Override
    public InboxComponentModel affiliateNewInboxGroupRecord(String inboxItem) {
        SerializationUtilsInternal.serialize(REPOSITORY.globalNewInboxGroupRecord(inboxItem), ModelPaths.AFFILIATE_NEW.getPath().toFile());
        return REPOSITORY.globalNewInboxGroupRecord(inboxItem);
    }
}
