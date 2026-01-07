package model;

import java.util.List;

public class Request {
    public String number,
                    name,
                    areaTemplateType,
                    domain,
                    type;

    public List<EntityTypesStatusModels> entityTypesStatusModels;

    public static class EntityTypesStatusModels {
        public String entityType;
        public String statusModel;

        public String getEntityType() {
            return entityType;
        }



        public String getStatusModel() {
            return statusModel;
        }

    }

    public String getNumber() {
        return number;
    }


    public String getName() {
        return name;
    }


    public String getAreaTemplateType() {
        return areaTemplateType;
    }


    public String getDomain() {
        return domain;
    }

    public String getType() {
        return type;
    }


    public List<EntityTypesStatusModels> getEntityTypesStatusModels() {
        return entityTypesStatusModels;
    }

    }


