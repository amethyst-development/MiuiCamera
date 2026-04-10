package org.apache.poi.hdf.model;

import java.io.IOException;
import java.io.InputStream;
import org.apache.poi.hdf.event.EventBridge;
import org.apache.poi.hdf.event.HDFParsingListener;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public final class HDFDocument {
    HDFObjectModel _model;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public HDFDocument(InputStream inputStream, HDFParsingListener hDFParsingListener) throws IOException {
        new HDFObjectFactory(inputStream, new EventBridge(hDFParsingListener));
    }

    public HDFDocument(InputStream inputStream) throws IOException {
        HDFObjectModel hDFObjectModel = new HDFObjectModel();
        this._model = hDFObjectModel;
        new HDFObjectFactory(inputStream, hDFObjectModel);
    }
}
