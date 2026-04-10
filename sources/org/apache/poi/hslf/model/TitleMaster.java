package org.apache.poi.hslf.model;

import org.apache.poi.hslf.model.textproperties.TextProp;

/* JADX INFO: loaded from: classes7.dex */
public final class TitleMaster extends MasterSheet {
    private TextRun[] _runs;

    public TitleMaster(org.apache.poi.hslf.record.Slide slide, int i10) {
        super(slide, i10);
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
        SlideMaster[] slidesMasters = getSlideShow().getSlidesMasters();
        int masterID = ((org.apache.poi.hslf.record.Slide) getSheetContainer()).getSlideAtom().getMasterID();
        for (int i10 = 0; i10 < slidesMasters.length; i10++) {
            if (masterID == slidesMasters[i10]._getSheetNumber()) {
                return slidesMasters[i10];
            }
        }
        return null;
    }

    @Override // org.apache.poi.hslf.model.MasterSheet
    public TextProp getStyleAttribute(int i10, int i11, String str, boolean z4) {
        MasterSheet masterSheet = getMasterSheet();
        if (masterSheet == null) {
            return null;
        }
        return masterSheet.getStyleAttribute(i10, i11, str, z4);
    }

    @Override // org.apache.poi.hslf.model.Sheet
    public TextRun[] getTextRuns() {
        return this._runs;
    }
}
