package org.apache.poi.hdf.extractor;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public final class TableRow {
    ArrayList _cells;
    TAP _descriptor;

    public TableRow(ArrayList arrayList, TAP tap) {
        this._cells = arrayList;
        this._descriptor = tap;
    }

    public ArrayList getCells() {
        return this._cells;
    }

    public TAP getTAP() {
        return this._descriptor;
    }
}
