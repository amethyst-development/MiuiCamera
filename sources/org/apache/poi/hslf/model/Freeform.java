package org.apache.poi.hslf.model;

import com.google.common.primitives.UnsignedBytes;
import java.awt.geom.AffineTransform;
import java.awt.geom.GeneralPath;
import java.awt.geom.PathIterator;
import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;
import java.util.ArrayList;
import java.util.Arrays;
import org.apache.poi.ddf.EscherArrayProperty;
import org.apache.poi.ddf.EscherContainerRecord;
import org.apache.poi.ddf.EscherOptRecord;
import org.apache.poi.ddf.EscherProperties;
import org.apache.poi.ddf.EscherSimpleProperty;
import org.apache.poi.util.LittleEndian;

/* JADX INFO: loaded from: classes7.dex */
public final class Freeform extends AutoShape {
    public static final byte[] SEGMENTINFO_MOVETO = {0, 64};
    public static final byte[] SEGMENTINFO_LINETO = {0, -84};
    public static final byte[] SEGMENTINFO_ESCAPE = {1, 0};
    public static final byte[] SEGMENTINFO_ESCAPE2 = {1, 32};
    public static final byte[] SEGMENTINFO_CUBICTO = {0, -83};
    public static final byte[] SEGMENTINFO_CUBICTO2 = {0, -77};
    public static final byte[] SEGMENTINFO_CLOSE = {1, 96};
    public static final byte[] SEGMENTINFO_END = {0, UnsignedBytes.MAX_POWER_OF_TWO};

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Freeform(EscherContainerRecord escherContainerRecord, Shape shape) {
        super(escherContainerRecord, shape);
    }

    @Override // org.apache.poi.hslf.model.AutoShape, org.apache.poi.hslf.model.Shape
    public java.awt.Shape getOutline() {
        GeneralPath path = getPath();
        if (path == null) {
            return new GeneralPath();
        }
        Rectangle2D anchor2D = getAnchor2D();
        Rectangle2D bounds2D = path.getBounds2D();
        AffineTransform affineTransform = new AffineTransform();
        affineTransform.translate(anchor2D.getX(), anchor2D.getY());
        affineTransform.scale(anchor2D.getWidth() / bounds2D.getWidth(), anchor2D.getHeight() / bounds2D.getHeight());
        return affineTransform.createTransformedShape(path);
    }

    public GeneralPath getPath() {
        int i10;
        EscherOptRecord escherOptRecord = (EscherOptRecord) Shape.getEscherChild(this._escherContainer, -4085);
        escherOptRecord.addEscherProperty(new EscherSimpleProperty(EscherProperties.GEOMETRY__SHAPEPATH, 4));
        EscherArrayProperty escherArrayProperty = (EscherArrayProperty) Shape.getEscherProperty(escherOptRecord, 16709);
        if (escherArrayProperty == null) {
            escherArrayProperty = (EscherArrayProperty) Shape.getEscherProperty(escherOptRecord, 325);
        }
        EscherArrayProperty escherArrayProperty2 = (EscherArrayProperty) Shape.getEscherProperty(escherOptRecord, 16710);
        if (escherArrayProperty2 == null) {
            escherArrayProperty2 = (EscherArrayProperty) Shape.getEscherProperty(escherOptRecord, 326);
        }
        if (escherArrayProperty == null) {
            this.logger.log(5, "Freeform is missing GEOMETRY__VERTICES ");
            return null;
        }
        if (escherArrayProperty2 == null) {
            this.logger.log(5, "Freeform is missing GEOMETRY__SEGMENTINFO ");
            return null;
        }
        GeneralPath generalPath = new GeneralPath();
        int numberOfElementsInArray = escherArrayProperty.getNumberOfElementsInArray();
        int numberOfElementsInArray2 = escherArrayProperty2.getNumberOfElementsInArray();
        int i11 = 0;
        int i12 = 0;
        while (i11 < numberOfElementsInArray2 && i12 < numberOfElementsInArray) {
            byte[] element = escherArrayProperty2.getElement(i11);
            if (Arrays.equals(element, SEGMENTINFO_MOVETO)) {
                i10 = i12 + 1;
                byte[] element2 = escherArrayProperty.getElement(i12);
                generalPath.moveTo((LittleEndian.getShort(element2, 0) * 72.0f) / 576.0f, (LittleEndian.getShort(element2, 2) * 72.0f) / 576.0f);
            } else {
                if (Arrays.equals(element, SEGMENTINFO_CUBICTO) || Arrays.equals(element, SEGMENTINFO_CUBICTO2)) {
                    int i13 = i11 + 1;
                    byte[] element3 = escherArrayProperty.getElement(i12);
                    short s9 = LittleEndian.getShort(element3, 0);
                    short s10 = LittleEndian.getShort(element3, 2);
                    byte[] element4 = escherArrayProperty.getElement(i12 + 1);
                    short s11 = LittleEndian.getShort(element4, 0);
                    short s12 = LittleEndian.getShort(element4, 2);
                    int i14 = i12 + 3;
                    byte[] element5 = escherArrayProperty.getElement(i12 + 2);
                    generalPath.curveTo((s9 * 72.0f) / 576.0f, (s10 * 72.0f) / 576.0f, (s11 * 72.0f) / 576.0f, (s12 * 72.0f) / 576.0f, (LittleEndian.getShort(element5, 0) * 72.0f) / 576.0f, (LittleEndian.getShort(element5, 2) * 72.0f) / 576.0f);
                    i11 = i13;
                    i12 = i14;
                } else if (Arrays.equals(element, SEGMENTINFO_LINETO)) {
                    i11++;
                    byte[] element6 = escherArrayProperty2.getElement(i11);
                    if (Arrays.equals(element6, SEGMENTINFO_ESCAPE)) {
                        i10 = i12 + 1;
                        if (i10 < numberOfElementsInArray) {
                            byte[] element7 = escherArrayProperty.getElement(i12);
                            generalPath.lineTo((LittleEndian.getShort(element7, 0) * 72.0f) / 576.0f, (LittleEndian.getShort(element7, 2) * 72.0f) / 576.0f);
                        }
                    } else if (Arrays.equals(element6, SEGMENTINFO_CLOSE)) {
                        generalPath.closePath();
                    }
                }
                i11++;
            }
            i12 = i10;
            i11++;
        }
        return generalPath;
    }

    public void setPath(GeneralPath generalPath) {
        int i10;
        int i11;
        int i12 = 2;
        int i13 = 1;
        Rectangle2D bounds2D = generalPath.getBounds2D();
        PathIterator pathIterator = generalPath.getPathIterator(new AffineTransform());
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i14 = 0;
        int i15 = 0;
        while (true) {
            i10 = 4;
            if (pathIterator.isDone()) {
                break;
            }
            double[] dArr = new double[6];
            int iCurrentSegment = pathIterator.currentSegment(dArr);
            if (iCurrentSegment == 0) {
                i11 = i15;
                arrayList2.add(new Point2D.Double(dArr[i14], dArr[i13]));
                arrayList.add(SEGMENTINFO_MOVETO);
            } else if (iCurrentSegment == i13) {
                i11 = i15;
                arrayList2.add(new Point2D.Double(dArr[0], dArr[1]));
                arrayList.add(SEGMENTINFO_LINETO);
                arrayList.add(SEGMENTINFO_ESCAPE);
            } else if (iCurrentSegment == i12) {
                i11 = i15;
                this.logger.log(5, "SEG_QUADTO is not supported");
            } else if (iCurrentSegment == 3) {
                i11 = i15;
                arrayList2.add(new Point2D.Double(dArr[i14], dArr[i13]));
                arrayList2.add(new Point2D.Double(dArr[i12], dArr[3]));
                arrayList2.add(new Point2D.Double(dArr[4], dArr[5]));
                arrayList.add(SEGMENTINFO_CUBICTO);
                arrayList.add(SEGMENTINFO_ESCAPE2);
            } else if (iCurrentSegment != 4) {
                i11 = i15;
            } else {
                arrayList2.add(arrayList2.get(i14));
                byte[] bArr = SEGMENTINFO_LINETO;
                arrayList.add(bArr);
                arrayList.add(SEGMENTINFO_ESCAPE);
                arrayList.add(bArr);
                arrayList.add(SEGMENTINFO_CLOSE);
                i11 = i13;
            }
            pathIterator.next();
            i15 = i11;
            i12 = 2;
            i13 = 1;
            i14 = 0;
        }
        if (i15 == 0) {
            arrayList.add(SEGMENTINFO_LINETO);
        }
        arrayList.add(new byte[]{0, UnsignedBytes.MAX_POWER_OF_TWO});
        EscherOptRecord escherOptRecord = (EscherOptRecord) Shape.getEscherChild(this._escherContainer, -4085);
        escherOptRecord.addEscherProperty(new EscherSimpleProperty(EscherProperties.GEOMETRY__SHAPEPATH, 4));
        EscherArrayProperty escherArrayProperty = new EscherArrayProperty((short) 16709, false, null);
        escherArrayProperty.setNumberOfElementsInArray(arrayList2.size());
        escherArrayProperty.setNumberOfElementsInMemory(arrayList2.size());
        escherArrayProperty.setSizeOfElements(65520);
        int i16 = 0;
        while (i16 < arrayList2.size()) {
            Point2D.Double r92 = (Point2D.Double) arrayList2.get(i16);
            byte[] bArr2 = new byte[i10];
            LittleEndian.putShort(bArr2, 0, (short) (((r92.getX() - bounds2D.getX()) * 576.0d) / 72.0d));
            LittleEndian.putShort(bArr2, 2, (short) (((r92.getY() - bounds2D.getY()) * 576.0d) / 72.0d));
            escherArrayProperty.setElement(i16, bArr2);
            i16++;
            i10 = 4;
        }
        escherOptRecord.addEscherProperty(escherArrayProperty);
        EscherArrayProperty escherArrayProperty2 = new EscherArrayProperty((short) 16710, false, null);
        escherArrayProperty2.setNumberOfElementsInArray(arrayList.size());
        escherArrayProperty2.setNumberOfElementsInMemory(arrayList.size());
        escherArrayProperty2.setSizeOfElements(2);
        for (int i17 = 0; i17 < arrayList.size(); i17++) {
            escherArrayProperty2.setElement(i17, (byte[]) arrayList.get(i17));
        }
        escherOptRecord.addEscherProperty(escherArrayProperty2);
        escherOptRecord.addEscherProperty(new EscherSimpleProperty(EscherProperties.GEOMETRY__RIGHT, (int) ((bounds2D.getWidth() * 576.0d) / 72.0d)));
        escherOptRecord.addEscherProperty(new EscherSimpleProperty(EscherProperties.GEOMETRY__BOTTOM, (int) ((bounds2D.getHeight() * 576.0d) / 72.0d)));
        escherOptRecord.sortProperties();
        setAnchor(bounds2D);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public Freeform(Shape shape) {
        super((EscherContainerRecord) null, shape);
        this._escherContainer = createSpContainer(0, shape instanceof ShapeGroup);
    }

    public Freeform() {
        this(null);
    }
}
