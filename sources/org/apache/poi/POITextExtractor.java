package org.apache.poi;

/* JADX INFO: loaded from: classes7.dex */
public abstract class POITextExtractor {
    protected POIDocument document;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public POITextExtractor(POIDocument pOIDocument) {
        this.document = pOIDocument;
    }

    public abstract POITextExtractor getMetadataTextExtractor();

    public abstract String getText();

    public POITextExtractor(POITextExtractor pOITextExtractor) {
        this.document = pOITextExtractor.document;
    }
}
