package org.apache.poi.hssf.usermodel;

import androidx.core.app.FrameMetricsAggregator;
import com.arcsoft.camera.wideselfie.ArcWideSelfieDef;
import com.google.android.exoplayer2.C;
import java.awt.Dimension;
import java.io.ByteArrayInputStream;
import java.io.UnsupportedEncodingException;
import org.apache.poi.ddf.DefaultEscherRecordFactory;
import org.apache.poi.ddf.EscherBSERecord;
import org.apache.poi.ddf.EscherClientDataRecord;
import org.apache.poi.ddf.EscherComplexProperty;
import org.apache.poi.ddf.EscherContainerRecord;
import org.apache.poi.ddf.EscherOptRecord;
import org.apache.poi.ddf.EscherSimpleProperty;
import org.apache.poi.ddf.EscherTextboxRecord;
import org.apache.poi.hssf.record.CommonObjectDataSubRecord;
import org.apache.poi.hssf.record.ObjRecord;
import org.apache.poi.ss.usermodel.Picture;
import org.apache.poi.ss.util.ImageUtils;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.util.POILogger;

/* JADX INFO: loaded from: classes7.dex */
public class HSSFPicture extends HSSFSimpleShape implements Picture {
    public static final int PICTURE_TYPE_DIB = 7;
    public static final int PICTURE_TYPE_EMF = 2;
    public static final int PICTURE_TYPE_JPEG = 5;
    public static final int PICTURE_TYPE_PICT = 4;
    public static final int PICTURE_TYPE_PNG = 6;
    public static final int PICTURE_TYPE_WMF = 3;
    private static final float PX_DEFAULT = 32.0f;
    private static final float PX_MODIFIED = 36.56f;
    private static final int PX_ROW = 15;
    private static POILogger logger = POILogFactory.getLogger(HSSFPicture.class);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public HSSFPicture(EscherContainerRecord escherContainerRecord, ObjRecord objRecord) {
        super(escherContainerRecord, objRecord);
    }

    private float getColumnWidthInPixels(int i10) {
        return getPatriarch().getSheet().getColumnWidth(i10) / getPixelWidth(i10);
    }

    private float getPixelWidth(int i10) {
        return getPatriarch().getSheet().getColumnWidth(i10) == getPatriarch().getSheet().getDefaultColumnWidth() * 256 ? PX_DEFAULT : PX_MODIFIED;
    }

    private float getRowHeightInPixels(int i10) {
        return (getPatriarch().getSheet().getRow(i10) != null ? r2.getHeight() : getPatriarch().getSheet().getDefaultRowHeight()) / 15.0f;
    }

    @Override // org.apache.poi.hssf.usermodel.HSSFSimpleShape, org.apache.poi.hssf.usermodel.HSSFShape
    public void afterInsert(HSSFPatriarch hSSFPatriarch) {
        hSSFPatriarch._getBoundAggregate().associateShapeToObjRecord(getEscherContainer().getChildById(EscherClientDataRecord.RECORD_ID), getObjRecord());
        EscherBSERecord bSERecord = hSSFPatriarch.getSheet().getWorkbook().getWorkbook().getBSERecord(getPictureIndex());
        bSERecord.setRef(bSERecord.getRef() + 1);
    }

    @Override // org.apache.poi.hssf.usermodel.HSSFSimpleShape, org.apache.poi.hssf.usermodel.HSSFShape
    public HSSFShape cloneShape() {
        EscherContainerRecord escherContainerRecord = new EscherContainerRecord();
        escherContainerRecord.fillFields(getEscherContainer().serialize(), 0, new DefaultEscherRecordFactory());
        return new HSSFPicture(escherContainerRecord, (ObjRecord) getObjRecord().cloneViaReserialise());
    }

    @Override // org.apache.poi.hssf.usermodel.HSSFSimpleShape, org.apache.poi.hssf.usermodel.HSSFShape
    public EscherContainerRecord createSpContainer() {
        EscherContainerRecord escherContainerRecordCreateSpContainer = super.createSpContainer();
        EscherOptRecord escherOptRecord = (EscherOptRecord) escherContainerRecordCreateSpContainer.getChildById(EscherOptRecord.RECORD_ID);
        escherOptRecord.removeEscherProperty(462);
        escherOptRecord.removeEscherProperty(FrameMetricsAggregator.EVERY_DURATION);
        escherContainerRecordCreateSpContainer.removeChildRecord(escherContainerRecordCreateSpContainer.getChildById(EscherTextboxRecord.RECORD_ID));
        return escherContainerRecordCreateSpContainer;
    }

    public String getFileName() {
        EscherComplexProperty escherComplexProperty = (EscherComplexProperty) getOptRecord().lookup(ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_RGB16_R5G6B5);
        if (escherComplexProperty == null) {
            return "";
        }
        try {
            return new String(escherComplexProperty.getComplexData(), C.UTF16LE_NAME).trim();
        } catch (UnsupportedEncodingException unused) {
            return "";
        }
    }

    public Dimension getImageDimension() {
        EscherBSERecord bSERecord = getPatriarch().getSheet()._book.getBSERecord(getPictureIndex());
        byte[] picturedata = bSERecord.getBlipRecord().getPicturedata();
        return ImageUtils.getImageDimension(new ByteArrayInputStream(picturedata), bSERecord.getBlipTypeWin32());
    }

    public int getPictureIndex() {
        EscherSimpleProperty escherSimpleProperty = (EscherSimpleProperty) getOptRecord().lookup(ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_RGB16_B5G5R5T);
        if (escherSimpleProperty == null) {
            return -1;
        }
        return escherSimpleProperty.getPropertyValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.poi.ss.usermodel.Picture
    public void resize(double d) {
        HSSFClientAnchor hSSFClientAnchor = (HSSFClientAnchor) getAnchor();
        hSSFClientAnchor.setAnchorType(2);
        HSSFClientAnchor preferredSize = getPreferredSize(d);
        int row2 = (preferredSize.getRow2() - preferredSize.getRow1()) + hSSFClientAnchor.getRow1();
        hSSFClientAnchor.setCol2((short) ((preferredSize.getCol2() - preferredSize.getCol1()) + hSSFClientAnchor.getCol1()));
        hSSFClientAnchor.setDx1(0);
        hSSFClientAnchor.setDx2(preferredSize.getDx2());
        hSSFClientAnchor.setRow2(row2);
        hSSFClientAnchor.setDy1(0);
        hSSFClientAnchor.setDy2(preferredSize.getDy2());
    }

    public void setFileName(String str) {
        try {
            setPropertyValue(new EscherComplexProperty((short) 261, true, str.getBytes(C.UTF16LE_NAME)));
        } catch (UnsupportedEncodingException unused) {
            logger.log(7, "Unsupported encoding: UTF-16LE");
        }
    }

    public void setPictureIndex(int i10) {
        setPropertyValue(new EscherSimpleProperty((short) 260, false, true, i10));
    }

    @Override // org.apache.poi.hssf.usermodel.HSSFSimpleShape
    public void setShapeType(int i10) {
        throw new IllegalStateException("Shape type can not be changed in ".concat(getClass().getSimpleName()));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public HSSFPicture(HSSFShape hSSFShape, HSSFAnchor hSSFAnchor) {
        super(hSSFShape, hSSFAnchor);
        super.setShapeType(75);
        ((CommonObjectDataSubRecord) getObjRecord().getSubRecords().get(0)).setObjectType((short) 8);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: getPictureData()Lorg/apache/poi/ss/usermodel/PictureData; */
    @Override // org.apache.poi.ss.usermodel.Picture
    public HSSFPictureData getPictureData() {
        return new HSSFPictureData(getPatriarch().getSheet().getWorkbook().getWorkbook().getBSERecord(getPictureIndex()).getBlipRecord());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: getPreferredSize()Lorg/apache/poi/ss/usermodel/ClientAnchor; */
    @Override // org.apache.poi.ss.usermodel.Picture
    public HSSFClientAnchor getPreferredSize() {
        return getPreferredSize(1.0d);
    }

    public HSSFClientAnchor getPreferredSize(double d) {
        double d10;
        int i10;
        double d11;
        HSSFClientAnchor hSSFClientAnchor = (HSSFClientAnchor) getAnchor();
        Dimension imageDimension = getImageDimension();
        double width = imageDimension.getWidth() * d;
        double height = imageDimension.getHeight() * d;
        float dx1 = ((1.0f - (hSSFClientAnchor.getDx1() / 1024.0f)) * getColumnWidthInPixels(hSSFClientAnchor.getCol1())) + 0.0f;
        short col1 = (short) (hSSFClientAnchor.getCol1() + 1);
        while (true) {
            d10 = dx1;
            if (d10 >= width) {
                break;
            }
            dx1 += getColumnWidthInPixels(col1);
            col1 = (short) (col1 + 1);
        }
        int i11 = 0;
        if (d10 > width) {
            col1 = (short) (col1 - 1);
            double columnWidthInPixels = getColumnWidthInPixels(col1);
            i10 = (int) (((columnWidthInPixels - (d10 - width)) / columnWidthInPixels) * 1024.0d);
        } else {
            i10 = 0;
        }
        hSSFClientAnchor.setCol2(col1);
        hSSFClientAnchor.setDx2(i10);
        float dy1 = ((1.0f - (hSSFClientAnchor.getDy1() / 256.0f)) * getRowHeightInPixels(hSSFClientAnchor.getRow1())) + 0.0f;
        int row1 = hSSFClientAnchor.getRow1() + 1;
        while (true) {
            d11 = dy1;
            if (d11 >= height) {
                break;
            }
            dy1 += getRowHeightInPixels(row1);
            row1++;
        }
        if (d11 > height) {
            row1--;
            double rowHeightInPixels = getRowHeightInPixels(row1);
            i11 = (int) (((rowHeightInPixels - (d11 - height)) / rowHeightInPixels) * 256.0d);
        }
        hSSFClientAnchor.setRow2(row1);
        hSSFClientAnchor.setDy2(i11);
        return hSSFClientAnchor;
    }

    @Override // org.apache.poi.ss.usermodel.Picture
    public void resize() {
        resize(1.0d);
    }
}
