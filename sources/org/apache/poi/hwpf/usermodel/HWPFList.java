package org.apache.poi.hwpf.usermodel;

import A.C0644w3;
import Mf.f;
import org.apache.poi.hwpf.model.LFO;
import org.apache.poi.hwpf.model.LFOData;
import org.apache.poi.hwpf.model.ListData;
import org.apache.poi.hwpf.model.ListFormatOverrideLevel;
import org.apache.poi.hwpf.model.ListLevel;
import org.apache.poi.hwpf.model.ListTables;
import org.apache.poi.hwpf.model.StyleSheet;
import org.apache.poi.hwpf.sprm.CharacterSprmCompressor;
import org.apache.poi.hwpf.sprm.ParagraphSprmCompressor;
import org.apache.poi.util.Internal;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.util.POILogger;

/* JADX INFO: loaded from: classes7.dex */
public final class HWPFList {
    private static POILogger log = POILogFactory.getLogger(HWPFList.class);
    private boolean _ignoreLogicalLeftIdentation;
    private LFO _lfo;
    private LFOData _lfoData;
    private ListData _listData;
    private ListTables _listTables;
    private boolean _registered;
    private StyleSheet _styleSheet;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public HWPFList(boolean z4, StyleSheet styleSheet) {
        this._ignoreLogicalLeftIdentation = false;
        this._listData = new ListData((int) (Math.random() * System.currentTimeMillis()), z4);
        LFO lfo = new LFO();
        this._lfo = lfo;
        lfo.setLsid(this._listData.getLsid());
        this._lfoData = new LFOData();
        this._styleSheet = styleSheet;
    }

    @Internal
    public LFO getLFO() {
        return this._lfo;
    }

    @Internal
    public LFOData getLFOData() {
        return this._lfoData;
    }

    @Internal
    public ListLevel getLVL(char c6) {
        if (c6 < this._listData.numLevels()) {
            return this._listData.getLevels()[c6];
        }
        StringBuilder sbG = f.g(c6, "Required level ", " is more than number of level for list (");
        sbG.append(this._listData.numLevels());
        sbG.append(")");
        throw new IllegalArgumentException(sbG.toString());
    }

    @Internal
    public ListData getListData() {
        return this._listData;
    }

    public int getLsid() {
        return this._lfo.getLsid();
    }

    public int getNumberFormat(char c6) {
        return getLVL(c6).getNumberFormat();
    }

    public String getNumberText(char c6) {
        return getLVL(c6).getNumberText();
    }

    public int getStartAt(char c6) {
        return isStartAtOverriden(c6) ? this._lfoData.getRgLfoLvl()[c6].getIStartAt() : getLVL(c6).getStartAt();
    }

    public byte getTypeOfCharFollowingTheNumber(char c6) {
        return getLVL(c6).getTypeOfCharFollowingTheNumber();
    }

    public boolean isIgnoreLogicalLeftIdentation() {
        return this._ignoreLogicalLeftIdentation;
    }

    public boolean isStartAtOverriden(char c6) {
        ListFormatOverrideLevel listFormatOverrideLevel = this._lfoData.getRgLfoLvl().length > c6 ? this._lfoData.getRgLfoLvl()[c6] : null;
        return (listFormatOverrideLevel == null || listFormatOverrideLevel.getIStartAt() == 0 || listFormatOverrideLevel.isFormatting()) ? false : true;
    }

    public void setIgnoreLogicalLeftIdentation(boolean z4) {
        this._ignoreLogicalLeftIdentation = z4;
    }

    public void setLevelNumberProperties(int i10, CharacterProperties characterProperties) {
        this._listData.getLevel(i10).setNumberProperties(CharacterSprmCompressor.compressCharacterProperty(characterProperties, this._styleSheet.getCharacterStyle(this._listData.getLevelStyle(i10))));
    }

    public void setLevelParagraphProperties(int i10, ParagraphProperties paragraphProperties) {
        this._listData.getLevel(i10).setLevelProperties(ParagraphSprmCompressor.compressParagraphProperty(paragraphProperties, this._styleSheet.getParagraphStyle(this._listData.getLevelStyle(i10))));
    }

    public void setLevelStyle(int i10, int i11) {
        this._listData.setLevelStyle(i10, i11);
    }

    public HWPFList(StyleSheet styleSheet, ListTables listTables, int i10) {
        this._ignoreLogicalLeftIdentation = false;
        this._listTables = listTables;
        this._styleSheet = styleSheet;
        this._registered = true;
        if (i10 != 0 && i10 != 63489) {
            if (1 <= i10 && i10 <= 2046) {
                this._lfo = listTables.getLfo(i10);
                this._lfoData = listTables.getLfoData(i10);
            } else if (63490 <= i10 && i10 <= 65535) {
                int i11 = i10 ^ 65535;
                this._lfo = listTables.getLfo(i11);
                this._lfoData = listTables.getLfoData(i11);
                this._ignoreLogicalLeftIdentation = true;
            } else {
                throw new IllegalArgumentException(C0644w3.i("Incorrect ilfo: ", i10));
            }
            this._listData = listTables.getListData(this._lfo.getLsid());
            return;
        }
        throw new IllegalArgumentException("Paragraph not in list");
    }
}
