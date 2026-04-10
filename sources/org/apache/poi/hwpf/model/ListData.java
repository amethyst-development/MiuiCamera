package org.apache.poi.hwpf.model;

import java.util.Arrays;
import org.apache.poi.hssf.record.EscherAggregate;
import org.apache.poi.util.Internal;

/* JADX INFO: loaded from: classes7.dex */
@Internal
public final class ListData {
    private ListLevel[] _levels;
    private LSTF _lstf;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ListData(byte[] bArr, int i10) {
        LSTF lstf = new LSTF(bArr, i10);
        this._lstf = lstf;
        if (lstf.isFSimpleList()) {
            this._levels = new ListLevel[1];
        } else {
            this._levels = new ListLevel[9];
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ListData.class != obj.getClass()) {
            return false;
        }
        ListData listData = (ListData) obj;
        if (!Arrays.equals(this._levels, listData._levels)) {
            return false;
        }
        LSTF lstf = this._lstf;
        if (lstf == null) {
            if (listData._lstf != null) {
                return false;
            }
        } else if (!lstf.equals(listData._lstf)) {
            return false;
        }
        return true;
    }

    public ListLevel getLevel(int i10) {
        return this._levels[i10 - 1];
    }

    public int getLevelStyle(int i10) {
        return this._lstf.getRgistdPara()[i10];
    }

    public ListLevel[] getLevels() {
        return this._levels;
    }

    public int getLsid() {
        return this._lstf.getLsid();
    }

    public int hashCode() {
        int iHashCode = (Arrays.hashCode(this._levels) + 31) * 31;
        LSTF lstf = this._lstf;
        return iHashCode + (lstf == null ? 0 : lstf.hashCode());
    }

    public int numLevels() {
        return this._levels.length;
    }

    public int resetListID() {
        this._lstf.setLsid((int) (Math.random() * System.currentTimeMillis()));
        return this._lstf.getLsid();
    }

    public void setLevel(int i10, ListLevel listLevel) {
        this._levels[i10] = listLevel;
    }

    public void setLevelStyle(int i10, int i11) {
        this._lstf.getRgistdPara()[i10] = (short) i11;
    }

    public byte[] toByteArray() {
        return this._lstf.serialize();
    }

    public ListData(int i10, boolean z4) {
        LSTF lstf = new LSTF();
        this._lstf = lstf;
        lstf.setLsid(i10);
        this._lstf.setRgistdPara(new short[9]);
        Arrays.fill(this._lstf.getRgistdPara(), EscherAggregate.ST_NIL);
        this._levels = new ListLevel[9];
        int i11 = 0;
        while (true) {
            ListLevel[] listLevelArr = this._levels;
            if (i11 >= listLevelArr.length) {
                return;
            }
            listLevelArr[i11] = new ListLevel(i11, z4);
            i11++;
        }
    }
}
