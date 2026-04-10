package org.apache.poi.hdf.model.hdftypes;

import org.apache.poi.hdf.model.hdftypes.definitions.SEPAbstractType;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public final class SectionProperties extends SEPAbstractType implements HDFType {
    public SectionProperties() {
        setBkc((byte) 2);
        setDyaPgn(720);
        setDxaPgn(720);
        setFEndNote(true);
        setFEvenlySpaced(true);
        setXaPage(12240);
        setYaPage(15840);
        setDyaHdrTop(720);
        setDyaHdrBottom(720);
        setDmOrientPage((byte) 1);
        setDxaColumns(720);
        setDyaTop(1440);
        setDxaLeft(1800);
        setDyaBottom(1440);
        setDxaRight(1800);
        setPgnStart(1);
    }
}
