package org.apache.poi.xslf.usermodel;

/* JADX INFO: loaded from: classes7.dex */
public interface XSLFShapeContainer extends Iterable<XSLFShape> {
    void clear();

    XSLFAutoShape createAutoShape();

    XSLFConnectorShape createConnector();

    XSLFFreeformShape createFreeform();

    XSLFGroupShape createGroup();

    XSLFPictureShape createPicture(int i10);

    XSLFTextBox createTextBox();

    XSLFShape[] getShapes();

    boolean removeShape(XSLFShape xSLFShape);
}
