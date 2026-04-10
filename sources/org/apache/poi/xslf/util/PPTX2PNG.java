package org.apache.poi.xslf.util;

import A.C0542c0;
import A.W;
import com.faceunity.toolbox.media.FUMediaConstants;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.FileOutputStream;
import java.io.PrintStream;
import javax.imageio.ImageIO;
import org.apache.poi.openxml4j.opc.ContentTypes;
import org.apache.poi.openxml4j.opc.OPCPackage;
import org.apache.poi.xslf.usermodel.XMLSlideShow;
import org.apache.poi.xslf.usermodel.XSLFSlide;

/* JADX INFO: loaded from: classes7.dex */
public class PPTX2PNG {
    public static void main(String[] strArr) throws Exception {
        int i10;
        int i11;
        if (strArr.length == 0) {
            usage();
            return;
        }
        int i12 = -1;
        int i13 = 0;
        float f10 = 1.0f;
        String str = null;
        int i14 = -1;
        int i15 = 0;
        while (i15 < strArr.length) {
            if (!strArr[i15].startsWith("-")) {
                str = strArr[i15];
            } else if ("-scale".equals(strArr[i15])) {
                i15++;
                f10 = Float.parseFloat(strArr[i15]);
            } else if ("-slide".equals(strArr[i15])) {
                i15++;
                i14 = Integer.parseInt(strArr[i15]);
            }
            i15++;
        }
        if (str == null) {
            usage();
            return;
        }
        System.out.println("Processing ".concat(str));
        XMLSlideShow xMLSlideShow = new XMLSlideShow(OPCPackage.open(str));
        Dimension pageSize = xMLSlideShow.getPageSize();
        int i16 = (int) (pageSize.width * f10);
        int i17 = (int) (pageSize.height * f10);
        XSLFSlide[] slides = xMLSlideShow.getSlides();
        int i18 = 0;
        while (i18 < slides.length) {
            if (i14 == i12 || i14 == i18 + 1) {
                String title = slides[i18].getTitle();
                PrintStream printStream = System.out;
                StringBuilder sb2 = new StringBuilder("Rendering slide ");
                int i19 = i18 + 1;
                sb2.append(i19);
                sb2.append(title == null ? "" : ": ".concat(title));
                printStream.println(sb2.toString());
                BufferedImage bufferedImage = new BufferedImage(i16, i17, 1);
                Graphics2D graphics2DCreateGraphics = bufferedImage.createGraphics();
                graphics2DCreateGraphics.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                graphics2DCreateGraphics.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                graphics2DCreateGraphics.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
                graphics2DCreateGraphics.setRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS, RenderingHints.VALUE_FRACTIONALMETRICS_ON);
                graphics2DCreateGraphics.setColor(Color.white);
                graphics2DCreateGraphics.clearRect(i13, i13, i16, i17);
                double d = f10;
                graphics2DCreateGraphics.scale(d, d);
                slides[i18].draw(graphics2DCreateGraphics);
                int iLastIndexOf = str.lastIndexOf(".");
                StringBuilder sb3 = new StringBuilder();
                i10 = -1;
                if (iLastIndexOf == -1) {
                    iLastIndexOf = str.length();
                }
                i11 = 0;
                sb3.append(str.substring(0, iLastIndexOf));
                sb3.append("-");
                FileOutputStream fileOutputStream = new FileOutputStream(C0542c0.k(sb3, FUMediaConstants.IMAGE_FORMAT_PNG, i19));
                ImageIO.write(bufferedImage, ContentTypes.EXTENSION_PNG, fileOutputStream);
                fileOutputStream.close();
            } else {
                i10 = i12;
                i11 = i13;
            }
            i18++;
            i12 = i10;
            i13 = i11;
        }
        System.out.println("Done");
    }

    public static void usage() {
        W.j(System.out, "Usage: PPTX2PNG [options] <pptx file>", "Options:", "    -scale <float>   scale factor", "    -slide <integer> 1-based index of a slide to render");
    }
}
