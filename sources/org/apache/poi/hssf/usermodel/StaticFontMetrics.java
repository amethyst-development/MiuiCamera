package org.apache.poi.hssf.usermodel;

import A.B2;
import androidx.concurrent.futures.a;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.awt.Font;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

/* JADX INFO: loaded from: classes7.dex */
final class StaticFontMetrics {
    private static Map<String, FontDetails> fontDetailsMap = new HashMap();
    private static Properties fontMetricsProps;

    public static FontDetails getFontDetails(Font font) {
        String property;
        InputStream resourceAsStream;
        if (fontMetricsProps == null) {
            InputStream inputStream = null;
            try {
                try {
                    fontMetricsProps = new Properties();
                    try {
                        property = System.getProperty("font.metrics.filename");
                    } catch (SecurityException unused) {
                        property = null;
                    }
                    if (property != null) {
                        File file = new File(property);
                        if (!file.exists()) {
                            throw new FileNotFoundException("font_metrics.properties not found at path " + file.getAbsolutePath());
                        }
                        resourceAsStream = new FileInputStream(file);
                    } else {
                        resourceAsStream = FontDetails.class.getResourceAsStream("/font_metrics.properties");
                        if (resourceAsStream == null) {
                            throw new FileNotFoundException("font_metrics.properties not found in classpath");
                        }
                    }
                    fontMetricsProps.load(resourceAsStream);
                    try {
                        resourceAsStream.close();
                    } catch (IOException unused2) {
                    }
                } catch (IOException e) {
                    throw new RuntimeException("Could not load font metrics: " + e.getMessage());
                }
            } catch (Throwable th2) {
                if (0 != 0) {
                    try {
                        inputStream.close();
                    } catch (IOException unused3) {
                    }
                }
                throw th2;
            }
        }
        String name = font.getName();
        String strG = font.isPlain() ? "plain" : "";
        if (font.isBold()) {
            strG = a.g(strG, TtmlNode.BOLD);
        }
        if (font.isItalic()) {
            strG = a.g(strG, TtmlNode.ITALIC);
        }
        if (fontMetricsProps.get(FontDetails.buildFontHeightProperty(name)) == null) {
            if (fontMetricsProps.get(FontDetails.buildFontHeightProperty(name + "." + strG)) != null) {
                name = B2.g(name, ".", strG);
            }
        }
        if (fontDetailsMap.get(name) != null) {
            return fontDetailsMap.get(name);
        }
        FontDetails fontDetailsCreate = FontDetails.create(name, fontMetricsProps);
        fontDetailsMap.put(name, fontDetailsCreate);
        return fontDetailsCreate;
    }
}
