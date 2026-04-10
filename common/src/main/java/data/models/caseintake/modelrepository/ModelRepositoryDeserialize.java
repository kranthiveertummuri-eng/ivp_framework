package data.models.caseintake.modelrepository;

import data.models.caseintake.InboxComponentModel;
import utils.SerializationUtilsInternal;

public class ModelRepositoryDeserialize implements IModelRepository {
    @Override
    public InboxComponentModel globalNewInboxRecord(String inboxItem) {
        return SerializationUtilsInternal.deserialize(ModelPaths.GLOBAL_NEW.getPath().toFile());
    }

    @Override
    public InboxComponentModel globalInvalidSupervisorRecord(String inboxItem) {
        return SerializationUtilsInternal.deserialize(ModelPaths.GLOBAL_INVALID_SUPERVISOR.getPath().toFile());
    }

    @Override
    public InboxComponentModel globalInvalidIntakeRecord(String inboxItem) {
        return SerializationUtilsInternal.deserialize(ModelPaths.GLOBAL_INVALID_INTAKE.getPath().toFile());
    }

    @Override
    public InboxComponentModel globalInProgressSupervisorRecord(String inboxItem) {
        return SerializationUtilsInternal.deserialize(ModelPaths.GLOBAL_IN_PROGRESS_SUPERVISOR.getPath().toFile());
    }

    @Override
    public InboxComponentModel globalInProgressIntakeRecord(String inboxItem) {
        return SerializationUtilsInternal.deserialize(ModelPaths.GLOBAL_IN_PROGRESS_INTAKE.getPath().toFile());
    }

    @Override
    public InboxComponentModel globalAcceptedSupervisorRecord(String inboxItem) {
        return SerializationUtilsInternal.deserialize(ModelPaths.GLOBAL_ACCEPTED_SUPERVISOR.getPath().toFile());
    }

    @Override
    public InboxComponentModel affiliateCompleteSupervisorRecord(String inboxItem) {
        return SerializationUtilsInternal.deserialize(ModelPaths.AFFILIATE_COMPLETE.getPath().toFile());
    }

    @Override
    public InboxComponentModel affiliateInProgressIntakeRecord(String inboxItem) {
        return SerializationUtilsInternal.deserialize(ModelPaths.AFFILIATE_IN_PROGRESS_INTAKE.getPath().toFile());
    }

    @Override
    public InboxComponentModel globalDuplicateIntakeRecord(String inboxItem) {
        return SerializationUtilsInternal.deserialize(ModelPaths.GLOBAL_DUPLICATE_INTAKE.getPath().toFile());
    }

    @Override
    public InboxComponentModel globalDuplicateSupervisorGroupRecord(String inboxItem) {
        return SerializationUtilsInternal.deserialize(ModelPaths.GLOBAL_DUPLICATE_SUPERVISOR_GROUP.getPath().toFile());
    }

    @Override
    public InboxComponentModel globalDuplicateSupervisorRecord(String inboxItem) {
        return SerializationUtilsInternal.deserialize(ModelPaths.GLOBAL_DUPLICATE_SUPERVISOR.getPath().toFile());
    }

    @Override
    public InboxComponentModel globalDuplicateIntakeGroupRecord(String inboxItem) {
        return SerializationUtilsInternal.deserialize(ModelPaths.GLOBAL_DUPLICATE_INTAKE_GROUP.getPath().toFile());
    }

    @Override
    public InboxComponentModel affiliateDuplicateIntakeRecord(String inboxItem) {
        return SerializationUtilsInternal.deserialize(ModelPaths.AFFILIATE_DUPLICATE_INTAKE.getPath().toFile());
    }

    @Override
    public InboxComponentModel affiliateDuplicateIntakeGroupRecord(String inboxItem) {
        return SerializationUtilsInternal.deserialize(ModelPaths.AFFILIATE_DUPLICATE_INTAKE_GROUP.getPath().toFile());
    }

    @Override
    public InboxComponentModel affiliateDuplicateSupervisorRecord(String inboxItem) {
        return SerializationUtilsInternal.deserialize(ModelPaths.AFFILIATE_DUPLICATE_SUPERVISOR.getPath().toFile());
    }

    @Override
    public InboxComponentModel affiliateDuplicateSupervisorGroupRecord(String inboxItem) {
        return SerializationUtilsInternal.deserialize(ModelPaths.AFFILIATE_DUPLICATE_SUPERVISOR_GROUP.getPath().toFile());
    }

    @Override
    public InboxComponentModel affiliateInProgressSupervisorRecord(String inboxItem) {
        return SerializationUtilsInternal.deserialize(ModelPaths.AFFILIATE_IN_PROGRESS_SUPERVISOR.getPath().toFile());
    }

    @Override
    public InboxComponentModel affiliateAcceptedIntakeRecord(String inboxItem) {
        return SerializationUtilsInternal.deserialize(ModelPaths.AFFILIATE_ACCEPTED_INTAKE.getPath().toFile());
    }

    @Override
    public InboxComponentModel affiliateAcceptedIntakeGroupRecord(String inboxItem) {
        return SerializationUtilsInternal.deserialize(ModelPaths.AFFILIATE_ACCEPTED_INTAKE_GROUP.getPath().toFile());
    }

    @Override
    public InboxComponentModel affiliateAcceptedSupervisorRecord(String inboxItem) {
        return SerializationUtilsInternal.deserialize(ModelPaths.AFFILIATE_ACCEPTED_SUPERVISOR.getPath().toFile());
    }

    @Override
    public InboxComponentModel affiliateAcceptedSupervisorGroupRecord(String inboxItem) {
        return SerializationUtilsInternal.deserialize(ModelPaths.AFFILIATE_ACCEPTED_SUPERVISOR_GROUP.getPath().toFile());
    }

    @Override
    public InboxComponentModel affiliateIntakeIntakeRecord(String inboxItem) {
        return SerializationUtilsInternal.deserialize(ModelPaths.AFFILIATE_INTAKE_INTAKE.getPath().toFile());
    }

    @Override
    public InboxComponentModel affiliateIntakeSupervisorRecord(String inboxItem) {
        return SerializationUtilsInternal.deserialize(ModelPaths.AFFILIATE_INTAKE_SUPERVISOR.getPath().toFile());
    }

    @Override
    public InboxComponentModel affiliateInvalidIntakeRecord(String inboxItem) {
        return SerializationUtilsInternal.deserialize(ModelPaths.AFFILIATE_INVALID_INTAKE.getPath().toFile());
    }

    @Override
    public InboxComponentModel affiliateInvalidSupervisorRecord(String inboxItem) {
        return SerializationUtilsInternal.deserialize(ModelPaths.AFFILIATE_INVALID_SUPERVISOR.getPath().toFile());
    }

    @Override
    public InboxComponentModel affiliateNewInboxRecord(String inboxItem) {
        return SerializationUtilsInternal.deserialize(ModelPaths.AFFILIATE_NEW.getPath().toFile());
    }

    @Override
    public InboxComponentModel globalNewInboxGroupRecord(String inboxItem) {
        return SerializationUtilsInternal.deserialize(ModelPaths.GLOBAL_NEW_GROUP.getPath().toFile());
    }

    @Override
    public InboxComponentModel globalInvalidSupervisorGroupRecord(String inboxItem) {
        return SerializationUtilsInternal.deserialize(ModelPaths.GLOBAL_INVALID_SUPERVISOR_GROUP.getPath().toFile());
    }

    @Override
    public InboxComponentModel globalInvalidIntakeGroupRecord(String inboxItem) {
        return SerializationUtilsInternal.deserialize(ModelPaths.GLOBAL_INVALID_INTAKE_GROUP.getPath().toFile());
    }

    @Override
    public InboxComponentModel globalInProgressSupervisorGroupRecord(String inboxItem) {
        return SerializationUtilsInternal.deserialize(ModelPaths.GLOBAL_IN_PROGRESS_SUPERVISOR_GROUP.getPath().toFile());
    }

    @Override
    public InboxComponentModel globalInProgressIntakeGroupRecord(String inboxItem) {
        return SerializationUtilsInternal.deserialize(ModelPaths.GLOBAL_IN_PROGRESS_INTAKE_GROUP.getPath().toFile());
    }

    @Override
    public InboxComponentModel globalAcceptedIntakeGroupRecord(String inboxItem) {
        return SerializationUtilsInternal.deserialize(ModelPaths.GLOBAL_ACCEPTED_INTAKE_GROUP.getPath().toFile());
    }

    @Override
    public InboxComponentModel globalAcceptedSupervisorGroupRecord(String inboxItem) {
        return SerializationUtilsInternal.deserialize(ModelPaths.GLOBAL_ACCEPTED_SUPERVISOR_GROUP.getPath().toFile());
    }

    @Override
    public InboxComponentModel globalAcceptedIntakeRecord(String inboxItem) {
        return SerializationUtilsInternal.deserialize(ModelPaths.GLOBAL_ACCEPTED_INTAKE.getPath().toFile());
    }

    @Override
    public InboxComponentModel affiliateCompleteSupervisorGroupRecord(String inboxItem) {
        return SerializationUtilsInternal.deserialize(ModelPaths.AFFILIATE_COMPLETE_GROUP.getPath().toFile());
    }

    @Override
    public InboxComponentModel affiliateInProgressIntakeGroupRecord(String inboxItem) {
        return SerializationUtilsInternal.deserialize(ModelPaths.AFFILIATE_IN_PROGRESS_INTAKE_GROUP.getPath().toFile());
    }

    @Override
    public InboxComponentModel affiliateInProgressSupervisorGroupRecord(String inboxItem) {
        return SerializationUtilsInternal.deserialize(ModelPaths.AFFILIATE_IN_PROGRESS_SUPERVISOR_GROUP.getPath().toFile());
    }

    @Override
    public InboxComponentModel affiliateIntakeIntakeGroupRecord(String inboxItem) {
        return SerializationUtilsInternal.deserialize(ModelPaths.AFFILIATE_INTAKE_INTAKE_GROUP.getPath().toFile());
    }

    @Override
    public InboxComponentModel affiliateIntakeSupervisorGroupRecord(String inboxItem) {
        return SerializationUtilsInternal.deserialize(ModelPaths.AFFILIATE_INTAKE_SUPERVISOR_GROUP.getPath().toFile());
    }

    @Override
    public InboxComponentModel affiliateInvalidIntakeGroupRecord(String inboxItem) {
        return SerializationUtilsInternal.deserialize(ModelPaths.AFFILIATE_INVALID_INTAKE_GROUP.getPath().toFile());
    }

    @Override
    public InboxComponentModel affiliateInvalidSupervisorGroupRecord(String inboxItem) {
        return SerializationUtilsInternal.deserialize(ModelPaths.AFFILIATE_INVALID_SUPERVISOR_GROUP.getPath().toFile());
    }

    @Override
    public InboxComponentModel affiliateNewInboxGroupRecord(String inboxItem) {
        return SerializationUtilsInternal.deserialize(ModelPaths.AFFILIATE_NEW_GROUP.getPath().toFile());
    }


}