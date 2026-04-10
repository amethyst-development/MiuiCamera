package org.apache.poi.xslf.usermodel;

import com.xiaomi.camera.cloudfilter.entity.CloudFilterItem;
import com.xiaomi.onetrack.b.e;
import java.awt.geom.AffineTransform;
import java.awt.geom.GeneralPath;
import java.awt.geom.PathIterator;
import java.awt.geom.Rectangle2D;
import org.apache.poi.util.Units;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTAdjPoint2D;
import org.openxmlformats.schemas.drawingml.x2006.main.CTCustomGeometry2D;
import org.openxmlformats.schemas.drawingml.x2006.main.CTGeomRect;
import org.openxmlformats.schemas.drawingml.x2006.main.CTNonVisualDrawingProps;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPath2D;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPath2DClose;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPath2DCubicBezierTo;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPath2DLineTo;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPath2DMoveTo;
import org.openxmlformats.schemas.presentationml.x2006.main.CTShape;
import org.openxmlformats.schemas.presentationml.x2006.main.CTShapeNonVisual;

/* JADX INFO: loaded from: classes7.dex */
public class XSLFFreeformShape extends XSLFAutoShape {
    public XSLFFreeformShape(CTShape cTShape, XSLFSheet xSLFSheet) {
        super(cTShape, xSLFSheet);
    }

    public static CTShape prototype(int i10) {
        CTShape cTShapeNewInstance = CTShape.Factory.newInstance();
        CTShapeNonVisual cTShapeNonVisualAddNewNvSpPr = cTShapeNewInstance.addNewNvSpPr();
        CTNonVisualDrawingProps cTNonVisualDrawingPropsAddNewCNvPr = cTShapeNonVisualAddNewNvSpPr.addNewCNvPr();
        cTNonVisualDrawingPropsAddNewCNvPr.setName("Freeform " + i10);
        cTNonVisualDrawingPropsAddNewCNvPr.setId((long) (i10 + 1));
        cTShapeNonVisualAddNewNvSpPr.addNewCNvSpPr();
        cTShapeNonVisualAddNewNvSpPr.addNewNvPr();
        CTCustomGeometry2D cTCustomGeometry2DAddNewCustGeom = cTShapeNewInstance.addNewSpPr().addNewCustGeom();
        cTCustomGeometry2DAddNewCustGeom.addNewAvLst();
        cTCustomGeometry2DAddNewCustGeom.addNewGdLst();
        cTCustomGeometry2DAddNewCustGeom.addNewAhLst();
        cTCustomGeometry2DAddNewCustGeom.addNewCxnLst();
        CTGeomRect cTGeomRectAddNewRect = cTCustomGeometry2DAddNewCustGeom.addNewRect();
        cTGeomRectAddNewRect.setR("r");
        cTGeomRectAddNewRect.setB("b");
        cTGeomRectAddNewRect.setT("t");
        cTGeomRectAddNewRect.setL(e.f19985a);
        cTCustomGeometry2DAddNewCustGeom.addNewPathLst();
        return cTShapeNewInstance;
    }

    public GeneralPath getPath() {
        int i10;
        GeneralPath generalPath;
        int i11;
        GeneralPath generalPath2 = new GeneralPath();
        Rectangle2D anchor = getAnchor();
        for (CTPath2D cTPath2D : getSpPr().getCustGeom().getPathLst().getPathList()) {
            double width = anchor.getWidth() / Units.toPoints(cTPath2D.getW());
            double height = anchor.getHeight() / Units.toPoints(cTPath2D.getH());
            XmlObject[] xmlObjectArrSelectPath = cTPath2D.selectPath(CloudFilterItem.FILTER_TYPE_ALL);
            int length = xmlObjectArrSelectPath.length;
            int i12 = 0;
            int i13 = 0;
            while (i13 < length) {
                XmlObject xmlObject = xmlObjectArrSelectPath[i13];
                if (xmlObject instanceof CTPath2DMoveTo) {
                    CTAdjPoint2D pt = ((CTPath2DMoveTo) xmlObject).getPt();
                    generalPath2.moveTo((float) (Units.toPoints(((Long) pt.getX()).longValue()) * width), (float) (Units.toPoints(((Long) pt.getY()).longValue()) * height));
                } else if (xmlObject instanceof CTPath2DLineTo) {
                    CTAdjPoint2D pt2 = ((CTPath2DLineTo) xmlObject).getPt();
                    generalPath2.lineTo((float) Units.toPoints(((Long) pt2.getX()).longValue()), (float) Units.toPoints(((Long) pt2.getY()).longValue()));
                } else {
                    if (xmlObject instanceof CTPath2DCubicBezierTo) {
                        CTPath2DCubicBezierTo cTPath2DCubicBezierTo = (CTPath2DCubicBezierTo) xmlObject;
                        CTAdjPoint2D ptArray = cTPath2DCubicBezierTo.getPtArray(i12);
                        CTAdjPoint2D ptArray2 = cTPath2DCubicBezierTo.getPtArray(1);
                        CTAdjPoint2D ptArray3 = cTPath2DCubicBezierTo.getPtArray(2);
                        generalPath = generalPath2;
                        i11 = i13;
                        i10 = 0;
                        generalPath.curveTo((float) (Units.toPoints(((Long) ptArray.getX()).longValue()) * width), (float) (Units.toPoints(((Long) ptArray.getY()).longValue()) * height), (float) (Units.toPoints(((Long) ptArray2.getX()).longValue()) * width), (float) (Units.toPoints(((Long) ptArray2.getY()).longValue()) * height), (float) (Units.toPoints(((Long) ptArray3.getX()).longValue()) * width), (float) (Units.toPoints(((Long) ptArray3.getY()).longValue()) * height));
                    } else {
                        i10 = i12;
                        generalPath = generalPath2;
                        i11 = i13;
                        if (xmlObject instanceof CTPath2DClose) {
                            generalPath.closePath();
                        }
                    }
                    i13 = i11 + 1;
                    i12 = i10;
                    generalPath2 = generalPath;
                }
                i10 = i12;
                generalPath = generalPath2;
                i11 = i13;
                i13 = i11 + 1;
                i12 = i10;
                generalPath2 = generalPath;
            }
        }
        AffineTransform affineTransform = new AffineTransform();
        affineTransform.translate(anchor.getX(), anchor.getY());
        return new GeneralPath(affineTransform.createTransformedShape(generalPath2));
    }

    public int setPath(GeneralPath generalPath) {
        CTPath2D cTPath2DNewInstance = CTPath2D.Factory.newInstance();
        Rectangle2D bounds2D = generalPath.getBounds2D();
        int emu = Units.toEMU(bounds2D.getX());
        int emu2 = Units.toEMU(bounds2D.getY());
        PathIterator pathIterator = generalPath.getPathIterator(new AffineTransform());
        cTPath2DNewInstance.setH(Units.toEMU(bounds2D.getHeight()));
        cTPath2DNewInstance.setW(Units.toEMU(bounds2D.getWidth()));
        int i10 = 0;
        while (!pathIterator.isDone()) {
            double[] dArr = new double[6];
            int iCurrentSegment = pathIterator.currentSegment(dArr);
            if (iCurrentSegment == 0) {
                CTAdjPoint2D cTAdjPoint2DAddNewPt = cTPath2DNewInstance.addNewMoveTo().addNewPt();
                cTAdjPoint2DAddNewPt.setX(Integer.valueOf(Units.toEMU(dArr[0]) - emu));
                cTAdjPoint2DAddNewPt.setY(Integer.valueOf(Units.toEMU(dArr[1]) - emu2));
            } else if (iCurrentSegment != 1) {
                if (iCurrentSegment == 3) {
                    CTPath2DCubicBezierTo cTPath2DCubicBezierToAddNewCubicBezTo = cTPath2DNewInstance.addNewCubicBezTo();
                    CTAdjPoint2D cTAdjPoint2DAddNewPt2 = cTPath2DCubicBezierToAddNewCubicBezTo.addNewPt();
                    cTAdjPoint2DAddNewPt2.setX(Integer.valueOf(Units.toEMU(dArr[0]) - emu));
                    cTAdjPoint2DAddNewPt2.setY(Integer.valueOf(Units.toEMU(dArr[1]) - emu2));
                    CTAdjPoint2D cTAdjPoint2DAddNewPt3 = cTPath2DCubicBezierToAddNewCubicBezTo.addNewPt();
                    cTAdjPoint2DAddNewPt3.setX(Integer.valueOf(Units.toEMU(dArr[2]) - emu));
                    cTAdjPoint2DAddNewPt3.setY(Integer.valueOf(Units.toEMU(dArr[3]) - emu2));
                    CTAdjPoint2D cTAdjPoint2DAddNewPt4 = cTPath2DCubicBezierToAddNewCubicBezTo.addNewPt();
                    cTAdjPoint2DAddNewPt4.setX(Integer.valueOf(Units.toEMU(dArr[4]) - emu));
                    cTAdjPoint2DAddNewPt4.setY(Integer.valueOf(Units.toEMU(dArr[5]) - emu2));
                    i10 += 3;
                } else if (iCurrentSegment == 4) {
                    i10++;
                    cTPath2DNewInstance.addNewClose();
                }
                pathIterator.next();
            } else {
                CTAdjPoint2D cTAdjPoint2DAddNewPt5 = cTPath2DNewInstance.addNewLnTo().addNewPt();
                cTAdjPoint2DAddNewPt5.setX(Integer.valueOf(Units.toEMU(dArr[0]) - emu));
                cTAdjPoint2DAddNewPt5.setY(Integer.valueOf(Units.toEMU(dArr[1]) - emu2));
            }
            i10++;
            pathIterator.next();
        }
        getSpPr().getCustGeom().getPathLst().setPathArray(new CTPath2D[]{cTPath2DNewInstance});
        setAnchor(bounds2D);
        return i10;
    }
}
