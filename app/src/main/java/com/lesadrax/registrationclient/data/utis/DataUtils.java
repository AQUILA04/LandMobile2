package com.lesadrax.registrationclient.data.utis;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.lesadrax.registrationclient.data.model.Actor;
import com.lesadrax.registrationclient.data.model.RoleEnum;
import com.lesadrax.registrationclient.from.model.FormValue;
import com.lesadrax.registrationclient.from.utils.FileUtils;
import com.lesadrax.registrationclient.from.utils.FormDataUtils;

import java.util.Map;
import java.util.UUID;

public class DataUtils {

    public static JsonObject actorData(Actor actor, String synchroBatchNumber){

        if (actor.getFormValues() == null) return null;

        Map<String, FormValue> form = actor.getFormValues();

        Object role = FormDataUtils.getFormValueValue(form,"role");
        Object roleType = FormDataUtils.getFormValueValue(form,"roleType");

        JsonObject data = new JsonObject();

        if (RoleEnum.RoleType.PHYSICAL_PERSON.name().equals(roleType) || RoleEnum.RoleType.PHYSICAL_PERSON2.name().equals(roleType)){

            JsonObject json = new JsonObject();
            JsonObject docData = new JsonObject();

            for (Map.Entry<String, FormValue> entry : form.entrySet()) {
                String key = entry.getKey();
                FormValue value = entry.getValue();

                if ("integer".equals(value.getParseType())){
                    if (value.getRemoteValue() instanceof Integer) {
                        json.addProperty(key, (int) (value.getRemoteValue()));
                    }
                } else if ("boolean".equals(value.getParseType())){
                    if (value.getRemoteValue() instanceof Boolean) {
                        json.addProperty(key, (Boolean) (value.getRemoteValue()));
                    }
                } else {
                    System.out.println(key+" | "+value.getRemoteValue());
                    if (value.getRemoteValue() instanceof String) {
                        json.addProperty(key, (String) value.getRemoteValue());
                    }
                }

                if (key.equals("identificationDocNumber")
                        || key.equals("identificationDocType") || key.equals("otherIdentificationDocType")
                        || key.equals("identificationDocPhotoContentType")){
                    if (value.getRemoteValue() instanceof String) {
                        docData.addProperty(key, (String) value.getRemoteValue());
                    }
                }

                if(key.equals("identificationDocPhoto") && value.getRemoteValue() instanceof String){
                    docData.addProperty("identificationDocPhoto", FileUtils.convertFileToBase64WithPrefix((String)value.getRemoteValue()));
                }
            }

            json.add("identificationDoc", docData);
            data.add("physicalPerson", json);
        } else if (RoleEnum.RoleType.PRIVATE_LEGAL_ENTITY.name().equals(roleType)){
            JsonObject json = new JsonObject();
            JsonObject docData = new JsonObject();

            for (Map.Entry<String, FormValue> entry : form.entrySet()) {
                String key = entry.getKey();
                FormValue value = entry.getValue();

                if ("integer".equals(value.getParseType())){
                    if (value.getRemoteValue() instanceof Integer) {
                        json.addProperty(key, (int) (value.getRemoteValue()));
                    }
                } else if ("boolean".equals(value.getParseType())){
                    if (value.getRemoteValue() instanceof Boolean) {
                        json.addProperty(key, (Boolean) (value.getRemoteValue()));
                    }
                } else {
                    System.out.println(key+" | "+value.getRemoteValue());
                    if (value.getRemoteValue() instanceof String) {
                        json.addProperty(key, (String) value.getRemoteValue());
                    }
                }
                if (key.equals("identificationDocNumber")
                        || key.equals("identificationDocType") || key.equals("otherIdentificationDocType")
                        || key.equals("identificationDocPhotoContentType")){
                    if (value.getRemoteValue() instanceof String) {
                        docData.addProperty(key, (String) value.getRemoteValue());
                    }
                }

                if(key.equals("identificationDocPhoto") && value.getRemoteValue() instanceof String){
                    docData.addProperty("identificationDocPhoto", FileUtils.convertFileToBase64WithPrefix((String)value.getRemoteValue()));
                }
            }


            json.add("identificationDoc", docData);
            data.add("privateLegalEntity", json);
        }
        else if(RoleEnum.RoleType.PUBLIC_LEGAL_ENTITY.name().equals(roleType)){
            JsonObject json = new JsonObject();

            for (Map.Entry<String, FormValue> entry : form.entrySet()) {
                String key = entry.getKey();
                FormValue value = entry.getValue();

                if ("integer".equals(value.getParseType())){
                    if (value.getRemoteValue() instanceof Integer) {
                        json.addProperty(key, (int) (value.getRemoteValue()));
                    }
                } else if ("boolean".equals(value.getParseType())){
                    if (value.getRemoteValue() instanceof Boolean) {
                        json.addProperty(key, (Boolean) (value.getRemoteValue()));
                    }
                } else {
                    System.out.println(key+" | "+value.getRemoteValue());
                    if (value.getRemoteValue() instanceof String) {
                        json.addProperty(key, (String) value.getRemoteValue());
                    }
                }

            }

            data.add("publicLegalEntity", json);
        }
        else if(RoleEnum.RoleType.INFORMAL_GROUP.name().equals(roleType)){
            JsonObject json = new JsonObject();
            JsonObject docData = new JsonObject();

            for (Map.Entry<String, FormValue> entry : form.entrySet()) {
                String key = entry.getKey();
                FormValue value = entry.getValue();

                if ("integer".equals(value.getParseType())){
                    if (value.getRemoteValue() instanceof Integer) {
                        json.addProperty(key, (int) (value.getRemoteValue()));
                    }
                } else if ("boolean".equals(value.getParseType())){
                    if (value.getRemoteValue() instanceof Boolean) {
                        json.addProperty(key, (Boolean) (value.getRemoteValue()));
                    }
                } else {
                    System.out.println(key+" | "+value.getRemoteValue());
                    if (value.getRemoteValue() instanceof String) {
                        json.addProperty(key, (String) value.getRemoteValue());
                    }
                }
                if (key.equals("identificationDocNumber")
                        || key.equals("identificationDocType") || key.equals("otherIdentificationDocType")
                        || key.equals("identificationDocPhotoContentType")){
                    if (value.getRemoteValue() instanceof String) {
                        docData.addProperty(key, (String) value.getRemoteValue());
                    }
                }

                if(key.equals("identificationDocPhoto") && value.getRemoteValue() instanceof String){
                    docData.addProperty("identificationDocPhoto", FileUtils.convertFileToBase64WithPrefix((String)value.getRemoteValue()));
                }
            }

            data.add("informalGroup", json);
        }

        if (role instanceof String)
            data.addProperty("role", (String) role);
        if (roleType instanceof String)
            data.addProperty("type", (String) roleType);

        data.add("fingerprintStores", fingerData(form));

        data.addProperty("synchroBatchNumber", synchroBatchNumber);
        data.addProperty("synchroPacketNumber", UUID.randomUUID().toString());

        return data;
    }

    private static JsonArray fingerData(Map<String, FormValue> form){

        JsonArray data = new JsonArray();

        JsonObject finger1 = new JsonObject();
        JsonObject finger2 = new JsonObject();
        JsonObject finger3 = new JsonObject();

        finger1.addProperty("fingerStr", FormDataUtils.getFormValueDisplay(form, "fingerFirstName"));
        finger1.addProperty("fingerprintImage", FileUtils.convertFileToBase64WithPrefix(FormDataUtils.getFormValueDisplay(form, "fingerFirstImage")));
        finger2.addProperty("fingerStr", FormDataUtils.getFormValueDisplay(form, "fingerSecondName"));
        finger2.addProperty("fingerprintImage", FormDataUtils.getFormValueDisplay(form, "fingerSecondImage"));
        finger3.addProperty("fingerStr", FormDataUtils.getFormValueDisplay(form, "fingerThirdName"));
        finger3.addProperty("fingerprintImage", FormDataUtils.getFormValueDisplay(form, "fingerThirdImage"));


        // TODO Convert to bitmap
//        finger1.addProperty("fingerprintImage", );
//        finger2.addProperty("fingerprintImage", );
//        finger3.addProperty("fingerprintImage", );

        data.add(finger1);
        data.add(finger2);
        data.add(finger3);

        return data;
    }

}
