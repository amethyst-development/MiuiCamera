package com.camera.heif.meta;

import com.camera.heif.HeifMetadata;

/* JADX INFO: loaded from: classes2.dex */
public class XmpHeifMetaData extends HeifMetadata {
    public static String ContentType = "application/rdf+xml";
    public static String MetaDataType = "mime";

    public XmpHeifMetaData() {
        super(MetaDataType, ContentType);
    }
}
