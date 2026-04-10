package ke;

import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import ie.C2772a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import je.AbstractC2819a;
import le.EnumC2904a;

/* JADX INFO: loaded from: classes6.dex */
public final class f implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SparseArray<c> f23334a;
    public final HashMap<String, String> b;
    public final ArrayList e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f23336f;
    public final SparseArray<AbstractC2819a> d = new SparseArray<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final h f23335c = new h();

    public f(SparseArray sparseArray, ArrayList arrayList, HashMap map) {
        this.f23334a = sparseArray;
        this.f23336f = arrayList;
        this.b = map;
        int size = sparseArray.size();
        this.e = new ArrayList(size);
        for (int i10 = 0; i10 < size; i10++) {
            this.e.add(Integer.valueOf(((c) sparseArray.valueAt(i10)).f23324a));
        }
        Collections.sort(this.e);
    }

    @Override // ke.g
    @Nullable
    public final String a(String str) {
        return this.b.get(str);
    }

    @Override // ke.g
    public final boolean b(int i10) {
        if (this.f23336f.contains(Integer.valueOf(i10))) {
            return false;
        }
        synchronized (this.f23336f) {
            try {
                if (this.f23336f.contains(Integer.valueOf(i10))) {
                    return false;
                }
                this.f23336f.add(Integer.valueOf(i10));
                return true;
            } finally {
            }
        }
    }

    @Override // ke.g
    public final void c(int i10, @NonNull EnumC2904a enumC2904a, @Nullable IOException iOException) {
        if (enumC2904a == EnumC2904a.f23875a) {
            remove(i10);
        }
    }

    @Override // ke.g
    public final boolean d() {
        return true;
    }

    @Override // ke.g
    public final void e(@NonNull c cVar, int i10, long j10) throws IOException {
        c cVar2 = this.f23334a.get(cVar.f23324a);
        if (cVar != cVar2) {
            throw new IOException("Info not on store!");
        }
        cVar2.b(i10).f23321c.addAndGet(j10);
    }

    @Override // ke.g
    public final c f(@NonNull C2772a c2772a, @NonNull c cVar) {
        SparseArray<c> sparseArrayClone;
        synchronized (this) {
            sparseArrayClone = this.f23334a.clone();
        }
        int size = sparseArrayClone.size();
        for (int i10 = 0; i10 < size; i10++) {
            c cVarValueAt = sparseArrayClone.valueAt(i10);
            if (cVarValueAt != cVar && cVarValueAt.f(c2772a)) {
                return cVarValueAt;
            }
        }
        return null;
    }

    @Override // ke.g
    public final boolean g(int i10) {
        return this.f23336f.contains(Integer.valueOf(i10));
    }

    @Override // ke.g
    public final c get(int i10) {
        return this.f23334a.get(i10);
    }

    @Override // ke.g
    public final void h(int i10) {
    }

    @Override // ke.g
    @NonNull
    public final c i(@NonNull C2772a c2772a) {
        int i10 = c2772a.b;
        c cVar = new c(c2772a.f22741c, c2772a.f22752p.f27257a, i10, c2772a.f22754r);
        synchronized (this) {
            this.f23334a.put(i10, cVar);
            this.d.remove(i10);
        }
        return cVar;
    }

    @Override // ke.g
    public final synchronized int j(@NonNull C2772a c2772a) {
        Integer num = this.f23335c.f23337a.get(c2772a.f22741c + c2772a.d + c2772a.f22752p.f27257a);
        if (num == null) {
            num = null;
        }
        if (num != null) {
            return num.intValue();
        }
        int size = this.f23334a.size();
        for (int i10 = 0; i10 < size; i10++) {
            c cVarValueAt = this.f23334a.valueAt(i10);
            if (cVarValueAt != null && cVarValueAt.f(c2772a)) {
                return cVarValueAt.f23324a;
            }
        }
        int size2 = this.d.size();
        for (int i11 = 0; i11 < size2; i11++) {
            AbstractC2819a abstractC2819aValueAt = this.d.valueAt(i11);
            if (abstractC2819aValueAt != null && abstractC2819aValueAt.a(c2772a)) {
                return abstractC2819aValueAt.c();
            }
        }
        int iM = m();
        this.d.put(iM, new C2772a.b(iM, c2772a));
        h hVar = this.f23335c;
        hVar.getClass();
        String str = c2772a.f22741c + c2772a.d + c2772a.f22752p.f27257a;
        hVar.f23337a.put(str, Integer.valueOf(iM));
        hVar.b.put(iM, str);
        return iM;
    }

    @Override // ke.g
    public final boolean k(@NonNull c cVar) {
        String str = cVar.f23326f.f27257a;
        if (cVar.f23328h && str != null) {
            this.b.put(cVar.b, str);
        }
        c cVar2 = this.f23334a.get(cVar.f23324a);
        if (cVar2 == null) {
            return false;
        }
        if (cVar2 == cVar) {
            return true;
        }
        synchronized (this) {
            this.f23334a.put(cVar.f23324a, cVar.a());
        }
        return true;
    }

    @Override // ke.g
    public final boolean l(int i10) {
        boolean zRemove;
        synchronized (this.f23336f) {
            zRemove = this.f23336f.remove(Integer.valueOf(i10));
        }
        return zRemove;
    }

    public final synchronized int m() {
        int iIntValue;
        int i10 = 0;
        int size = 0;
        int i11 = 0;
        while (true) {
            try {
                iIntValue = 1;
                if (size >= this.e.size()) {
                    size = 0;
                    break;
                }
                Integer num = (Integer) this.e.get(size);
                if (num == null) {
                    i10 = i11 + 1;
                    break;
                }
                int iIntValue2 = num.intValue();
                if (i11 != 0) {
                    int i12 = i11 + 1;
                    if (iIntValue2 != i12) {
                        i10 = i12;
                        break;
                    }
                    size++;
                    i11 = iIntValue2;
                } else {
                    if (iIntValue2 != 1) {
                        size = 0;
                        i10 = 1;
                        break;
                    }
                    size++;
                    i11 = iIntValue2;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (i10 != 0) {
            iIntValue = i10;
        } else if (!this.e.isEmpty()) {
            ArrayList arrayList = this.e;
            iIntValue = 1 + ((Integer) arrayList.get(arrayList.size() - 1)).intValue();
            size = this.e.size();
        }
        this.e.add(size, Integer.valueOf(iIntValue));
        return iIntValue;
    }

    @Override // ke.g
    public final synchronized void remove(int i10) {
        try {
            this.f23334a.remove(i10);
            if (this.d.get(i10) == null) {
                this.e.remove(Integer.valueOf(i10));
            }
            h hVar = this.f23335c;
            SparseArray<String> sparseArray = hVar.b;
            String str = sparseArray.get(i10);
            if (str != null) {
                hVar.f23337a.remove(str);
                sparseArray.remove(i10);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
