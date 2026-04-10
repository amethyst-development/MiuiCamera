package org.apache.poi.hslf.blip;

import java.awt.Graphics2D;
import org.apache.poi.hslf.model.Picture;
import org.apache.poi.hslf.usermodel.PictureData;

/* JADX INFO: loaded from: classes7.dex */
public interface ImagePainter {
    void paint(Graphics2D graphics2D, PictureData pictureData, Picture picture);
}
