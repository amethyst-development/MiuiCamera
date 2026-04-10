package ie;

import android.database.Cursor;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.File;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;
import je.AbstractC2819a;
import ne.e;
import oe.g;
import te.AbstractC3383a;

/* JADX INFO: renamed from: ie.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C2772a extends AbstractC2819a implements Comparable<C2772a> {
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final String f22741c;
    public final Uri d;

    @Nullable
    public ke.c e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f22742f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f22743g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f22744h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f22745i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f22746j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f22747k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f22748l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public volatile AbstractC3383a f22749m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final AtomicLong f22750n = new AtomicLong();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f22751o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final g.a f22752p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final File f22753q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final File f22754r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    public File f22755s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @Nullable
    public String f22756t;

    /* JADX INFO: renamed from: ie.a$a, reason: collision with other inner class name */
    public static class C0313a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public final String f22757a;

        @NonNull
        public final Uri b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f22758c;
        public final int d;
        public final int e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f22759f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f22760g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f22761h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final String f22762i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f22763j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final Boolean f22764k;

        public C0313a(@NonNull String str, @NonNull String str2, @Nullable String str3) {
            String string;
            Uri uriFromFile = Uri.fromFile(new File(str2));
            this.f22758c = 4096;
            this.d = 16384;
            this.e = 65536;
            this.f22759f = 2000;
            this.f22760g = true;
            this.f22761h = 3000;
            this.f22763j = true;
            this.f22757a = str;
            this.b = uriFromFile;
            if (uriFromFile.getScheme().equals("content")) {
                Cursor cursorQuery = C2773b.a().f22772h.getContentResolver().query(uriFromFile, null, null, null, null);
                if (cursorQuery != null) {
                    try {
                        cursorQuery.moveToFirst();
                        string = cursorQuery.getString(cursorQuery.getColumnIndex("_display_name"));
                    } finally {
                        cursorQuery.close();
                    }
                } else {
                    string = null;
                }
                this.f22762i = string;
            }
            if (je.d.b(str3)) {
                this.f22764k = Boolean.TRUE;
            } else {
                this.f22762i = str3;
            }
        }

        public final C2772a a() {
            int i10 = this.f22761h;
            boolean z4 = this.f22763j;
            return new C2772a(this.f22757a, this.b, this.f22758c, this.d, this.e, this.f22759f, this.f22760g, i10, this.f22762i, z4, this.f22764k);
        }
    }

    /* JADX INFO: renamed from: ie.a$b */
    public static class b extends AbstractC2819a {
        public final int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NonNull
        public final String f22765c;

        @NonNull
        public final File d;

        @Nullable
        public final String e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @NonNull
        public final File f22766f;

        public b(int i10, @NonNull C2772a c2772a) {
            this.b = i10;
            this.f22765c = c2772a.f22741c;
            this.f22766f = c2772a.f22754r;
            this.d = c2772a.f22753q;
            this.e = c2772a.f22752p.f27257a;
        }

        @Override // je.AbstractC2819a
        @Nullable
        public final String b() {
            return this.e;
        }

        @Override // je.AbstractC2819a
        public final int c() {
            return this.b;
        }

        @Override // je.AbstractC2819a
        @NonNull
        public final File e() {
            return this.f22766f;
        }

        @Override // je.AbstractC2819a
        @NonNull
        public final File f() {
            return this.d;
        }

        @Override // je.AbstractC2819a
        @NonNull
        public final String h() {
            return this.f22765c;
        }
    }

    public C2772a(String str, Uri uri, int i10, int i11, int i12, int i13, boolean z4, int i14, @Nullable String str2, boolean z7, Boolean bool) {
        this.f22741c = str;
        this.d = uri;
        this.f22742f = i10;
        this.f22743g = i11;
        this.f22744h = i12;
        this.f22745i = i13;
        this.f22747k = z4;
        this.f22748l = i14;
        this.f22746j = z7;
        if (uri.getScheme().equals("file")) {
            File file = new File(uri.getPath());
            if (bool != null) {
                if (bool.booleanValue()) {
                    if (file.exists() && file.isFile()) {
                        throw new IllegalArgumentException("If you want filename from response please make sure you provide path is directory " + file.getPath());
                    }
                    str2 = je.d.b(str2) ? str2 : null;
                    this.f22754r = file;
                } else {
                    if (file.exists() && file.isDirectory() && je.d.b(str2)) {
                        throw new IllegalArgumentException("If you don't want filename from response please make sure you have already provided valid filename or not directory path " + file.getPath());
                    }
                    if (je.d.b(str2)) {
                        str2 = file.getName();
                        File parentFile = file.getParentFile();
                        this.f22754r = parentFile == null ? new File("/") : parentFile;
                    } else {
                        this.f22754r = file;
                    }
                }
            } else if (file.exists() && file.isDirectory()) {
                bool = Boolean.TRUE;
                this.f22754r = file;
            } else {
                bool = Boolean.FALSE;
                if (file.exists()) {
                    if (!je.d.b(str2) && !file.getName().equals(str2)) {
                        throw new IllegalArgumentException("Uri already provided filename!");
                    }
                    str2 = file.getName();
                    File parentFile2 = file.getParentFile();
                    this.f22754r = parentFile2 == null ? new File("/") : parentFile2;
                } else if (je.d.b(str2)) {
                    str2 = file.getName();
                    File parentFile3 = file.getParentFile();
                    this.f22754r = parentFile3 == null ? new File("/") : parentFile3;
                } else {
                    this.f22754r = file;
                }
            }
            this.f22751o = bool.booleanValue();
        } else {
            this.f22751o = false;
            this.f22754r = new File(uri.getPath());
        }
        if (je.d.b(str2)) {
            this.f22752p = new g.a();
            this.f22753q = this.f22754r;
        } else {
            this.f22752p = new g.a(str2);
            File file2 = new File(this.f22754r, str2);
            this.f22755s = file2;
            this.f22753q = file2;
        }
        this.b = C2773b.a().f22769c.j(this);
    }

    @Override // je.AbstractC2819a
    @Nullable
    public final String b() {
        return this.f22752p.f27257a;
    }

    @Override // je.AbstractC2819a
    public final int c() {
        return this.b;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // java.lang.Comparable
    public final int compareTo(@NonNull C2772a c2772a) {
        c2772a.getClass();
        return 0;
    }

    @Override // je.AbstractC2819a
    @NonNull
    public final File e() {
        return this.f22754r;
    }

    public final boolean equals(Object obj) {
        if (super.equals(obj)) {
            return true;
        }
        if (!(obj instanceof C2772a)) {
            return false;
        }
        C2772a c2772a = (C2772a) obj;
        if (c2772a.b == this.b) {
            return true;
        }
        return a(c2772a);
    }

    @Override // je.AbstractC2819a
    @NonNull
    public final File f() {
        return this.f22753q;
    }

    @Override // je.AbstractC2819a
    @NonNull
    public final String h() {
        return this.f22741c;
    }

    public final int hashCode() {
        return (this.f22741c + this.f22753q.toString() + this.f22752p.f27257a).hashCode();
    }

    public final void i(AbstractC3383a abstractC3383a) {
        this.f22749m = abstractC3383a;
        e eVar = C2773b.a().f22768a;
        eVar.f26800h.incrementAndGet();
        synchronized (eVar) {
            Objects.toString(this);
            if (!eVar.e(this) && !eVar.f(this, eVar.b) && !eVar.f(this, eVar.f26797c) && !eVar.f(this, eVar.d)) {
                int size = eVar.b.size();
                eVar.a(this);
                if (size != eVar.b.size()) {
                    Collections.sort(eVar.b);
                }
            }
        }
        eVar.f26800h.decrementAndGet();
    }

    @Nullable
    public final File j() {
        String str = this.f22752p.f27257a;
        if (str == null) {
            return null;
        }
        if (this.f22755s == null) {
            this.f22755s = new File(this.f22754r, str);
        }
        return this.f22755s;
    }

    @Nullable
    public final ke.c k() {
        if (this.e == null) {
            this.e = C2773b.a().f22769c.get(this.b);
        }
        return this.e;
    }

    public final String toString() {
        return super.toString() + "@" + this.b + "@" + this.f22741c + "@" + this.f22754r.toString() + "/" + this.f22752p.f27257a;
    }
}
