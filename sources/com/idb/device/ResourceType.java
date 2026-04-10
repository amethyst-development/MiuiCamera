package com.idb.device;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class ResourceType {
    public static final String TYPE_P2PSTREAM = "P2pStream";

    public static final ArrayList<String> getResourceModels(String str) {
        str.getClass();
        if (!str.equals(TYPE_P2PSTREAM)) {
            return null;
        }
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add(EntityModel.MODEL_CAMERA_MIJIA_CAMERA_V3);
        arrayList.add(EntityModel.MODEL_CAMERA_CHUANGMI_CAMERA_IPC009);
        arrayList.add(EntityModel.MODEL_CAMERA_CHUANGMI_CAMERA_IPC019);
        arrayList.add(EntityModel.MODEL_CAMERA_CHUANGMI_CAMERA_IPC022);
        arrayList.add(EntityModel.MODEL_CAMERA_ISA_CAMERA_HLC6);
        return arrayList;
    }
}
