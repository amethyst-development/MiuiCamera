package org.apache.poi.hslf.model;

import java.awt.Dimension;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.ImageObserver;
import java.io.ByteArrayInputStream;
import javax.imageio.ImageIO;
import org.apache.poi.ddf.EscherContainerRecord;
import org.apache.poi.hslf.blip.Bitmap;
import org.apache.poi.hslf.usermodel.PictureData;

/* JADX INFO: loaded from: classes7.dex */
public final class Background extends Shape {
    public Background(EscherContainerRecord escherContainerRecord, Shape shape) {
        super(escherContainerRecord, shape);
    }

    @Override // org.apache.poi.hslf.model.Shape
    public EscherContainerRecord createSpContainer(boolean z4) {
        return null;
    }

    @Override // org.apache.poi.hslf.model.Shape
    public void draw(Graphics2D graphics2D) {
        Fill fill = getFill();
        Dimension pageSize = getSheet().getSlideShow().getPageSize();
        Rectangle rectangle = new Rectangle(0, 0, pageSize.width, pageSize.height);
        int fillType = fill.getFillType();
        if (fillType == 0) {
            graphics2D.setPaint(fill.getForegroundColor());
            graphics2D.fill(rectangle);
            return;
        }
        if (fillType != 3) {
            this.logger.log(5, "unsuported fill type: " + fill.getFillType());
            return;
        }
        PictureData pictureData = fill.getPictureData();
        if (pictureData instanceof Bitmap) {
            try {
                graphics2D.drawImage(ImageIO.read(new ByteArrayInputStream(pictureData.getData())).getScaledInstance(rectangle.width, rectangle.height, 4), rectangle.x, rectangle.y, (ImageObserver) null);
            } catch (Exception unused) {
                this.logger.log(5, "ImageIO failed to create image. image.type: " + pictureData.getType());
            }
        }
    }
}
