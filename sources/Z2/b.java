package Z2;

import A.C0542c0;
import A.N;
import A.W;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import com.android.camera.db.greendao.InnerTaskDao;
import com.android.camera.db.greendao.SaveTaskDao;
import com.android.camera.log.Log;
import fj.AbstractC2614a;
import ij.e;
import java.io.Serializable;
import java.util.HashMap;
import m0.C2939a;
import m0.C2940b;
import o5.C3085a;

/* JADX INFO: loaded from: classes2.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10412a = 0;
    public Serializable b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f10413c;
    public Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ b() {
    }

    public AbstractC2614a c(Class cls) {
        AbstractC2614a abstractC2614a = (AbstractC2614a) ((HashMap) this.b).get(cls);
        if (abstractC2614a != null) {
            return abstractC2614a;
        }
        throw new fj.c(W.c(cls, "No DAO registered for "));
    }

    public long e(Object obj) {
        long jG;
        AbstractC2614a abstractC2614aC = c(obj.getClass());
        e eVar = abstractC2614aC.f22187f;
        if (eVar.e == null) {
            String str = eVar.b;
            String[] strArr = eVar.f22819c;
            int i10 = ij.d.f22817a;
            StringBuilder sbI = N.i("INSERT OR REPLACE INTO \"", str, "\" (");
            int length = strArr.length;
            for (int i11 = 0; i11 < length; i11++) {
                sbI.append('\"');
                sbI.append(strArr[i11]);
                sbI.append('\"');
                if (i11 < length - 1) {
                    sbI.append(',');
                }
            }
            sbI.append(") VALUES (");
            int length2 = strArr.length;
            for (int i12 = 0; i12 < length2; i12++) {
                if (i12 < length2 - 1) {
                    sbI.append("?,");
                } else {
                    sbI.append('?');
                }
            }
            sbI.append(')');
            SQLiteStatement sQLiteStatementCompileStatement = ((SQLiteDatabase) eVar.f22818a.f4066a).compileStatement(sbI.toString());
            C3085a c3085a = new C3085a(sQLiteStatementCompileStatement);
            synchronized (eVar) {
                try {
                    if (eVar.e == null) {
                        eVar.e = c3085a;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (eVar.e != c3085a) {
                sQLiteStatementCompileStatement.close();
            }
        }
        C3085a c3085a2 = eVar.e;
        Ja.b bVar = abstractC2614aC.b;
        if (((SQLiteDatabase) bVar.f4066a).isDbLockedByCurrentThread()) {
            jG = abstractC2614aC.g(obj, c3085a2);
        } else {
            ((SQLiteDatabase) bVar.f4066a).beginTransaction();
            try {
                long jG2 = abstractC2614aC.g(obj, c3085a2);
                ((SQLiteDatabase) bVar.f4066a).setTransactionSuccessful();
                bVar.a();
                jG = jG2;
            } catch (Throwable th3) {
                bVar.a();
                throw th3;
            }
        }
        if (jG != -1) {
            abstractC2614aC.b(abstractC2614aC.o(jG, obj), obj, true);
        } else {
            Log.w("greenDAO", "Could not insert row (executeInsert returned -1)", new Object[0]);
        }
        return jG;
    }

    public void f(C2940b c2940b) {
        AbstractC2614a abstractC2614aC = c(C2940b.class);
        abstractC2614aC.a();
        e eVar = abstractC2614aC.f22187f;
        if (eVar.f22820f == null) {
            String str = eVar.b;
            String[] strArr = eVar.f22819c;
            String[] strArr2 = eVar.d;
            int i10 = ij.d.f22817a;
            String strH = C0542c0.h('\"', "\"", str);
            StringBuilder sbI = N.i("UPDATE ", strH, " SET ");
            for (int i11 = 0; i11 < strArr.length; i11++) {
                String str2 = strArr[i11];
                sbI.append('\"');
                sbI.append(str2);
                sbI.append("\"=?");
                if (i11 < strArr.length - 1) {
                    sbI.append(',');
                }
            }
            sbI.append(" WHERE ");
            ij.d.a(sbI, strH, strArr2);
            SQLiteStatement sQLiteStatementCompileStatement = ((SQLiteDatabase) eVar.f22818a.f4066a).compileStatement(sbI.toString());
            C3085a c3085a = new C3085a(sQLiteStatementCompileStatement);
            synchronized (eVar) {
                try {
                    if (eVar.f22820f == null) {
                        eVar.f22820f = c3085a;
                    }
                } finally {
                }
            }
            if (eVar.f22820f != c3085a) {
                sQLiteStatementCompileStatement.close();
            }
        }
        C3085a c3085a2 = eVar.f22820f;
        if (((SQLiteDatabase) abstractC2614aC.b.f4066a).isDbLockedByCurrentThread()) {
            synchronized (c3085a2) {
                if (abstractC2614aC.f22186c) {
                    abstractC2614aC.m(c2940b, (SQLiteStatement) c3085a2.f27113a);
                } else {
                    abstractC2614aC.n(c2940b, c3085a2);
                }
            }
            return;
        }
        ((SQLiteDatabase) abstractC2614aC.b.f4066a).beginTransaction();
        try {
            synchronized (c3085a2) {
                abstractC2614aC.n(c2940b, c3085a2);
            }
            ((SQLiteDatabase) abstractC2614aC.b.f4066a).setTransactionSuccessful();
        } finally {
            abstractC2614aC.b.a();
        }
    }

    public String toString() {
        switch (this.f10412a) {
            case 0:
                StringBuilder sb2 = new StringBuilder("Resource{id=0, parent=0, category=0, type='");
                sb2.append((String) this.b);
                sb2.append("', label='");
                return W.h(sb2, (String) this.f10413c, "'}");
            default:
                return super.toString();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public b(HashMap map) {
        HashMap map2 = new HashMap();
        this.b = map2;
        ij.a aVar = (ij.a) map.get(SaveTaskDao.class);
        aVar.getClass();
        ij.a aVar2 = new ij.a(aVar);
        aVar2.a();
        ij.a aVar3 = (ij.a) map.get(InnerTaskDao.class);
        aVar3.getClass();
        ij.a aVar4 = new ij.a(aVar3);
        aVar4.a();
        SaveTaskDao saveTaskDao = new SaveTaskDao(aVar2);
        this.f10413c = saveTaskDao;
        InnerTaskDao innerTaskDao = new InnerTaskDao(aVar4);
        this.d = innerTaskDao;
        map2.put(C2940b.class, saveTaskDao);
        map2.put(C2939a.class, innerTaskDao);
    }
}
