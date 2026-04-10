package fj;

import A.W;
import android.database.CrossProcessCursor;
import android.database.Cursor;
import android.database.CursorWindow;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import com.android.camera.log.Log;
import ij.e;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Objects;
import m0.C2940b;
import o5.C3085a;

/* JADX INFO: renamed from: fj.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractC2614a<T, K> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ij.a f22185a;
    public final Ja.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f22186c;
    public final hj.a<K, T> d;
    public final hj.b<T> e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e f22187f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f22188g;

    public AbstractC2614a(ij.a aVar) {
        this.f22185a = aVar;
        Ja.b bVar = aVar.f22805a;
        this.b = bVar;
        this.f22186c = Objects.nonNull((SQLiteDatabase) bVar.f4066a);
        hj.b<T> bVar2 = (hj.a<K, T>) aVar.f22810i;
        this.d = bVar2;
        if (bVar2 instanceof hj.b) {
            this.e = bVar2;
        } else {
            this.e = null;
        }
        this.f22187f = aVar.f22809h;
        d dVar = aVar.f22807f;
        this.f22188g = dVar != null ? dVar.f22190a : -1;
    }

    public static void e(Object obj, C3085a c3085a) {
        if (obj instanceof Long) {
            c3085a.a(1, ((Long) obj).longValue());
        } else {
            c3085a.b(1, obj.toString());
        }
        ((SQLiteStatement) c3085a.f27113a).execute();
    }

    public final void a() {
        ij.a aVar = this.f22185a;
        if (aVar.e.length == 1) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this);
        sb2.append(" (");
        throw new c(W.h(sb2, aVar.b, ") does not have a single-column primary key"));
    }

    public final void b(K k10, T t10, boolean z4) {
        hj.a<K, T> aVar = this.d;
        if (aVar == null || k10 == null) {
            return;
        }
        if (z4) {
            aVar.put(k10, t10);
        } else {
            aVar.b(k10, t10);
        }
    }

    public abstract void c(SQLiteStatement sQLiteStatement, T t10);

    public abstract void d(Object obj, C3085a c3085a);

    public abstract Long f(Object obj);

    public final long g(T t10, C3085a c3085a) {
        synchronized (c3085a) {
            try {
                if (!this.f22186c) {
                    d(t10, c3085a);
                    return ((SQLiteStatement) c3085a.f27113a).executeInsert();
                }
                SQLiteStatement sQLiteStatement = (SQLiteStatement) c3085a.f27113a;
                c(sQLiteStatement, t10);
                return sQLiteStatement.executeInsert();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ArrayList h(Cursor cursor) {
        CursorWindow window;
        boolean z4;
        int count = cursor.getCount();
        if (count == 0) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList(count);
        if (cursor instanceof CrossProcessCursor) {
            window = ((CrossProcessCursor) cursor).getWindow();
            if (window != null) {
                if (window.getNumRows() == count) {
                    cursor = new ij.b(window);
                    z4 = true;
                } else {
                    Log.d("greenDAO", "Window vs. result size: " + window.getNumRows() + "/" + count, new Object[0]);
                }
            }
            if (cursor.moveToFirst()) {
                hj.a<K, T> aVar = this.d;
                if (aVar != null) {
                    aVar.lock();
                    aVar.a(count);
                }
                try {
                    if (z4 || window == null || aVar == null) {
                        do {
                            arrayList.add(j(cursor, false));
                        } while (cursor.moveToNext());
                    } else {
                        i(cursor, window, arrayList);
                    }
                    if (aVar != null) {
                        aVar.unlock();
                    }
                } catch (Throwable th2) {
                    if (aVar != null) {
                        aVar.unlock();
                    }
                    throw th2;
                }
            }
            return arrayList;
        }
        window = null;
        z4 = false;
        if (cursor.moveToFirst()) {
        }
        return arrayList;
    }

    public final void i(Cursor cursor, CursorWindow cursorWindow, ArrayList arrayList) {
        CursorWindow window;
        int numRows = cursorWindow.getNumRows() + cursorWindow.getStartPosition();
        int i10 = 0;
        while (true) {
            arrayList.add(j(cursor, false));
            if (i10 + 1 >= numRows) {
                hj.a<K, T> aVar = this.d;
                aVar.unlock();
                try {
                    if (cursor.moveToNext()) {
                        window = ((CrossProcessCursor) cursor).getWindow();
                    } else {
                        aVar.lock();
                        window = null;
                    }
                    if (window == null) {
                        return;
                    }
                    numRows = window.getNumRows() + window.getStartPosition();
                } finally {
                    aVar.lock();
                }
            } else if (!cursor.moveToNext()) {
                return;
            }
            i10 += 2;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: hj.b */
    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: fj.a<T, K> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final Object j(Cursor cursor, boolean z4) {
        Object objD;
        hj.b<T> bVar = this.e;
        if (bVar == 0) {
            hj.a<K, T> aVar = this.d;
            if (aVar == null) {
                return k(cursor);
            }
            Long l8 = l(cursor);
            Object objC = z4 ? aVar.get(l8) : aVar.c(l8);
            if (objC != null) {
                return objC;
            }
            Object objK = k(cursor);
            b(l8, objK, z4);
            return objK;
        }
        long j10 = cursor.getLong(this.f22188g);
        ij.c<Reference<T>> cVar = bVar.f22513a;
        if (z4) {
            objD = bVar.d(j10);
        } else {
            Reference<T> referenceA = cVar.a(j10);
            objD = referenceA != null ? referenceA.get() : null;
        }
        if (objD != null) {
            return objD;
        }
        Object objK2 = k(cursor);
        if (z4) {
            bVar.e(j10, objK2);
        } else {
            cVar.b(j10, new WeakReference(objK2));
        }
        return objK2;
    }

    public abstract Object k(Cursor cursor);

    public abstract Long l(Cursor cursor);

    public final void m(C2940b c2940b, SQLiteStatement sQLiteStatement) {
        c(sQLiteStatement, c2940b);
        int length = this.f22185a.d.length + 1;
        Long lF = f(c2940b);
        if (lF != null) {
            sQLiteStatement.bindLong(length, lF.longValue());
        } else {
            if (lF == null) {
                throw new c("Cannot update entity without key - was it inserted before?");
            }
            sQLiteStatement.bindString(length, lF.toString());
        }
        sQLiteStatement.execute();
        b(lF, c2940b, true);
    }

    public final void n(C2940b c2940b, C3085a c3085a) {
        d(c2940b, c3085a);
        int length = this.f22185a.d.length + 1;
        Long lF = f(c2940b);
        if (lF != null) {
            c3085a.a(length, lF.longValue());
        } else {
            if (lF == null) {
                throw new c("Cannot update entity without key - was it inserted before?");
            }
            c3085a.b(length, lF.toString());
        }
        ((SQLiteStatement) c3085a.f27113a).execute();
        b(lF, c2940b, true);
    }

    public abstract Long o(long j10, Object obj);
}
