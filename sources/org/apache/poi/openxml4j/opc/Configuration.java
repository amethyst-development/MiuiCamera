package org.apache.poi.openxml4j.opc;

import A.C0644w3;
import java.io.File;

/* JADX INFO: loaded from: classes7.dex */
public final class Configuration {
    private static String pathForXmlSchema;

    static {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(System.getProperty("user.dir"));
        String str = File.separator;
        pathForXmlSchema = C0644w3.l(sb2, str, "src", str, "schemas");
    }

    public static String getPathForXmlSchema() {
        return pathForXmlSchema;
    }

    public static void setPathForXmlSchema(String str) {
        pathForXmlSchema = str;
    }
}
