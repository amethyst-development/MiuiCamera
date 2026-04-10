package org.apache.poi.util;

import A.Q;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.GraphicsEnvironment;
import java.awt.Toolkit;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

/* JADX INFO: loaded from: classes7.dex */
public class FontMetricsDumper {
    public static void main(String[] strArr) throws IOException {
        Properties properties = new Properties();
        for (Font font : GraphicsEnvironment.getLocalGraphicsEnvironment().getAllFonts()) {
            String fontName = font.getFontName();
            FontMetrics fontMetrics = Toolkit.getDefaultToolkit().getFontMetrics(new Font(fontName, 1, 10));
            properties.setProperty(Q.e("font.", fontName, ".height"), fontMetrics.getHeight() + "");
            StringBuffer stringBuffer = new StringBuffer();
            for (char c6 = 'a'; c6 <= 'z'; c6 = (char) (c6 + 1)) {
                stringBuffer.append(c6 + ", ");
            }
            for (char c10 = 'A'; c10 <= 'Z'; c10 = (char) (c10 + 1)) {
                stringBuffer.append(c10 + ", ");
            }
            for (char c11 = '0'; c11 <= '9'; c11 = (char) (c11 + 1)) {
                stringBuffer.append(c11 + ", ");
            }
            StringBuffer stringBuffer2 = new StringBuffer();
            for (char c12 = 'a'; c12 <= 'z'; c12 = (char) (c12 + 1)) {
                stringBuffer2.append(fontMetrics.getWidths()[c12] + ", ");
            }
            for (char c13 = 'A'; c13 <= 'Z'; c13 = (char) (c13 + 1)) {
                stringBuffer2.append(fontMetrics.getWidths()[c13] + ", ");
            }
            for (char c14 = '0'; c14 <= '9'; c14 = (char) (c14 + 1)) {
                stringBuffer2.append(fontMetrics.getWidths()[c14] + ", ");
            }
            properties.setProperty(Q.e("font.", fontName, ".characters"), stringBuffer.toString());
            properties.setProperty("font." + fontName + ".widths", stringBuffer2.toString());
        }
        FileOutputStream fileOutputStream = new FileOutputStream("font_metrics.properties");
        try {
            properties.store(fileOutputStream, "Font Metrics");
        } finally {
            fileOutputStream.close();
        }
    }
}
