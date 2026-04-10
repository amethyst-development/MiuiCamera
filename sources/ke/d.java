package ke;

import android.database.Cursor;
import com.google.android.exoplayer2.text.ttml.TtmlNode;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f23330a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f23331c;
    public final String d;
    public final String e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f23332f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f23333g;

    public d(Cursor cursor) {
        this.f23330a = cursor.getInt(cursor.getColumnIndex(TtmlNode.ATTR_ID));
        this.b = cursor.getString(cursor.getColumnIndex("url"));
        this.f23331c = cursor.getString(cursor.getColumnIndex("etag"));
        this.d = cursor.getString(cursor.getColumnIndex("parent_path"));
        this.e = cursor.getString(cursor.getColumnIndex("filename"));
        this.f23332f = cursor.getInt(cursor.getColumnIndex("task_only_parent_path")) == 1;
        this.f23333g = cursor.getInt(cursor.getColumnIndex("chunked")) == 1;
    }
}
