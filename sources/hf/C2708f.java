package hf;

import Xe.AbstractC1122b;
import java.io.File;
import java.util.ArrayDeque;
import java.util.Iterator;

/* JADX INFO: renamed from: hf.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C2708f implements Bg.h<File> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f22490a;
    public final EnumC2709g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C2710h f22491c;
    public final int d;

    /* JADX INFO: renamed from: hf.f$a */
    public static abstract class a extends c {
    }

    /* JADX INFO: renamed from: hf.f$b */
    public final class b extends AbstractC1122b<File> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ArrayDeque<c> f22492c;

        /* JADX INFO: renamed from: hf.f$b$a */
        public final class a extends a {
            public boolean b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public File[] f22493c;
            public int d;
            public boolean e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final /* synthetic */ b f22494f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(b bVar, File rootDir) {
                super(rootDir);
                kotlin.jvm.internal.l.f(rootDir, "rootDir");
                this.f22494f = bVar;
            }

            @Override // hf.C2708f.c
            public final File a() throws C2716n {
                boolean z4 = this.e;
                b bVar = this.f22494f;
                File file = this.f22496a;
                if (!z4 && this.f22493c == null) {
                    C2708f.this.getClass();
                    File[] fileArrListFiles = file.listFiles();
                    this.f22493c = fileArrListFiles;
                    if (fileArrListFiles == null) {
                        C2710h c2710h = C2708f.this.f22491c;
                        if (c2710h != null) {
                            c2710h.mo1invoke(file, new C2703a(file));
                        }
                        this.e = true;
                    }
                }
                File[] fileArr = this.f22493c;
                if (fileArr != null && this.d < fileArr.length) {
                    kotlin.jvm.internal.l.c(fileArr);
                    int i10 = this.d;
                    this.d = i10 + 1;
                    return fileArr[i10];
                }
                if (this.b) {
                    C2708f.this.getClass();
                    return null;
                }
                this.b = true;
                return file;
            }
        }

        /* JADX INFO: renamed from: hf.f$b$b, reason: collision with other inner class name */
        public final class C0310b extends c {
            public boolean b;

            @Override // hf.C2708f.c
            public final File a() {
                if (this.b) {
                    return null;
                }
                this.b = true;
                return this.f22496a;
            }
        }

        /* JADX INFO: renamed from: hf.f$b$c */
        public final class c extends a {
            public boolean b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public File[] f22495c;
            public int d;
            public final /* synthetic */ b e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(b bVar, File rootDir) {
                super(rootDir);
                kotlin.jvm.internal.l.f(rootDir, "rootDir");
                this.e = bVar;
            }

            @Override // hf.C2708f.c
            public final File a() throws C2716n {
                C2710h c2710h;
                boolean z4 = this.b;
                b bVar = this.e;
                File file = this.f22496a;
                if (!z4) {
                    C2708f.this.getClass();
                    this.b = true;
                    return file;
                }
                File[] fileArr = this.f22495c;
                if (fileArr != null && this.d >= fileArr.length) {
                    C2708f.this.getClass();
                    return null;
                }
                if (fileArr == null) {
                    File[] fileArrListFiles = file.listFiles();
                    this.f22495c = fileArrListFiles;
                    if (fileArrListFiles == null && (c2710h = C2708f.this.f22491c) != null) {
                        c2710h.mo1invoke(file, new C2703a(file));
                    }
                    File[] fileArr2 = this.f22495c;
                    if (fileArr2 == null || fileArr2.length == 0) {
                        C2708f.this.getClass();
                        return null;
                    }
                }
                File[] fileArr3 = this.f22495c;
                kotlin.jvm.internal.l.c(fileArr3);
                int i10 = this.d;
                this.d = i10 + 1;
                return fileArr3[i10];
            }
        }

        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public b() {
            ArrayDeque<c> arrayDeque = new ArrayDeque<>();
            this.f22492c = arrayDeque;
            if (C2708f.this.f22490a.isDirectory()) {
                arrayDeque.push(d(C2708f.this.f22490a));
            } else {
                if (!C2708f.this.f22490a.isFile()) {
                    this.f10152a = 2;
                    return;
                }
                File rootFile = C2708f.this.f22490a;
                kotlin.jvm.internal.l.f(rootFile, "rootFile");
                arrayDeque.push(new C0310b(rootFile));
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: T */
        /* JADX DEBUG: Multi-variable search result rejected for r0v2, resolved type: T */
        /* JADX DEBUG: Multi-variable search result rejected for r0v5, resolved type: T */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // Xe.AbstractC1122b
        public final void c() {
            T t10;
            File fileA;
            while (true) {
                ArrayDeque<c> arrayDeque = this.f22492c;
                c cVarPeek = arrayDeque.peek();
                if (cVarPeek == null) {
                    t10 = 0;
                    break;
                }
                fileA = cVarPeek.a();
                if (fileA == null) {
                    arrayDeque.pop();
                } else if (fileA.equals(cVarPeek.f22496a) || !fileA.isDirectory() || arrayDeque.size() >= C2708f.this.d) {
                    break;
                } else {
                    arrayDeque.push(d(fileA));
                }
            }
            t10 = fileA;
            if (t10 == 0) {
                this.f10152a = 2;
            } else {
                this.b = t10;
                this.f10152a = 1;
            }
        }

        public final a d(File file) {
            int iOrdinal = C2708f.this.b.ordinal();
            if (iOrdinal == 0) {
                return new c(this, file);
            }
            if (iOrdinal == 1) {
                return new a(this, file);
            }
            throw new We.h();
        }
    }

    /* JADX INFO: renamed from: hf.f$c */
    public static abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final File f22496a;

        public c(File root) {
            kotlin.jvm.internal.l.f(root, "root");
            this.f22496a = root;
        }

        public abstract File a();
    }

    public C2708f(File file, EnumC2709g enumC2709g, C2710h c2710h, int i10) {
        this.f22490a = file;
        this.b = enumC2709g;
        this.f22491c = c2710h;
        this.d = i10;
    }

    @Override // Bg.h
    public final Iterator<File> iterator() {
        return new b();
    }
}
