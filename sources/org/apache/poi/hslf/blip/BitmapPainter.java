package org.apache.poi.hslf.blip;

import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.awt.image.ImageObserver;
import java.io.ByteArrayInputStream;
import javax.imageio.ImageIO;
import org.apache.poi.hslf.model.Picture;
import org.apache.poi.hslf.usermodel.PictureData;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.util.POILogger;

/* JADX INFO: loaded from: classes7.dex */
public final class BitmapPainter implements ImagePainter {
    protected POILogger logger = POILogFactory.getLogger(BitmapPainter.class);

    @Override // org.apache.poi.hslf.blip.ImagePainter
    public void paint(Graphics2D graphics2D, PictureData pictureData, Picture picture) {
        try {
            BufferedImage bufferedImage = ImageIO.read(new ByteArrayInputStream(pictureData.getData()));
            Rectangle bounds = picture.getLogicalAnchor2D().getBounds();
            graphics2D.drawImage(bufferedImage, bounds.x, bounds.y, bounds.width, bounds.height, (ImageObserver) null);
        } catch (Exception unused) {
            this.logger.log(5, "ImageIO failed to create image. image.type: " + pictureData.getType());
        }
    }
}
