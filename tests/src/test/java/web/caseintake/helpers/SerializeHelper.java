package web.caseintake.helpers;

import data.models.caseintake.modelrepository.ModelRepositorySerialize;

public final class SerializeHelper {
    public static class Serialize {
        public static ModelRepositorySerialize serialize() {
            return new ModelRepositorySerialize();
        }
    }
}