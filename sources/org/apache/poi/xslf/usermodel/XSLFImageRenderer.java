package org.apache.poi.xslf.usermodel;

import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.io.IOException;
import javax.imageio.ImageIO;
import org.apache.poi.openxml4j.opc.PackagePart;

/* JADX INFO: loaded from: classes7.dex */
public class XSLFImageRenderer {
    public boolean drawImage(Graphics2D graphics2D, XSLFPictureData xSLFPictureData, Rectangle2D rectangle2D) {
        try {
            BufferedImage bufferedImage = ImageIO.read(xSLFPictureData.getPackagePart().getInputStream());
            graphics2D.drawRenderedImage(bufferedImage, new AffineTransform(rectangle2D.getWidth() / ((double) bufferedImage.getWidth()), 0.0d, 0.0d, rectangle2D.getHeight() / ((double) bufferedImage.getHeight()), rectangle2D.getX(), rectangle2D.getY()));
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public BufferedImage readImage(PackagePart packagePart) throws IOException {
        return ImageIO.read(packagePart.getInputStream());
    }
}
