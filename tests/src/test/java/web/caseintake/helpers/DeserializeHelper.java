package web.caseintake.helpers;

import data.models.caseintake.modelrepository.ModelRepositoryDeserialize;

public class DeserializeHelper {
    public static class Deserialize {
        public static ModelRepositoryDeserialize deserialize() {
            return new ModelRepositoryDeserialize();
        }
    }
}
