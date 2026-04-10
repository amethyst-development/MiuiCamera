package org.apache.poi;

/* JADX INFO: loaded from: classes7.dex */
public abstract class POIXMLRelation {
    private Class<? extends POIXMLDocumentPart> _cls;
    protected String _defaultName;
    protected String _relation;
    protected String _type;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public POIXMLRelation(String str, String str2, String str3, Class<? extends POIXMLDocumentPart> cls) {
        this._type = str;
        this._relation = str2;
        this._defaultName = str3;
        this._cls = cls;
    }

    public String getContentType() {
        return this._type;
    }

    public String getDefaultFileName() {
        return this._defaultName;
    }

    public String getFileName(int i10) {
        return this._defaultName.indexOf("#") == -1 ? getDefaultFileName() : this._defaultName.replace("#", Integer.toString(i10));
    }

    public String getRelation() {
        return this._relation;
    }

    public Class<? extends POIXMLDocumentPart> getRelationClass() {
        return this._cls;
    }

    public POIXMLRelation(String str, String str2, String str3) {
        this(str, str2, str3, null);
    }
}
