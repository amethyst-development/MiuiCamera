package com.camera.heif.meta;

import com.camera.heif.HeifMetadata;

/* JADX INFO: loaded from: classes2.dex */
public class ExifHeifMetaData extends HeifMetadata {
    public static String ContentType = null;
    public static String MetaDataType = "Exif";

    public ExifHeifMetaData() {
        super(MetaDataType, ContentType);
    }
}
