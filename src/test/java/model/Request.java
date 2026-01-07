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

        public void setEntityType(String entityType) {
            this.entityType = entityType;
        }

        public String getStatusModel() {
            return statusModel;
        }

        public void setStatusModel(String statusModel) {
            this.statusModel = statusModel;
        }
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAreaTemplateType() {
        return areaTemplateType;
    }

    public void setAreaTemplateType(String areaTemplateType) {
        this.areaTemplateType = areaTemplateType;
    }

    public String getDomain() {
        return domain;
    }

    public void setDomain(String domain) {
        this.domain = domain;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public List<EntityTypesStatusModels> getEntityTypesStatusModels() {
        return entityTypesStatusModels;
    }

    public void setEntityTypesStatusModels(List<EntityTypesStatusModels> entityTypesStatusModels) {
        this.entityTypesStatusModels = entityTypesStatusModels;
    }
    //    {
//        "number": "TST-1",
//            "name": "Test name",
//            "areaTemplateType": "Канбан",
//            "domain": "default",
//            "entityTypesStatusModels": [
//        {
//            "entityType": "epic",
//                "statusModel": "epicStatusModel"
//        },
//        {
//            "entityType": "story",
//                "statusModel": "storyStatusModel"
//        }
//    ],
//        "type": "area_template"
//    }

}