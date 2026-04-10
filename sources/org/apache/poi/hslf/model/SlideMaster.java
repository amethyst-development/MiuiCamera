package org.apache.poi.hslf.model;

import org.apache.poi.hslf.model.textproperties.TextProp;
import org.apache.poi.hslf.model.textproperties.TextPropCollection;
import org.apache.poi.hslf.record.MainMaster;
import org.apache.poi.hslf.record.TxMasterStyleAtom;
import org.apache.poi.hslf.usermodel.SlideShow;

/* JADX INFO: loaded from: classes7.dex */
public final class SlideMaster extends MasterSheet {
    private TextRun[] _runs;
    private TxMasterStyleAtom[] _txmaster;

    public SlideMaster(MainMaster mainMaster, int i10) {
        super(mainMaster, i10);
        this._runs = Sheet.findTextRuns(getPPDrawing());
        int i11 = 0;
        while (true) {
            TextRun[] textRunArr = this._runs;
            if (i11 >= textRunArr.length) {
                return;
            }
            textRunArr[i11].setSheet(this);
            i11++;
        }
    }

    @Override // org.apache.poi.hslf.model.Sheet
    public MasterSheet getMasterSheet() {
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0039  */
    @Override // org.apache.poi.hslf.model.MasterSheet
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public TextProp getStyleAttribute(int i10, int i11, String str, boolean z4) {
        TextProp textPropFindByName = null;
        for (int i12 = i11; i12 >= 0; i12--) {
            TxMasterStyleAtom[] txMasterStyleAtomArr = this._txmaster;
            TextPropCollection[] characterStyles = z4 ? txMasterStyleAtomArr[i10].getCharacterStyles() : txMasterStyleAtomArr[i10].getParagraphStyles();
            if (i12 < characterStyles.length) {
                textPropFindByName = characterStyles[i12].findByName(str);
            }
            if (textPropFindByName != null) {
                break;
            }
        }
        if (textPropFindByName != null) {
            return textPropFindByName;
        }
        int i13 = 1;
        if (z4) {
            if (i10 != 5) {
                if (i10 == 6) {
                    i13 = 0;
                } else if (i10 != 7 && i10 != 8) {
                    return null;
                }
            }
        } else if (i10 != 5) {
            if (i10 != 6) {
                if (i10 != 7 && i10 != 8) {
                    return null;
                }
            }
        }
        return getStyleAttribute(i13, i11, str, z4);
    }

    @Override // org.apache.poi.hslf.model.Sheet
    public TextRun[] getTextRuns() {
        return this._runs;
    }

    public TxMasterStyleAtom[] getTxMasterStyleAtoms() {
        return this._txmaster;
    }

    @Override // org.apache.poi.hslf.model.Sheet
    public void onAddTextShape(TextShape textShape) {
        TextRun textRun = textShape.getTextRun();
        TextRun[] textRunArr = this._runs;
        if (textRunArr == null) {
            this._runs = new TextRun[]{textRun};
            return;
        }
        int length = textRunArr.length;
        TextRun[] textRunArr2 = new TextRun[length + 1];
        System.arraycopy(textRunArr, 0, textRunArr2, 0, textRunArr.length);
        textRunArr2[length] = textRun;
        this._runs = textRunArr2;
    }

    @Override // org.apache.poi.hslf.model.Sheet
    public void setSlideShow(SlideShow slideShow) {
        super.setSlideShow(slideShow);
        if (this._txmaster == null) {
            this._txmaster = new TxMasterStyleAtom[9];
            TxMasterStyleAtom txMasterStyleAtom = getSlideShow().getDocumentRecord().getEnvironment().getTxMasterStyleAtom();
            this._txmaster[txMasterStyleAtom.getTextType()] = txMasterStyleAtom;
            TxMasterStyleAtom[] txMasterStyleAtoms = ((MainMaster) getSheetContainer()).getTxMasterStyleAtoms();
            for (int i10 = 0; i10 < txMasterStyleAtoms.length; i10++) {
                int textType = txMasterStyleAtoms[i10].getTextType();
                TxMasterStyleAtom[] txMasterStyleAtomArr = this._txmaster;
                if (txMasterStyleAtomArr[textType] == null) {
                    txMasterStyleAtomArr[textType] = txMasterStyleAtoms[i10];
                }
            }
        }
    }
}
