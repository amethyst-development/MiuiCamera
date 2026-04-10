package Bj;

import A.M;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.apache.xmlbeans.XmlString;

/* JADX INFO: loaded from: classes8.dex */
public interface c extends XmlString {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final SchemaType f1297A = (SchemaType) M.i(c.class, "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707", "stinsetmode3b89type");

    public static final class a extends StringEnumAbstractBase {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final StringEnumAbstractBase.Table f1298a = new StringEnumAbstractBase.Table(new a[]{new a(TtmlNode.TEXT_EMPHASIS_AUTO, 1), new a("custom", 2)});
    }

    static {
        StringEnumAbstractBase.Table table = a.f1298a;
    }
}
