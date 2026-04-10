package org.apache.poi.hwpf.model;

import java.util.ArrayList;
import java.util.List;
import org.apache.poi.ddf.DefaultEscherRecordFactory;
import org.apache.poi.ddf.EscherBSERecord;
import org.apache.poi.ddf.EscherBlipRecord;
import org.apache.poi.ddf.EscherRecord;
import org.apache.poi.ddf.EscherRecordFactory;
import org.apache.poi.hwpf.HWPFDocument;
import org.apache.poi.hwpf.usermodel.CharacterRun;
import org.apache.poi.hwpf.usermodel.Picture;
import org.apache.poi.hwpf.usermodel.Range;
import org.apache.poi.util.Internal;
import org.apache.poi.util.LittleEndian;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.util.POILogger;

/* JADX INFO: loaded from: classes7.dex */
@Internal
public final class PicturesTable {
    static final int BLOCK_TYPE_OFFSET = 14;
    static final int MM_MODE_TYPE_OFFSET = 6;
    static final int TYPE_HORIZONTAL_LINE = 14;
    static final int TYPE_IMAGE = 8;
    static final int TYPE_IMAGE_PASTED_FROM_CLIPBOARD = 10;
    static final int TYPE_IMAGE_PASTED_FROM_CLIPBOARD_WORD2000 = 2;
    static final int TYPE_IMAGE_WORD2000 = 0;
    private static final POILogger logger = POILogFactory.getLogger(PicturesTable.class);
    private byte[] _dataStream;

    @Deprecated
    private EscherRecordHolder _dgg;
    private HWPFDocument _document;

    @Deprecated
    private FSPATable _fspa;
    private byte[] _mainStream;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public PicturesTable(HWPFDocument hWPFDocument, byte[] bArr, byte[] bArr2, FSPATable fSPATable, EscherRecordHolder escherRecordHolder) {
        this._document = hWPFDocument;
        this._dataStream = bArr;
        this._mainStream = bArr2;
        this._fspa = fSPATable;
        this._dgg = escherRecordHolder;
    }

    private static short getBlockType(byte[] bArr, int i10) {
        return LittleEndian.getShort(bArr, i10 + 14);
    }

    private static short getMmMode(byte[] bArr, int i10) {
        return LittleEndian.getShort(bArr, i10 + 6);
    }

    private boolean isBlockContainsHorizontalLine(int i10) {
        return getBlockType(this._dataStream, i10) == 14 && getMmMode(this._dataStream, i10) == 100;
    }

    private boolean isBlockContainsImage(int i10) {
        return isPictureRecognized(getBlockType(this._dataStream, i10), getMmMode(this._dataStream, i10));
    }

    private boolean isPictureRecognized(short s9, short s10) {
        return s9 == 8 || s9 == 10 || (s9 == 0 && s10 == 100) || (s9 == 2 && s10 == 100);
    }

    private void searchForPictures(List<EscherRecord> list, List<Picture> list2) {
        for (EscherRecord escherRecord : list) {
            if (escherRecord instanceof EscherBSERecord) {
                EscherBSERecord escherBSERecord = (EscherBSERecord) escherRecord;
                EscherBlipRecord blipRecord = escherBSERecord.getBlipRecord();
                if (blipRecord != null) {
                    list2.add(new Picture(blipRecord));
                } else if (escherBSERecord.getOffset() > 0) {
                    try {
                        EscherRecordFactory defaultEscherRecordFactory = new DefaultEscherRecordFactory();
                        EscherRecord escherRecordCreateRecord = defaultEscherRecordFactory.createRecord(this._mainStream, escherBSERecord.getOffset());
                        if (escherRecordCreateRecord instanceof EscherBlipRecord) {
                            escherRecordCreateRecord.fillFields(this._mainStream, escherBSERecord.getOffset(), defaultEscherRecordFactory);
                            list2.add(new Picture((EscherBlipRecord) escherRecordCreateRecord));
                        }
                    } catch (Exception e) {
                        logger.log(5, (Object) "Unable to load picture from BLIB record at offset #", (Object) Integer.valueOf(escherBSERecord.getOffset()), (Throwable) e);
                    }
                }
            }
            searchForPictures(escherRecord.getChildRecords(), list2);
        }
    }

    public Picture extractPicture(CharacterRun characterRun, boolean z4) {
        if (hasPicture(characterRun)) {
            return new Picture(characterRun.getPicOffset(), this._dataStream, z4);
        }
        return null;
    }

    public List<Picture> getAllPictures() {
        Picture pictureExtractPicture;
        ArrayList arrayList = new ArrayList();
        Range overallRange = this._document.getOverallRange();
        for (int i10 = 0; i10 < overallRange.numCharacterRuns(); i10++) {
            CharacterRun characterRun = overallRange.getCharacterRun(i10);
            if (characterRun != null && (pictureExtractPicture = extractPicture(characterRun, false)) != null) {
                arrayList.add(pictureExtractPicture);
            }
        }
        searchForPictures(this._dgg.getEscherRecords(), arrayList);
        return arrayList;
    }

    public boolean hasEscherPicture(CharacterRun characterRun) {
        return (!characterRun.isSpecialCharacter() || characterRun.isObj() || characterRun.isOle2() || characterRun.isData() || !characterRun.text().startsWith("\b")) ? false : true;
    }

    public boolean hasHorizontalLine(CharacterRun characterRun) {
        if (characterRun.isSpecialCharacter() && "\u0001".equals(characterRun.text())) {
            return isBlockContainsHorizontalLine(characterRun.getPicOffset());
        }
        return false;
    }

    public boolean hasPicture(CharacterRun characterRun) {
        if (characterRun == null || !characterRun.isSpecialCharacter() || characterRun.isObj() || characterRun.isOle2() || characterRun.isData() || (!"\u0001".equals(characterRun.text()) && !"\u0001\u0015".equals(characterRun.text()))) {
            return false;
        }
        return isBlockContainsImage(characterRun.getPicOffset());
    }

    public PicturesTable(HWPFDocument hWPFDocument, byte[] bArr, byte[] bArr2) {
        this._document = hWPFDocument;
        this._dataStream = bArr;
        this._mainStream = bArr2;
    }
}
