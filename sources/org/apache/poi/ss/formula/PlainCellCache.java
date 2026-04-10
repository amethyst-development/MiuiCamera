package org.apache.poi.ss.formula;

import java.util.HashMap;
import java.util.Map;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: loaded from: classes7.dex */
final class PlainCellCache {
    private Map<Loc, PlainValueCellCacheEntry> _plainValueEntriesByLoc = new HashMap();

    public void clear() {
        this._plainValueEntriesByLoc.clear();
    }

    public PlainValueCellCacheEntry get(Loc loc) {
        return this._plainValueEntriesByLoc.get(loc);
    }

    public void put(Loc loc, PlainValueCellCacheEntry plainValueCellCacheEntry) {
        this._plainValueEntriesByLoc.put(loc, plainValueCellCacheEntry);
    }

    public void remove(Loc loc) {
        this._plainValueEntriesByLoc.remove(loc);
    }

    public static final class Loc {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private final long _bookSheetColumn;
        private final int _rowIndex;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public Loc(int i10, int i11, int i12, int i13) {
            this._bookSheetColumn = toBookSheetColumn(i10, i11, i13);
            this._rowIndex = i12;
        }

        public static long toBookSheetColumn(int i10, int i11, int i12) {
            return ((((long) i10) & WebSocketProtocol.PAYLOAD_SHORT_MAX) << 48) + ((((long) i11) & WebSocketProtocol.PAYLOAD_SHORT_MAX) << 32) + (((long) i12) & WebSocketProtocol.PAYLOAD_SHORT_MAX);
        }

        public boolean equals(Object obj) {
            Loc loc = (Loc) obj;
            return this._bookSheetColumn == loc._bookSheetColumn && this._rowIndex == loc._rowIndex;
        }

        public int getBookIndex() {
            return (int) ((this._bookSheetColumn >> 48) & WebSocketProtocol.PAYLOAD_SHORT_MAX);
        }

        public int getColumnIndex() {
            return (int) (this._bookSheetColumn & WebSocketProtocol.PAYLOAD_SHORT_MAX);
        }

        public int getRowIndex() {
            return this._rowIndex;
        }

        public int getSheetIndex() {
            return (int) ((this._bookSheetColumn >> 32) & WebSocketProtocol.PAYLOAD_SHORT_MAX);
        }

        public int hashCode() {
            long j10 = this._bookSheetColumn;
            return (this._rowIndex * 17) + ((int) (j10 ^ (j10 >>> 32)));
        }

        public Loc(long j10, int i10) {
            this._bookSheetColumn = j10;
            this._rowIndex = i10;
        }
    }
}
