package i;

import androidx.exifinterface.media.ExifInterface;
import h.C2661c;
import java.util.HashMap;
import java.util.regex.Pattern;
import k.C2824a;
import org.apache.poi.hssf.record.BOFRecord;
import org.apache.poi.openxml4j.opc.ContentTypes;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: renamed from: i.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2740q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HashMap f22552a;
    public HashMap b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public HashMap f22553c;
    public Pattern d;

    /* JADX INFO: renamed from: i.q$a */
    public class a implements l.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f22554a;
        public final /* synthetic */ String b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f22555c;
        public final /* synthetic */ C2824a d;

        public a(String str, String str2, String str3, C2824a c2824a) {
            this.f22554a = str;
            this.b = str2;
            this.f22555c = str3;
            this.d = c2824a;
        }

        @Override // l.a
        public final String a() {
            return this.f22555c;
        }

        @Override // l.a
        public final C2824a b() {
            return this.d;
        }

        @Override // l.a
        public final String getNamespace() {
            return this.f22554a;
        }

        @Override // l.a
        public final String getPrefix() {
            return this.b;
        }

        public final String toString() {
            return this.b + this.f22555c + " NS(" + this.f22554a + "), FORM (" + this.d + ")";
        }
    }

    public final synchronized l.a a(String str) {
        return (l.a) this.f22553c.get(str);
    }

    public final synchronized String b(String str) {
        return (String) this.f22552a.get(str);
    }

    public final synchronized String c(String str) {
        if (str != null) {
            try {
                if (!str.endsWith(":")) {
                    str = str.concat(":");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return (String) this.b.get(str);
    }

    public final synchronized void d(String str, String str2, String str3, String str4, C2824a c2824a) throws C2661c {
        try {
            C2728e.c(str);
            C2728e.b(str2);
            C2728e.c(str3);
            C2728e.b(str4);
            C2824a c2824a2 = c2824a != null ? new C2824a(C2738o.i(new k.e(c2824a.f23122a), null).f23122a) : new C2824a();
            if (this.d.matcher(str2).find() || this.d.matcher(str4).find()) {
                throw new C2661c("Alias and actual property names must be simple", 102);
            }
            String strB = b(str);
            String strB2 = b(str3);
            if (strB == null) {
                throw new C2661c("Alias namespace is not registered", 101);
            }
            if (strB2 == null) {
                throw new C2661c("Actual namespace is not registered", 101);
            }
            String strConcat = strB.concat(str2);
            if (this.f22553c.containsKey(strConcat)) {
                throw new C2661c("Alias is already existing", 4);
            }
            if (this.f22553c.containsKey(strB2.concat(str4))) {
                throw new C2661c("Actual property is already an alias, use the base property", 4);
            }
            this.f22553c.put(strConcat, new a(str3, strB2, str4, c2824a2));
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized String e(String str, String str2) throws C2661c {
        try {
            C2728e.c(str);
            if (str2 == null || str2.length() == 0) {
                throw new C2661c("Empty prefix", 4);
            }
            if (str2.charAt(str2.length() - 1) != ':') {
                str2 = str2.concat(":");
            }
            if (!C2731h.d(str2.substring(0, str2.length() - 1))) {
                throw new C2661c("The prefix is a bad XML name", 201);
            }
            String str3 = (String) this.f22552a.get(str);
            String str4 = (String) this.b.get(str2);
            if (str3 != null) {
                return str3;
            }
            if (str4 != null) {
                String str5 = str2;
                int i10 = 1;
                while (this.b.containsKey(str5)) {
                    str5 = str2.substring(0, str2.length() - 1) + "_" + i10 + "_:";
                    i10++;
                }
                str2 = str5;
            }
            this.b.put(str2, str);
            this.f22552a.put(str, str2);
            return str2;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void f() throws C2661c {
        C2824a c2824a = new C2824a();
        c2824a.e(BOFRecord.VERSION, true);
        C2824a c2824a2 = new C2824a();
        c2824a2.e(7680, true);
        d("http://ns.adobe.com/xap/1.0/", "Author", "http://purl.org/dc/elements/1.1/", "creator", c2824a);
        d("http://ns.adobe.com/xap/1.0/", "Authors", "http://purl.org/dc/elements/1.1/", "creator", null);
        d("http://ns.adobe.com/xap/1.0/", "Description", "http://purl.org/dc/elements/1.1/", "description", null);
        d("http://ns.adobe.com/xap/1.0/", "Format", "http://purl.org/dc/elements/1.1/", IjkMediaMeta.IJKM_KEY_FORMAT, null);
        d("http://ns.adobe.com/xap/1.0/", "Keywords", "http://purl.org/dc/elements/1.1/", "subject", null);
        d("http://ns.adobe.com/xap/1.0/", "Locale", "http://purl.org/dc/elements/1.1/", IjkMediaMeta.IJKM_KEY_LANGUAGE, null);
        d("http://ns.adobe.com/xap/1.0/", "Title", "http://purl.org/dc/elements/1.1/", "title", null);
        d("http://ns.adobe.com/xap/1.0/rights/", ExifInterface.TAG_COPYRIGHT, "http://purl.org/dc/elements/1.1/", "rights", null);
        d("http://ns.adobe.com/pdf/1.3/", "Author", "http://purl.org/dc/elements/1.1/", "creator", c2824a);
        d("http://ns.adobe.com/pdf/1.3/", "BaseURL", "http://ns.adobe.com/xap/1.0/", "BaseURL", null);
        d("http://ns.adobe.com/pdf/1.3/", "CreationDate", "http://ns.adobe.com/xap/1.0/", "CreateDate", null);
        d("http://ns.adobe.com/pdf/1.3/", "Creator", "http://ns.adobe.com/xap/1.0/", "CreatorTool", null);
        d("http://ns.adobe.com/pdf/1.3/", "ModDate", "http://ns.adobe.com/xap/1.0/", "ModifyDate", null);
        d("http://ns.adobe.com/pdf/1.3/", "Subject", "http://purl.org/dc/elements/1.1/", "description", c2824a2);
        d("http://ns.adobe.com/pdf/1.3/", "Title", "http://purl.org/dc/elements/1.1/", "title", c2824a2);
        d("http://ns.adobe.com/photoshop/1.0/", "Author", "http://purl.org/dc/elements/1.1/", "creator", c2824a);
        d("http://ns.adobe.com/photoshop/1.0/", "Caption", "http://purl.org/dc/elements/1.1/", "description", c2824a2);
        d("http://ns.adobe.com/photoshop/1.0/", ExifInterface.TAG_COPYRIGHT, "http://purl.org/dc/elements/1.1/", "rights", c2824a2);
        d("http://ns.adobe.com/photoshop/1.0/", "Keywords", "http://purl.org/dc/elements/1.1/", "subject", null);
        d("http://ns.adobe.com/photoshop/1.0/", "Marked", "http://ns.adobe.com/xap/1.0/rights/", "Marked", null);
        d("http://ns.adobe.com/photoshop/1.0/", "Title", "http://purl.org/dc/elements/1.1/", "title", c2824a2);
        d("http://ns.adobe.com/photoshop/1.0/", "WebStatement", "http://ns.adobe.com/xap/1.0/rights/", "WebStatement", null);
        d("http://ns.adobe.com/tiff/1.0/", ExifInterface.TAG_ARTIST, "http://purl.org/dc/elements/1.1/", "creator", c2824a);
        d("http://ns.adobe.com/tiff/1.0/", ExifInterface.TAG_COPYRIGHT, "http://purl.org/dc/elements/1.1/", "rights", null);
        d("http://ns.adobe.com/tiff/1.0/", ExifInterface.TAG_DATETIME, "http://ns.adobe.com/xap/1.0/", "ModifyDate", null);
        d("http://ns.adobe.com/tiff/1.0/", ExifInterface.TAG_IMAGE_DESCRIPTION, "http://purl.org/dc/elements/1.1/", "description", null);
        d("http://ns.adobe.com/tiff/1.0/", ExifInterface.TAG_SOFTWARE, "http://ns.adobe.com/xap/1.0/", "CreatorTool", null);
        d("http://ns.adobe.com/png/1.0/", "Author", "http://purl.org/dc/elements/1.1/", "creator", c2824a);
        d("http://ns.adobe.com/png/1.0/", ExifInterface.TAG_COPYRIGHT, "http://purl.org/dc/elements/1.1/", "rights", c2824a2);
        d("http://ns.adobe.com/png/1.0/", "CreationTime", "http://ns.adobe.com/xap/1.0/", "CreateDate", null);
        d("http://ns.adobe.com/png/1.0/", "Description", "http://purl.org/dc/elements/1.1/", "description", c2824a2);
        d("http://ns.adobe.com/png/1.0/", "ModificationTime", "http://ns.adobe.com/xap/1.0/", "ModifyDate", null);
        d("http://ns.adobe.com/png/1.0/", ExifInterface.TAG_SOFTWARE, "http://ns.adobe.com/xap/1.0/", "CreatorTool", null);
        d("http://ns.adobe.com/png/1.0/", "Title", "http://purl.org/dc/elements/1.1/", "title", c2824a2);
    }

    public final void g() throws C2661c {
        e("http://www.w3.org/XML/1998/namespace", "xml");
        e("http://www.w3.org/1999/02/22-rdf-syntax-ns#", "rdf");
        e("http://purl.org/dc/elements/1.1/", "dc");
        e("http://iptc.org/std/Iptc4xmpCore/1.0/xmlns/", "Iptc4xmpCore");
        e("http://iptc.org/std/Iptc4xmpExt/2008-02-29/", "Iptc4xmpExt");
        e("http://ns.adobe.com/DICOM/", "DICOM");
        e("http://ns.useplus.org/ldf/xmp/1.0/", "plus");
        e("adobe:ns:meta/", "x");
        e("http://ns.adobe.com/iX/1.0/", "iX");
        e("http://ns.adobe.com/xap/1.0/", "xmp");
        e("http://ns.adobe.com/xap/1.0/rights/", "xmpRights");
        e("http://ns.adobe.com/xap/1.0/mm/", "xmpMM");
        e("http://ns.adobe.com/xap/1.0/bj/", "xmpBJ");
        e("http://ns.adobe.com/xmp/note/", "xmpNote");
        e("http://ns.adobe.com/pdf/1.3/", "pdf");
        e("http://ns.adobe.com/pdfx/1.3/", "pdfx");
        e("http://www.npes.org/pdfx/ns/id/", "pdfxid");
        e("http://www.aiim.org/pdfa/ns/schema#", "pdfaSchema");
        e("http://www.aiim.org/pdfa/ns/property#", "pdfaProperty");
        e("http://www.aiim.org/pdfa/ns/type#", "pdfaType");
        e("http://www.aiim.org/pdfa/ns/field#", "pdfaField");
        e("http://www.aiim.org/pdfa/ns/id/", "pdfaid");
        e("http://www.aiim.org/pdfa/ns/extension/", "pdfaExtension");
        e("http://ns.adobe.com/photoshop/1.0/", "photoshop");
        e("http://ns.adobe.com/album/1.0/", "album");
        e("http://ns.adobe.com/exif/1.0/", "exif");
        e("http://cipa.jp/exif/1.0/", "exifEX");
        e("http://ns.adobe.com/exif/1.0/aux/", "aux");
        e("http://ns.adobe.com/tiff/1.0/", "tiff");
        e("http://ns.adobe.com/png/1.0/", ContentTypes.EXTENSION_PNG);
        e("http://ns.adobe.com/jpeg/1.0/", ContentTypes.EXTENSION_JPG_2);
        e("http://ns.adobe.com/jp2k/1.0/", "jp2k");
        e("http://ns.adobe.com/camera-raw-settings/1.0/", "crs");
        e("http://ns.adobe.com/StockPhoto/1.0/", "bmsp");
        e("http://ns.adobe.com/creatorAtom/1.0/", "creatorAtom");
        e("http://ns.adobe.com/asf/1.0/", "asf");
        e("http://ns.adobe.com/xmp/wav/1.0/", "wav");
        e("http://ns.adobe.com/bwf/bext/1.0/", "bext");
        e("http://ns.adobe.com/riff/info/", "riffinfo");
        e("http://ns.adobe.com/xmp/1.0/Script/", "xmpScript");
        e("http://ns.adobe.com/TransformXMP/", "txmp");
        e("http://ns.adobe.com/swf/1.0/", "swf");
        e("http://ns.adobe.com/xmp/1.0/DynamicMedia/", "xmpDM");
        e("http://ns.adobe.com/xmp/transient/1.0/", "xmpx");
        e("http://ns.adobe.com/xap/1.0/t/", "xmpT");
        e("http://ns.adobe.com/xap/1.0/t/pg/", "xmpTPg");
        e("http://ns.adobe.com/xap/1.0/g/", "xmpG");
        e("http://ns.adobe.com/xap/1.0/g/img/", "xmpGImg");
        e("http://ns.adobe.com/xap/1.0/sType/Font#", "stFnt");
        e("http://ns.adobe.com/xap/1.0/sType/Dimensions#", "stDim");
        e("http://ns.adobe.com/xap/1.0/sType/ResourceEvent#", "stEvt");
        e("http://ns.adobe.com/xap/1.0/sType/ResourceRef#", "stRef");
        e("http://ns.adobe.com/xap/1.0/sType/Version#", "stVer");
        e("http://ns.adobe.com/xap/1.0/sType/Job#", "stJob");
        e("http://ns.adobe.com/xap/1.0/sType/ManifestItem#", "stMfs");
        e("http://ns.adobe.com/xmp/Identifier/qual/1.0/", "xmpidq");
    }
}
