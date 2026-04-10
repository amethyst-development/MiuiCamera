package org.apache.poi.xssf.usermodel;

import java.awt.Dimension;
import java.io.IOException;
import org.apache.poi.openxml4j.opc.PackagePart;
import org.apache.poi.openxml4j.opc.PackageRelationship;
import org.apache.poi.ss.usermodel.Picture;
import org.apache.poi.ss.util.ImageUtils;
import org.apache.poi.util.Internal;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.util.POILogger;
import org.openxmlformats.schemas.drawingml.x2006.main.CTBlipFillProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTNonVisualDrawingProps;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPoint2D;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPositiveSize2D;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPresetGeometry2D;
import org.openxmlformats.schemas.drawingml.x2006.main.CTShapeProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTransform2D;
import org.openxmlformats.schemas.drawingml.x2006.main.STShapeType;
import org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.CTPicture;
import org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.CTPictureNonVisual;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCol;

/* JADX INFO: loaded from: classes7.dex */
public final class XSSFPicture extends XSSFShape implements Picture {
    private CTPicture ctPicture;
    private static final POILogger logger = POILogFactory.getLogger(XSSFPicture.class);
    private static float DEFAULT_COLUMN_WIDTH = 9.140625f;
    private static CTPicture prototype = null;

    public XSSFPicture(XSSFDrawing xSSFDrawing, CTPicture cTPicture) {
        this.drawing = xSSFDrawing;
        this.ctPicture = cTPicture;
    }

    private float getColumnWidthInPixels(int i10) {
        CTCol column = ((XSSFSheet) getDrawing().getParent()).getColumnHelper().getColumn(i10, false);
        return ((float) ((column == null || !column.isSetWidth()) ? DEFAULT_COLUMN_WIDTH : column.getWidth())) * 7.0017f;
    }

    public static Dimension getImageDimension(PackagePart packagePart, int i10) {
        try {
            return ImageUtils.getImageDimension(packagePart.getInputStream(), i10);
        } catch (IOException e) {
            logger.log(5, (Throwable) e);
            return new Dimension();
        }
    }

    private float getRowHeightInPixels(int i10) {
        XSSFSheet xSSFSheet = (XSSFSheet) getDrawing().getParent();
        XSSFRow row = xSSFSheet.getRow(i10);
        return ((row != null ? row.getHeightInPoints() : xSSFSheet.getDefaultRowHeightInPoints()) * 96.0f) / 72.0f;
    }

    public static CTPicture prototype() {
        if (prototype == null) {
            CTPicture cTPictureNewInstance = CTPicture.Factory.newInstance();
            CTPictureNonVisual cTPictureNonVisualAddNewNvPicPr = cTPictureNewInstance.addNewNvPicPr();
            CTNonVisualDrawingProps cTNonVisualDrawingPropsAddNewCNvPr = cTPictureNonVisualAddNewNvPicPr.addNewCNvPr();
            cTNonVisualDrawingPropsAddNewCNvPr.setId(1L);
            cTNonVisualDrawingPropsAddNewCNvPr.setName("Picture 1");
            cTNonVisualDrawingPropsAddNewCNvPr.setDescr("Picture");
            cTPictureNonVisualAddNewNvPicPr.addNewCNvPicPr().addNewPicLocks().setNoChangeAspect(true);
            CTBlipFillProperties cTBlipFillPropertiesAddNewBlipFill = cTPictureNewInstance.addNewBlipFill();
            cTBlipFillPropertiesAddNewBlipFill.addNewBlip().setEmbed("");
            cTBlipFillPropertiesAddNewBlipFill.addNewStretch().addNewFillRect();
            CTShapeProperties cTShapePropertiesAddNewSpPr = cTPictureNewInstance.addNewSpPr();
            CTTransform2D cTTransform2DAddNewXfrm = cTShapePropertiesAddNewSpPr.addNewXfrm();
            CTPositiveSize2D cTPositiveSize2DAddNewExt = cTTransform2DAddNewXfrm.addNewExt();
            cTPositiveSize2DAddNewExt.setCx(0L);
            cTPositiveSize2DAddNewExt.setCy(0L);
            CTPoint2D cTPoint2DAddNewOff = cTTransform2DAddNewXfrm.addNewOff();
            cTPoint2DAddNewOff.setX(0L);
            cTPoint2DAddNewOff.setY(0L);
            CTPresetGeometry2D cTPresetGeometry2DAddNewPrstGeom = cTShapePropertiesAddNewSpPr.addNewPrstGeom();
            cTPresetGeometry2DAddNewPrstGeom.setPrst(STShapeType.RECT);
            cTPresetGeometry2DAddNewPrstGeom.addNewAvLst();
            prototype = cTPictureNewInstance;
        }
        return prototype;
    }

    @Internal
    public CTPicture getCTPicture() {
        return this.ctPicture;
    }

    @Override // org.apache.poi.xssf.usermodel.XSSFShape
    public CTShapeProperties getShapeProperties() {
        return this.ctPicture.getSpPr();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.poi.ss.usermodel.Picture
    public void resize() {
        resize(1.0d);
    }

    public void setPictureReference(PackageRelationship packageRelationship) {
        this.ctPicture.getBlipFill().getBlip().setEmbed(packageRelationship.getId());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: getPictureData()Lorg/apache/poi/ss/usermodel/PictureData; */
    @Override // org.apache.poi.ss.usermodel.Picture
    public XSSFPictureData getPictureData() {
        return (XSSFPictureData) getDrawing().getRelationById(this.ctPicture.getBlipFill().getBlip().getEmbed());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: getPreferredSize()Lorg/apache/poi/ss/usermodel/ClientAnchor; */
    @Override // org.apache.poi.ss.usermodel.Picture
    public XSSFClientAnchor getPreferredSize() {
        return getPreferredSize(1.0d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // org.apache.poi.ss.usermodel.Picture
    public void resize(double d) {
        XSSFClientAnchor xSSFClientAnchor = (XSSFClientAnchor) getAnchor();
        XSSFClientAnchor preferredSize = getPreferredSize(d);
        int row2 = (preferredSize.getRow2() - preferredSize.getRow1()) + xSSFClientAnchor.getRow1();
        xSSFClientAnchor.setCol2((preferredSize.getCol2() - preferredSize.getCol1()) + xSSFClientAnchor.getCol1());
        xSSFClientAnchor.setDx1(0);
        xSSFClientAnchor.setDx2(preferredSize.getDx2());
        xSSFClientAnchor.setRow2(row2);
        xSSFClientAnchor.setDy1(0);
        xSSFClientAnchor.setDy2(preferredSize.getDy2());
    }

    public XSSFClientAnchor getPreferredSize(double d) {
        double d10;
        XSSFClientAnchor xSSFClientAnchor = (XSSFClientAnchor) getAnchor();
        XSSFPictureData pictureData = getPictureData();
        Dimension imageDimension = getImageDimension(pictureData.getPackagePart(), pictureData.getPictureType());
        double width = imageDimension.getWidth() * d;
        double height = imageDimension.getHeight() * d;
        int col1 = xSSFClientAnchor.getCol1();
        float columnWidthInPixels = 0.0f;
        while (true) {
            columnWidthInPixels += getColumnWidthInPixels(col1);
            d10 = columnWidthInPixels;
            if (d10 > width) {
                break;
            }
            col1++;
        }
        int columnWidthInPixels2 = d10 > width ? (int) ((((double) getColumnWidthInPixels(col1)) - (d10 - width)) * 9525.0d) : 0;
        xSSFClientAnchor.setCol2(col1);
        xSSFClientAnchor.setDx2(columnWidthInPixels2);
        int row1 = xSSFClientAnchor.getRow1();
        double rowHeightInPixels = 0.0d;
        while (true) {
            rowHeightInPixels += (double) getRowHeightInPixels(row1);
            if (rowHeightInPixels > height) {
                break;
            }
            row1++;
        }
        int rowHeightInPixels2 = rowHeightInPixels > height ? (int) ((((double) getRowHeightInPixels(row1)) - (rowHeightInPixels - height)) * 9525.0d) : 0;
        xSSFClientAnchor.setRow2(row1);
        xSSFClientAnchor.setDy2(rowHeightInPixels2);
        CTPositiveSize2D ext = this.ctPicture.getSpPr().getXfrm().getExt();
        ext.setCx((long) (width * 9525.0d));
        ext.setCy((long) (height * 9525.0d));
        return xSSFClientAnchor;
    }
}
