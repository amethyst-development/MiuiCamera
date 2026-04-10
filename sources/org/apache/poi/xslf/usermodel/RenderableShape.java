package org.apache.poi.xslf.usermodel;

import com.xiaomi.camera.cloudfilter.entity.CloudFilterItem;
import java.awt.AlphaComposite;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Paint;
import java.awt.Stroke;
import java.awt.TexturePaint;
import java.awt.geom.AffineTransform;
import java.awt.geom.GeneralPath;
import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import org.apache.poi.openxml4j.opc.PackagePart;
import org.apache.poi.openxml4j.opc.PackageRelationship;
import org.apache.poi.util.Internal;
import org.apache.poi.xslf.model.PropertyFetcher;
import org.apache.poi.xslf.model.geom.Context;
import org.apache.poi.xslf.model.geom.CustomGeometry;
import org.apache.poi.xslf.model.geom.Guide;
import org.apache.poi.xslf.model.geom.IAdjustableShape;
import org.apache.poi.xslf.model.geom.Outline;
import org.apache.poi.xslf.model.geom.Path;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTBlip;
import org.openxmlformats.schemas.drawingml.x2006.main.CTBlipFillProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTGeomGuide;
import org.openxmlformats.schemas.drawingml.x2006.main.CTGradientFillProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTGradientStop;
import org.openxmlformats.schemas.drawingml.x2006.main.CTLineProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPresetGeometry2D;
import org.openxmlformats.schemas.drawingml.x2006.main.CTSchemeColor;
import org.openxmlformats.schemas.drawingml.x2006.main.CTShapeProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTShapeStyle;
import org.openxmlformats.schemas.drawingml.x2006.main.CTStyleMatrixReference;

/* JADX INFO: loaded from: classes7.dex */
@Internal
class RenderableShape {
    public static final Color NO_PAINT = new Color(255, 255, 255, 0);
    private XSLFSimpleShape _shape;

    /* JADX INFO: renamed from: org.apache.poi.xslf.usermodel.RenderableShape$1, reason: invalid class name */
    public class AnonymousClass1 implements Comparator<CTGradientStop> {
        public AnonymousClass1() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Method merged with bridge method: compare(Ljava/lang/Object;Ljava/lang/Object;)I */
        @Override // java.util.Comparator
        public int compare(CTGradientStop cTGradientStop, CTGradientStop cTGradientStop2) {
            return Integer.valueOf(cTGradientStop.getPos()).compareTo(Integer.valueOf(cTGradientStop2.getPos()));
        }
    }

    /* JADX INFO: renamed from: org.apache.poi.xslf.usermodel.RenderableShape$3, reason: invalid class name */
    public static class AnonymousClass3 implements Comparator<CTGradientStop> {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Method merged with bridge method: compare(Ljava/lang/Object;Ljava/lang/Object;)I */
        @Override // java.util.Comparator
        public int compare(CTGradientStop cTGradientStop, CTGradientStop cTGradientStop2) {
            return Integer.valueOf(cTGradientStop.getPos()).compareTo(Integer.valueOf(cTGradientStop2.getPos()));
        }
    }

    /* JADX INFO: renamed from: org.apache.poi.xslf.usermodel.RenderableShape$7, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass7 {
        static final /* synthetic */ int[] $SwitchMap$org$apache$poi$xslf$usermodel$LineCap;
        static final /* synthetic */ int[] $SwitchMap$org$apache$poi$xslf$usermodel$LineDash;

        static {
            int[] iArr = new int[LineCap.values().length];
            $SwitchMap$org$apache$poi$xslf$usermodel$LineCap = iArr;
            try {
                iArr[LineCap.ROUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$apache$poi$xslf$usermodel$LineCap[LineCap.SQUARE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[LineDash.values().length];
            $SwitchMap$org$apache$poi$xslf$usermodel$LineDash = iArr2;
            try {
                iArr2[LineDash.SYS_DOT.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$org$apache$poi$xslf$usermodel$LineDash[LineDash.SYS_DASH.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$org$apache$poi$xslf$usermodel$LineDash[LineDash.DASH.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$org$apache$poi$xslf$usermodel$LineDash[LineDash.DASH_DOT.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$org$apache$poi$xslf$usermodel$LineDash[LineDash.LG_DASH.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$org$apache$poi$xslf$usermodel$LineDash[LineDash.LG_DASH_DOT.ordinal()] = 6;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$org$apache$poi$xslf$usermodel$LineDash[LineDash.LG_DASH_DOT_DOT.ordinal()] = 7;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public RenderableShape(XSLFSimpleShape xSLFSimpleShape) {
        this._shape = xSLFSimpleShape;
    }

    private Collection<Outline> computeOutlines(Graphics2D graphics2D) {
        ArrayList arrayList = new ArrayList();
        CustomGeometry geometry = this._shape.getGeometry();
        if (geometry == null) {
            return arrayList;
        }
        Rectangle2D anchor = getAnchor(graphics2D);
        for (Path path : geometry) {
            GeneralPath path2 = path.getPath(new Context(geometry, new Rectangle2D.Double(0.0d, 0.0d, path.getW() == -1 ? anchor.getWidth() * 12700.0d : path.getW(), path.getH() == -1 ? anchor.getHeight() * 12700.0d : path.getH()), new IAdjustableShape() { // from class: org.apache.poi.xslf.usermodel.RenderableShape.6
                @Override // org.apache.poi.xslf.model.geom.IAdjustableShape
                public Guide getAdjustValue(String str) {
                    CTPresetGeometry2D prstGeom = RenderableShape.this._shape.getSpPr().getPrstGeom();
                    if (!prstGeom.isSetAvLst()) {
                        return null;
                    }
                    for (CTGeomGuide cTGeomGuide : prstGeom.getAvLst().getGdList()) {
                        if (cTGeomGuide.getName().equals(str)) {
                            return new Guide(cTGeomGuide);
                        }
                    }
                    return null;
                }
            }));
            AffineTransform affineTransform = new AffineTransform();
            affineTransform.translate(anchor.getX(), anchor.getY());
            affineTransform.scale(path.getW() != -1 ? anchor.getWidth() / path.getW() : 7.874015748031496E-5d, path.getH() != -1 ? anchor.getHeight() / path.getH() : 7.874015748031496E-5d);
            arrayList.add(new Outline(affineTransform.createTransformedShape(path2), path));
        }
        return arrayList;
    }

    private Paint createLinearGradientPaint(Graphics2D graphics2D, CTGradientFillProperties cTGradientFillProperties, Rectangle2D rectangle2D, XSLFTheme xSLFTheme, CTSchemeColor cTSchemeColor) {
        throw null;
    }

    private static Paint createRadialGradientPaint(CTGradientFillProperties cTGradientFillProperties, Rectangle2D rectangle2D, XSLFTheme xSLFTheme, CTSchemeColor cTSchemeColor) {
        throw null;
    }

    private Paint createTexturePaint(CTBlipFillProperties cTBlipFillProperties, Graphics2D graphics2D, PackagePart packagePart) {
        CTBlip blip = cTBlipFillProperties.getBlip();
        PackageRelationship relationship = packagePart.getRelationship(blip.getEmbed());
        if (relationship == null) {
            return null;
        }
        XSLFImageRenderer xSLFImageRenderer = graphics2D != null ? (XSLFImageRenderer) graphics2D.getRenderingHint(XSLFRenderingHint.IMAGE_RENDERER) : null;
        if (xSLFImageRenderer == null) {
            xSLFImageRenderer = new XSLFImageRenderer();
        }
        try {
            BufferedImage image = xSLFImageRenderer.readImage(packagePart.getRelatedPart(relationship));
            if (blip.sizeOfAlphaModFixArray() > 0) {
                AlphaComposite alphaComposite = AlphaComposite.getInstance(3, blip.getAlphaModFixArray(0).getAmt() / 100000.0f);
                if (graphics2D != null) {
                    graphics2D.setComposite(alphaComposite);
                }
            }
            if (image != null) {
                return new TexturePaint(image, new Rectangle2D.Double(0.0d, 0.0d, image.getWidth(), image.getHeight()));
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private static float[] getDashPattern(LineDash lineDash, float f10) {
        switch (AnonymousClass7.$SwitchMap$org$apache$poi$xslf$usermodel$LineDash[lineDash.ordinal()]) {
            case 1:
                return new float[]{f10, f10};
            case 2:
                float f11 = f10 * 2.0f;
                return new float[]{f11, f11};
            case 3:
                return new float[]{3.0f * f10, f10 * 4.0f};
            case 4:
                float f12 = 3.0f * f10;
                return new float[]{4.0f * f10, f12, f10, f12};
            case 5:
                return new float[]{8.0f * f10, f10 * 3.0f};
            case 6:
                float f13 = 3.0f * f10;
                return new float[]{8.0f * f10, f13, f10, f13};
            case 7:
                float f14 = 3.0f * f10;
                return new float[]{8.0f * f10, f14, f10, f14, f10, f14};
            default:
                return null;
        }
    }

    private static void snapToAnchor(Point2D point2D, Rectangle2D rectangle2D) {
        if (point2D.getX() < rectangle2D.getX()) {
            point2D.setLocation(rectangle2D.getX(), point2D.getY());
        } else if (point2D.getX() > rectangle2D.getX() + rectangle2D.getWidth()) {
            point2D.setLocation(rectangle2D.getX() + rectangle2D.getWidth(), point2D.getY());
        }
        if (point2D.getY() < rectangle2D.getY()) {
            point2D.setLocation(point2D.getX(), rectangle2D.getY());
        } else if (point2D.getY() > rectangle2D.getY() + rectangle2D.getHeight()) {
            point2D.setLocation(point2D.getX(), rectangle2D.getY() + rectangle2D.getHeight());
        }
    }

    private static Paint toRadialGradientPaint(CTGradientFillProperties cTGradientFillProperties, Rectangle2D rectangle2D, XSLFTheme xSLFTheme, CTSchemeColor cTSchemeColor) {
        CTGradientStop[] gsArray = cTGradientFillProperties.getGsLst().getGsArray();
        Arrays.sort(gsArray, new Comparator<CTGradientStop>() { // from class: org.apache.poi.xslf.usermodel.RenderableShape.2
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: compare(Ljava/lang/Object;Ljava/lang/Object;)I */
            @Override // java.util.Comparator
            public int compare(CTGradientStop cTGradientStop, CTGradientStop cTGradientStop2) {
                return Integer.valueOf(cTGradientStop.getPos()).compareTo(Integer.valueOf(cTGradientStop2.getPos()));
            }
        });
        gsArray[1].setPos(50000);
        CTGradientFillProperties cTGradientFillPropertiesNewInstance = CTGradientFillProperties.Factory.newInstance();
        cTGradientFillPropertiesNewInstance.set(cTGradientFillProperties);
        cTGradientFillPropertiesNewInstance.getGsLst().setGsArray(new CTGradientStop[]{gsArray[0], gsArray[1]});
        return createRadialGradientPaint(cTGradientFillPropertiesNewInstance, rectangle2D, xSLFTheme, cTSchemeColor);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Stroke applyStroke(Graphics2D graphics2D) {
        int i10;
        float lineWidth = (float) this._shape.getLineWidth();
        if (lineWidth == 0.0f) {
            lineWidth = 0.25f;
        }
        float f10 = lineWidth;
        LineDash lineDash = this._shape.getLineDash();
        float[] dashPattern = lineDash != null ? getDashPattern(lineDash, f10) : null;
        LineCap lineCap = this._shape.getLineCap();
        if (lineCap != null) {
            int i11 = AnonymousClass7.$SwitchMap$org$apache$poi$xslf$usermodel$LineCap[lineCap.ordinal()];
            int i12 = 1;
            if (i11 != 1) {
                i12 = 2;
                if (i11 != 2) {
                    i10 = 0;
                }
            }
            i10 = i12;
        }
        BasicStroke basicStroke = new BasicStroke(f10, i10, 1, Math.max(1.0f, f10), dashPattern, 0.0f);
        graphics2D.setStroke(basicStroke);
        return basicStroke;
    }

    public Rectangle2D getAnchor(Graphics2D graphics2D) {
        AffineTransform affineTransform;
        Rectangle2D anchor = this._shape.getAnchor();
        return (graphics2D == null || (affineTransform = (AffineTransform) graphics2D.getRenderingHint(XSLFRenderingHint.GROUP_TRANSFORM)) == null) ? anchor : affineTransform.createTransformedShape(anchor).getBounds2D();
    }

    public Paint getFillPaint(final Graphics2D graphics2D) {
        CTShapeStyle spStyle;
        PropertyFetcher<Paint> propertyFetcher = new PropertyFetcher<Paint>() { // from class: org.apache.poi.xslf.usermodel.RenderableShape.4
            @Override // org.apache.poi.xslf.model.PropertyFetcher
            public boolean fetch(XSLFSimpleShape xSLFSimpleShape) {
                CTShapeProperties spPr = xSLFSimpleShape.getSpPr();
                if (spPr.isSetNoFill()) {
                    setValue(RenderableShape.NO_PAINT);
                    return true;
                }
                Paint paint = RenderableShape.this.getPaint(graphics2D, spPr, null);
                if (paint == null) {
                    return false;
                }
                setValue(paint);
                return true;
            }
        };
        this._shape.fetchShapeProperty(propertyFetcher);
        Paint value = propertyFetcher.getValue();
        if (value == null && (spStyle = this._shape.getSpStyle()) != null) {
            CTStyleMatrixReference fillRef = spStyle.getFillRef();
            int idx = (int) fillRef.getIdx();
            CTSchemeColor schemeClr = fillRef.getSchemeClr();
            XSLFSheet sheet = this._shape.getSheet();
            XSLFTheme theme = sheet.getTheme();
            XmlObject xmlObject = (idx < 1 || idx > 999) ? idx >= 1001 ? theme.getXmlObject().getThemeElements().getFmtScheme().getBgFillStyleLst().selectPath(CloudFilterItem.FILTER_TYPE_ALL)[idx - 1001] : null : theme.getXmlObject().getThemeElements().getFmtScheme().getFillStyleLst().selectPath(CloudFilterItem.FILTER_TYPE_ALL)[idx - 1];
            if (xmlObject != null) {
                value = selectPaint(graphics2D, xmlObject, schemeClr, sheet.getPackagePart());
            }
        }
        if (value == NO_PAINT) {
            return null;
        }
        return value;
    }

    public Paint getLinePaint(final Graphics2D graphics2D) {
        CTShapeStyle spStyle;
        PropertyFetcher<Paint> propertyFetcher = new PropertyFetcher<Paint>() { // from class: org.apache.poi.xslf.usermodel.RenderableShape.5
            @Override // org.apache.poi.xslf.model.PropertyFetcher
            public boolean fetch(XSLFSimpleShape xSLFSimpleShape) {
                CTLineProperties ln = xSLFSimpleShape.getSpPr().getLn();
                if (ln == null) {
                    return false;
                }
                if (ln.isSetNoFill()) {
                    setValue(RenderableShape.NO_PAINT);
                    return true;
                }
                Paint paint = RenderableShape.this.getPaint(graphics2D, ln, null);
                if (paint == null) {
                    return false;
                }
                setValue(paint);
                return true;
            }
        };
        this._shape.fetchShapeProperty(propertyFetcher);
        Paint value = propertyFetcher.getValue();
        if (value == null && (spStyle = this._shape.getSpStyle()) != null) {
            CTStyleMatrixReference lnRef = spStyle.getLnRef();
            int idx = (int) lnRef.getIdx();
            CTSchemeColor schemeClr = lnRef.getSchemeClr();
            if (idx > 0) {
                value = getPaint(graphics2D, this._shape.getSheet().getTheme().getXmlObject().getThemeElements().getFmtScheme().getLnStyleLst().selectPath(CloudFilterItem.FILTER_TYPE_ALL)[idx - 1], schemeClr);
            }
        }
        if (value == NO_PAINT) {
            return null;
        }
        return value;
    }

    public Paint getPaint(Graphics2D graphics2D, XmlObject xmlObject, CTSchemeColor cTSchemeColor) {
        Paint paintSelectPaint = null;
        for (XmlObject xmlObject2 : xmlObject.selectPath(CloudFilterItem.FILTER_TYPE_ALL)) {
            paintSelectPaint = selectPaint(graphics2D, xmlObject2, cTSchemeColor, this._shape.getSheet().getPackagePart());
            if (paintSelectPaint != null) {
                break;
            }
        }
        if (paintSelectPaint == NO_PAINT) {
            return null;
        }
        return paintSelectPaint;
    }

    public void render(Graphics2D graphics2D) {
        Collection<Outline> collectionComputeOutlines = computeOutlines(graphics2D);
        XSLFShadow shadow = this._shape.getShadow();
        Paint fillPaint = getFillPaint(graphics2D);
        Paint linePaint = getLinePaint(graphics2D);
        applyStroke(graphics2D);
        if (shadow != null) {
            for (Outline outline : collectionComputeOutlines) {
                if (outline.getPath().isFilled()) {
                    if (fillPaint != null) {
                        shadow.fill(graphics2D, outline.getOutline());
                    } else if (linePaint != null) {
                        shadow.draw(graphics2D, outline.getOutline());
                    }
                }
            }
        }
        if (fillPaint != null) {
            for (Outline outline2 : collectionComputeOutlines) {
                if (outline2.getPath().isFilled()) {
                    graphics2D.setPaint(fillPaint);
                    graphics2D.fill(outline2.getOutline());
                }
            }
        }
        this._shape.drawContent(graphics2D);
        if (linePaint != null) {
            for (Outline outline3 : collectionComputeOutlines) {
                if (outline3.getPath().isStroked()) {
                    graphics2D.setPaint(linePaint);
                    graphics2D.draw(outline3.getOutline());
                }
            }
        }
    }

    public Paint selectPaint(Graphics2D graphics2D, XmlObject xmlObject, CTSchemeColor cTSchemeColor, PackagePart packagePart) {
        throw null;
    }
}
