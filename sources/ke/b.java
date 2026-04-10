package ke;

import android.database.Cursor;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f23322a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f23323c;
    public final long d;

    public b(Cursor cursor) {
        this.f23322a = cursor.getInt(cursor.getColumnIndex("breakpoint_id"));
        this.b = cursor.getInt(cursor.getColumnIndex("start_offset"));
        this.f23323c = cursor.getInt(cursor.getColumnIndex("content_length"));
        this.d = cursor.getInt(cursor.getColumnIndex("current_offset"));
    }
}
