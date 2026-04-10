package q4;

import android.content.ContentValues;
import android.net.Uri;

/* JADX INFO: renamed from: q4.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3179c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ContentValues f27615a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Uri f27616c;
    public boolean d;

    public static C3179c a(long j10, String str, String str2, String str3, String str4, boolean z4) {
        C3179c c3179c = new C3179c();
        c3179c.b = str3;
        c3179c.d = z4;
        ContentValues contentValues = new ContentValues();
        c3179c.f27615a = contentValues;
        contentValues.put("_data", str3);
        c3179c.f27615a.put("_id", Long.valueOf(j10));
        c3179c.f27615a.put("_display_name", str);
        c3179c.f27615a.put("bucket_id", str2);
        c3179c.f27615a.put("mime_type", str4);
        return c3179c;
    }
}
