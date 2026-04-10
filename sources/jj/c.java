package jj;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import fj.AbstractC2614a;

/* JADX INFO: loaded from: classes7.dex */
public final class c<T> extends a<Object> {
    public c() {
        throw null;
    }

    public final T a() {
        T t10;
        if (Thread.currentThread() != this.e) {
            throw new fj.c("Method may be called only in owner thread, use forCurrentThread to get an instance for this thread");
        }
        Cursor cursorRawQuery = ((SQLiteDatabase) this.f23113a.b.f4066a).rawQuery(this.f23114c, this.d);
        AbstractC2614a abstractC2614a = (AbstractC2614a) this.b.b;
        abstractC2614a.getClass();
        try {
            if (!cursorRawQuery.moveToFirst()) {
                t10 = null;
            } else {
                if (!cursorRawQuery.isLast()) {
                    throw new fj.c("Expected unique result, but count was " + cursorRawQuery.getCount());
                }
                t10 = (T) abstractC2614a.j(cursorRawQuery, true);
            }
            return t10;
        } finally {
            cursorRawQuery.close();
        }
    }
}
