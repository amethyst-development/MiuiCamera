package org.apache.poi.hslf.model;

import com.arcsoft.camera.wideselfie.WideSelfieEngine;
import java.io.ByteArrayOutputStream;
import org.apache.poi.ddf.EscherClientDataRecord;
import org.apache.poi.ddf.EscherContainerRecord;
import org.apache.poi.ddf.EscherProperties;
import org.apache.poi.hslf.exceptions.HSLFException;
import org.apache.poi.hslf.record.AnimationInfo;
import org.apache.poi.hslf.record.AnimationInfoAtom;
import org.apache.poi.hslf.record.ExMCIMovie;
import org.apache.poi.hslf.record.ExObjList;
import org.apache.poi.hslf.record.ExVideoContainer;
import org.apache.poi.hslf.record.InteractiveInfo;
import org.apache.poi.hslf.record.InteractiveInfoAtom;
import org.apache.poi.hslf.record.OEShapeAtom;
import org.apache.poi.hslf.record.Record;
import org.apache.poi.hslf.record.RecordTypes;

/* JADX INFO: loaded from: classes7.dex */
public final class MovieShape extends Picture {
    public static final int DEFAULT_MOVIE_THUMBNAIL = -1;
    public static final int MOVIE_AVI = 2;
    public static final int MOVIE_MPEG = 1;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public MovieShape(int i10, int i11) {
        super(i11, (Shape) null);
        setMovieIndex(i10);
        setAutoPlay(true);
    }

    @Override // org.apache.poi.hslf.model.Picture
    public EscherContainerRecord createSpContainer(int i10, boolean z4) {
        this._escherContainer = super.createSpContainer(i10, z4);
        setEscherProperty((short) 127, 16777472);
        setEscherProperty(EscherProperties.FILL__NOFILLHITTEST, 65537);
        EscherClientDataRecord escherClientDataRecord = new EscherClientDataRecord();
        escherClientDataRecord.setOptions((short) 15);
        this._escherContainer.addChildRecord(escherClientDataRecord);
        OEShapeAtom oEShapeAtom = new OEShapeAtom();
        InteractiveInfo interactiveInfo = new InteractiveInfo();
        InteractiveInfoAtom interactiveInfoAtom = interactiveInfo.getInteractiveInfoAtom();
        interactiveInfoAtom.setAction((byte) 6);
        interactiveInfoAtom.setHyperlinkType((byte) -1);
        AnimationInfo animationInfo = new AnimationInfo();
        animationInfo.getAnimationInfoAtom().setFlag(4, true);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            oEShapeAtom.writeOut(byteArrayOutputStream);
            animationInfo.writeOut(byteArrayOutputStream);
            interactiveInfo.writeOut(byteArrayOutputStream);
            escherClientDataRecord.setRemainingData(byteArrayOutputStream.toByteArray());
            return this._escherContainer;
        } catch (Exception e) {
            throw new HSLFException(e);
        }
    }

    public String getPath() {
        int options = ((OEShapeAtom) getClientDataRecord(RecordTypes.OEShapeAtom.typeID)).getOptions();
        ExObjList exObjList = (ExObjList) getSheet().getSlideShow().getDocumentRecord().findFirstOfType(RecordTypes.ExObjList.typeID);
        if (exObjList == null) {
            return null;
        }
        for (Record record : exObjList.getChildRecords()) {
            if (record instanceof ExMCIMovie) {
                ExVideoContainer exVideo = ((ExMCIMovie) record).getExVideo();
                if (exVideo.getExMediaAtom().getObjectId() == options) {
                    return exVideo.getPathAtom().getText();
                }
            }
        }
        return null;
    }

    public boolean isAutoPlay() {
        AnimationInfo animationInfo = (AnimationInfo) getClientDataRecord(RecordTypes.AnimationInfo.typeID);
        if (animationInfo != null) {
            return animationInfo.getAnimationInfoAtom().getFlag(4);
        }
        return false;
    }

    public void setAutoPlay(boolean z4) {
        AnimationInfo animationInfo = (AnimationInfo) getClientDataRecord(RecordTypes.AnimationInfo.typeID);
        if (animationInfo != null) {
            animationInfo.getAnimationInfoAtom().setFlag(4, z4);
            updateClientData();
        }
    }

    public void setMovieIndex(int i10) {
        ((OEShapeAtom) getClientDataRecord(RecordTypes.OEShapeAtom.typeID)).setOptions(i10);
        AnimationInfo animationInfo = (AnimationInfo) getClientDataRecord(RecordTypes.AnimationInfo.typeID);
        if (animationInfo != null) {
            AnimationInfoAtom animationInfoAtom = animationInfo.getAnimationInfoAtom();
            animationInfoAtom.setDimColor(WideSelfieEngine.MPAF_32BITS);
            animationInfoAtom.setFlag(4, true);
            animationInfoAtom.setFlag(256, true);
            animationInfoAtom.setFlag(1024, true);
            animationInfoAtom.setOrderID(i10 + 1);
        }
    }

    public MovieShape(int i10, int i11, Shape shape) {
        super(i11, shape);
        setMovieIndex(i10);
    }

    public MovieShape(EscherContainerRecord escherContainerRecord, Shape shape) {
        super(escherContainerRecord, shape);
    }
}
