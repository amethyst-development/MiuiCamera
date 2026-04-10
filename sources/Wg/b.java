package Wg;

import A.C0542c0;
import Bf.InterfaceC0749b;
import Xe.w;
import android.app.Application;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteFullException;
import android.database.sqlite.SQLiteStatement;
import com.android.camera.db.greendao.InnerTaskDao;
import com.android.camera.db.greendao.SaveTaskDao;
import com.android.camera.log.Log;
import com.xiaomi.camera.basic.Global;
import fj.AbstractC2614a;
import g9.f;
import i9.AbstractC2763a;
import ij.d;
import ij.e;
import j9.C2807a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.l;
import l0.C2861a;
import l9.C2895a;
import m0.C2940b;
import n0.C2992a;
import o5.C3085a;
import sf.InterfaceC3332d;

/* JADX INFO: loaded from: classes6.dex */
public abstract class b {
    public static void A(C2940b c2940b) {
        try {
            t().f(c2940b);
        } catch (SQLiteFullException e) {
            Log.e("DbItemBase", "updateItemThroughDb: failed, e = " + e.getMessage(), new Object[0]);
        }
    }

    public static Z2.b t() {
        if (C2861a.d == null) {
            Application application = Global.getApplication();
            if (C2861a.d == null) {
                C2861a c2861a = new C2861a();
                c2861a.f23423c = application;
                C2861a.d = c2861a;
            }
        }
        C2861a c2861a2 = C2861a.d;
        if (c2861a2.b == null) {
            if (c2861a2.f23422a == null) {
                if (c2861a2.f23423c == null) {
                    c2861a2.f23423c = Global.getApplication();
                }
                Ja.b bVar = new Ja.b(new C2992a.C0353a(c2861a2.f23423c, "camera1.db", null, 9).getWritableDatabase());
                C2992a c2992a = new C2992a(bVar);
                ij.a aVar = new ij.a(bVar, SaveTaskDao.class);
                HashMap map = (HashMap) c2992a.b;
                map.put(SaveTaskDao.class, aVar);
                map.put(InnerTaskDao.class, new ij.a(bVar, InnerTaskDao.class));
                c2861a2.f23422a = c2992a;
            }
            C2992a c2992a2 = c2861a2.f23422a;
            c2861a2.f23422a = c2992a2;
            c2861a2.b = new Z2.b((HashMap) c2992a2.b);
        }
        return c2861a2.b;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public static void y(Object obj) {
        Z2.b bVarT = t();
        bVarT.getClass();
        AbstractC2614a abstractC2614aC = bVarT.c(obj.getClass());
        abstractC2614aC.a();
        Object objF = abstractC2614aC.f(obj);
        if (objF == null) {
            throw new fj.c("Entity has no key");
        }
        abstractC2614aC.a();
        e eVar = abstractC2614aC.f22187f;
        if (eVar.f22821g == null) {
            String str = eVar.b;
            String[] strArr = eVar.d;
            int i10 = d.f22817a;
            String strH = C0542c0.h('\"', "\"", str);
            StringBuilder sb2 = new StringBuilder("DELETE FROM ");
            sb2.append(strH);
            if (strArr != null && strArr.length > 0) {
                sb2.append(" WHERE ");
                d.a(sb2, strH, strArr);
            }
            SQLiteStatement sQLiteStatementCompileStatement = ((SQLiteDatabase) eVar.f22818a.f4066a).compileStatement(sb2.toString());
            C3085a c3085a = new C3085a(sQLiteStatementCompileStatement);
            synchronized (eVar) {
                try {
                    if (eVar.f22821g == null) {
                        eVar.f22821g = c3085a;
                    }
                } finally {
                }
            }
            if (eVar.f22821g != c3085a) {
                sQLiteStatementCompileStatement.close();
            }
        }
        C3085a c3085a2 = eVar.f22821g;
        if (((SQLiteDatabase) abstractC2614aC.b.f4066a).isDbLockedByCurrentThread()) {
            synchronized (c3085a2) {
                AbstractC2614a.e(objF, c3085a2);
            }
        } else {
            ((SQLiteDatabase) abstractC2614aC.b.f4066a).beginTransaction();
            try {
                synchronized (c3085a2) {
                    AbstractC2614a.e(objF, c3085a2);
                }
                ((SQLiteDatabase) abstractC2614aC.b.f4066a).setTransactionSuccessful();
            } finally {
                abstractC2614aC.b.a();
            }
        }
        hj.a<K, T> aVar = abstractC2614aC.d;
        if (aVar != 0) {
            aVar.remove((K) objF);
        }
    }

    public abstract String a(String str);

    public abstract void b(f fVar);

    public abstract void c(C2807a c2807a);

    public abstract void d(C2895a c2895a);

    public abstract void e(byte[] bArr);

    public abstract boolean f(String str, String str2);

    public abstract void g();

    public abstract void h(InterfaceC0749b interfaceC0749b);

    public abstract void i(String str);

    public abstract void j(InterfaceC0749b interfaceC0749b, InterfaceC0749b interfaceC0749b2);

    public abstract List k(Object obj);

    public abstract Object l(Class cls, Object obj);

    public abstract void m(AbstractC2763a abstractC2763a);

    public abstract void n();

    public abstract Object o(Object obj);

    public void p(Object obj) {
        try {
            t().e(o(obj));
        } catch (SQLiteFullException e) {
            Log.e("DbItemBase", "insertOrReplace: failed, e = " + e.getMessage(), new Object[0]);
        }
    }

    public abstract void q();

    public ArrayList r() {
        try {
            AbstractC2614a abstractC2614aS = s();
            Ja.b bVar = abstractC2614aS.b;
            e eVar = abstractC2614aS.f22187f;
            if (eVar.f22822h == null) {
                eVar.f22822h = d.b(eVar.b, eVar.f22819c);
            }
            Cursor cursorRawQuery = ((SQLiteDatabase) bVar.f4066a).rawQuery(eVar.f22822h, null);
            try {
                return abstractC2614aS.h(cursorRawQuery);
            } finally {
                cursorRawQuery.close();
            }
        } catch (Exception unused) {
            Log.w("DbItemBase", "getAllItems: failed", new Object[0]);
            return null;
        }
    }

    public abstract AbstractC2614a s();

    public String u(Class tClass) {
        l.f(tClass, "tClass");
        return null;
    }

    public abstract Pg.a v(InterfaceC3332d interfaceC3332d, Object obj);

    public abstract void w(AbstractC2763a abstractC2763a);

    public List x(Integer num) {
        return w.f10168a;
    }

    public void z(InterfaceC0749b member, Collection collection) {
        l.f(member, "member");
        member.N(collection);
    }
}
