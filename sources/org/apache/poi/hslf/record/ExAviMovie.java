package org.apache.poi.hslf.record;

/* JADX INFO: loaded from: classes7.dex */
public final class ExAviMovie extends ExMCIMovie {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ExAviMovie(byte[] bArr, int i10, int i11) {
        super(bArr, i10, i11);
    }

    @Override // org.apache.poi.hslf.record.ExMCIMovie, org.apache.poi.hslf.record.Record
    public long getRecordType() {
        return RecordTypes.ExAviMovie.typeID;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public ExAviMovie() {
    }
}
