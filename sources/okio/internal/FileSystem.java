package okio.internal;

import A.M2;
import A.S;
import Ae.b;
import Bg.h;
import Bg.i;
import Bg.j;
import Bg.k;
import We.l;
import We.s;
import Xe.C1128h;
import Xe.w;
import af.InterfaceC1188e;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import bf.EnumC1371a;
import cf.AbstractC1446c;
import cf.AbstractC1451h;
import cf.InterfaceC1448e;
import com.xiaomi.onetrack.api.al;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import lf.p;
import okio.BufferedSink;
import okio.FileMetadata;
import okio.Okio;
import okio.Path;
import okio.Source;

/* JADX INFO: renamed from: okio.internal.-FileSystem, reason: invalid class name */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a#\u0010\f\u001a\u00020\u000b*\u00020\u00002\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\f\u0010\r\u001a#\u0010\u0010\u001a\u00020\u000b*\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a#\u0010\u0014\u001a\u00020\u000b*\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0014\u0010\r\u001a)\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00010\u0016*\u00020\u00002\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001aH\u0010\u001e\u001a\u00020\u000b*\b\u0012\u0004\u0012\u00020\u00010\u00192\u0006\u0010\u001a\u001a\u00020\u00002\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00010\u001b2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u0006H\u0080@¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u001d\u0010 \u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b \u0010!¨\u0006\""}, d2 = {"Lokio/FileSystem;", "Lokio/Path;", al.f19770I, "Lokio/FileMetadata;", "commonMetadata", "(Lokio/FileSystem;Lokio/Path;)Lokio/FileMetadata;", "", "commonExists", "(Lokio/FileSystem;Lokio/Path;)Z", "dir", "mustCreate", "LWe/s;", "commonCreateDirectories", "(Lokio/FileSystem;Lokio/Path;Z)V", "source", TypedValues.AttributesType.S_TARGET, "commonCopy", "(Lokio/FileSystem;Lokio/Path;Lokio/Path;)V", "fileOrDirectory", "mustExist", "commonDeleteRecursively", "followSymlinks", "LBg/h;", "commonListRecursively", "(Lokio/FileSystem;Lokio/Path;Z)LBg/h;", "LBg/j;", "fileSystem", "LXe/h;", "stack", "postorder", "collectRecursively", "(LBg/j;Lokio/FileSystem;LXe/h;Lokio/Path;ZZLaf/e;)Ljava/lang/Object;", "symlinkTarget", "(Lokio/FileSystem;Lokio/Path;)Lokio/Path;", "okio"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class FileSystem {

    /* JADX INFO: renamed from: okio.internal.-FileSystem$collectRecursively$1, reason: invalid class name */
    @InterfaceC1448e(c = "okio.internal.-FileSystem", f = "FileSystem.kt", l = {116, 135, 145}, m = "collectRecursively")
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class AnonymousClass1 extends AbstractC1446c {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        boolean Z$0;
        boolean Z$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(InterfaceC1188e<? super AnonymousClass1> interfaceC1188e) {
            super(interfaceC1188e);
        }

        @Override // cf.AbstractC1444a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FileSystem.collectRecursively(null, null, null, null, false, false, this);
        }
    }

    /* JADX INFO: renamed from: okio.internal.-FileSystem$commonListRecursively$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LBg/j;", "Lokio/Path;", "LWe/s;", "<anonymous>", "(LBg/j;)V"}, k = 3, mv = {1, 9, 0})
    @InterfaceC1448e(c = "okio.internal.-FileSystem$commonListRecursively$1", f = "FileSystem.kt", l = {96}, m = "invokeSuspend")
    public static final class C31201 extends AbstractC1451h implements p<j<? super Path>, InterfaceC1188e<? super s>, Object> {
        final /* synthetic */ Path $dir;
        final /* synthetic */ boolean $followSymlinks;
        final /* synthetic */ okio.FileSystem $this_commonListRecursively;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C31201(Path path, okio.FileSystem fileSystem, boolean z4, InterfaceC1188e<? super C31201> interfaceC1188e) {
            super(2, interfaceC1188e);
            this.$dir = path;
            this.$this_commonListRecursively = fileSystem;
            this.$followSymlinks = z4;
        }

        @Override // cf.AbstractC1444a
        public final InterfaceC1188e<s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
            C31201 c31201 = new C31201(this.$dir, this.$this_commonListRecursively, this.$followSymlinks, interfaceC1188e);
            c31201.L$0 = obj;
            return c31201;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Method merged with bridge method: invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
        @Override // lf.p
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo1invoke(j<? super Path> jVar, InterfaceC1188e<? super s> interfaceC1188e) {
            return ((C31201) create(jVar, interfaceC1188e)).invokeSuspend(s.f9920a);
        }

        @Override // cf.AbstractC1444a
        public final Object invokeSuspend(Object obj) {
            j jVar;
            C1128h c1128h;
            Iterator<Path> it;
            EnumC1371a enumC1371a = EnumC1371a.f11494a;
            int i10 = this.label;
            if (i10 == 0) {
                l.b(obj);
                j jVar2 = (j) this.L$0;
                C1128h c1128h2 = new C1128h();
                c1128h2.addLast(this.$dir);
                jVar = jVar2;
                c1128h = c1128h2;
                it = this.$this_commonListRecursively.list(this.$dir).iterator();
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = (Iterator) this.L$2;
                C1128h c1128h3 = (C1128h) this.L$1;
                j jVar3 = (j) this.L$0;
                l.b(obj);
                c1128h = c1128h3;
                jVar = jVar3;
            }
            while (it.hasNext()) {
                Path next = it.next();
                okio.FileSystem fileSystem = this.$this_commonListRecursively;
                boolean z4 = this.$followSymlinks;
                this.L$0 = jVar;
                this.L$1 = c1128h;
                this.L$2 = it;
                this.label = 1;
                if (FileSystem.collectRecursively(jVar, fileSystem, c1128h, next, z4, false, this) == enumC1371a) {
                    return enumC1371a;
                }
            }
            return s.f9920a;
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:60:0x0029 */
    /* JADX DEBUG: Multi-variable search result rejected for r18v1, resolved type: Xe.h */
    /* JADX DEBUG: Multi-variable search result rejected for r7v1, resolved type: Xe.h */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:56:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001c  */
    /* JADX WARN: Type inference failed for: r7v0, types: [int] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v5, types: [Xe.h, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object collectRecursively(j<? super Path> jVar, okio.FileSystem fileSystem, C1128h<Path> c1128h, Path path, boolean z4, boolean z7, InterfaceC1188e<? super s> interfaceC1188e) throws IOException {
        AnonymousClass1 anonymousClass1;
        C1128h<Path> c1128h2;
        j<? super Path> jVar2;
        boolean z10;
        okio.FileSystem fileSystem2;
        Path path2;
        boolean z11;
        boolean z12;
        Iterator<Path> it;
        Path path3 = path;
        boolean z13 = z7;
        if (interfaceC1188e instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) interfaceC1188e;
            int i10 = anonymousClass1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i10 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(interfaceC1188e);
            }
        }
        Object obj = anonymousClass1.result;
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        C1128h c1128h3 = anonymousClass1.label;
        try {
            if (c1128h3 == 0) {
                l.b(obj);
                if (!z13) {
                    anonymousClass1.L$0 = jVar;
                    anonymousClass1.L$1 = fileSystem;
                    anonymousClass1.L$2 = c1128h;
                    anonymousClass1.L$3 = path3;
                    anonymousClass1.Z$0 = z4;
                    anonymousClass1.Z$1 = z13;
                    anonymousClass1.label = 1;
                    jVar.c(path3, anonymousClass1);
                    return enumC1371a;
                }
                c1128h2 = c1128h;
                jVar2 = jVar;
                z10 = z4;
                fileSystem2 = fileSystem;
            } else {
                if (c1128h3 != 1) {
                    if (c1128h3 != 2) {
                        if (c1128h3 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        l.b(obj);
                        return s.f9920a;
                    }
                    z12 = anonymousClass1.Z$1;
                    z11 = anonymousClass1.Z$0;
                    it = (Iterator) anonymousClass1.L$4;
                    path2 = (Path) anonymousClass1.L$3;
                    C1128h c1128h4 = (C1128h) anonymousClass1.L$2;
                    fileSystem2 = (okio.FileSystem) anonymousClass1.L$1;
                    jVar2 = (j) anonymousClass1.L$0;
                    l.b(obj);
                    c1128h3 = c1128h4;
                    while (it.hasNext()) {
                        Path next = it.next();
                        anonymousClass1.L$0 = jVar2;
                        anonymousClass1.L$1 = fileSystem2;
                        anonymousClass1.L$2 = c1128h3;
                        anonymousClass1.L$3 = path2;
                        anonymousClass1.L$4 = it;
                        anonymousClass1.Z$0 = z11;
                        anonymousClass1.Z$1 = z12;
                        anonymousClass1.label = 2;
                        if (collectRecursively(jVar2, fileSystem2, c1128h3, next, z11, z12, anonymousClass1) == enumC1371a) {
                            return enumC1371a;
                        }
                    }
                    c1128h3.removeLast();
                    z13 = z12;
                    path3 = path2;
                    if (z13) {
                        return s.f9920a;
                    }
                    anonymousClass1.L$0 = null;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.L$3 = null;
                    anonymousClass1.L$4 = null;
                    anonymousClass1.label = 3;
                    jVar2.c(path3, anonymousClass1);
                    EnumC1371a enumC1371a2 = EnumC1371a.f11494a;
                    return enumC1371a;
                }
                boolean z14 = anonymousClass1.Z$1;
                boolean z15 = anonymousClass1.Z$0;
                Path path4 = (Path) anonymousClass1.L$3;
                C1128h<Path> c1128h5 = (C1128h) anonymousClass1.L$2;
                fileSystem2 = (okio.FileSystem) anonymousClass1.L$1;
                jVar2 = (j) anonymousClass1.L$0;
                l.b(obj);
                z13 = z14;
                z10 = z15;
                path3 = path4;
                c1128h2 = c1128h5;
            }
            List<Path> listListOrNull = fileSystem2.listOrNull(path3);
            if (listListOrNull == null) {
                listListOrNull = w.f10168a;
            }
            if (!listListOrNull.isEmpty()) {
                int i11 = 0;
                Path path5 = path3;
                while (true) {
                    if (z10 && c1128h2.contains(path5)) {
                        throw new IOException(S.k(path3, "symlink cycle at "));
                    }
                    Path pathSymlinkTarget = symlinkTarget(fileSystem2, path5);
                    if (pathSymlinkTarget != null) {
                        i11++;
                        path5 = pathSymlinkTarget;
                    } else if (z10 || i11 == 0) {
                        c1128h2.addLast(path5);
                        path2 = path3;
                        z11 = z10;
                        z12 = z13;
                        it = listListOrNull.iterator();
                        c1128h3 = c1128h2;
                    }
                }
            }
            if (z13) {
            }
        } catch (Throwable th2) {
            c1128h3.removeLast();
            throw th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0040 A[Catch: all -> 0x003a, TRY_LEAVE, TryCatch #4 {all -> 0x003a, blocks: (B:3:0x0014, B:21:0x0040, B:27:0x0053, B:16:0x0036, B:13:0x0031, B:4:0x001c), top: B:46:0x0014, inners: #1, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0053 A[Catch: all -> 0x003a, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x003a, blocks: (B:3:0x0014, B:21:0x0040, B:27:0x0053, B:16:0x0036, B:13:0x0031, B:4:0x001c), top: B:46:0x0014, inners: #1, #5 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void commonCopy(okio.FileSystem fileSystem, Path source, Path target) throws IOException {
        Long lValueOf;
        Throwable th2;
        Long lValueOf2;
        kotlin.jvm.internal.l.f(fileSystem, "<this>");
        kotlin.jvm.internal.l.f(source, "source");
        kotlin.jvm.internal.l.f(target, "target");
        Source source2 = fileSystem.source(source);
        Throwable th3 = null;
        try {
            BufferedSink bufferedSinkBuffer = Okio.buffer(fileSystem.sink(target));
            try {
                lValueOf2 = Long.valueOf(bufferedSinkBuffer.writeAll(source2));
            } catch (Throwable th4) {
                if (bufferedSinkBuffer != null) {
                    try {
                        bufferedSinkBuffer.close();
                    } catch (Throwable th5) {
                        M2.c(th4, th5);
                    }
                }
                th2 = th4;
                lValueOf2 = null;
            }
            if (bufferedSinkBuffer != null) {
                try {
                    bufferedSinkBuffer.close();
                    th2 = null;
                } catch (Throwable th6) {
                    th2 = th6;
                }
                if (th2 == null) {
                    throw th2;
                }
                kotlin.jvm.internal.l.c(lValueOf2);
                lValueOf = Long.valueOf(lValueOf2.longValue());
                if (source2 != null) {
                    try {
                        source2.close();
                    } catch (Throwable th7) {
                        th3 = th7;
                    }
                }
            } else {
                th2 = null;
                if (th2 == null) {
                }
            }
        } catch (Throwable th8) {
            if (source2 != null) {
                try {
                    source2.close();
                } catch (Throwable th9) {
                    M2.c(th8, th9);
                }
            }
            th3 = th8;
            lValueOf = null;
        }
        if (th3 != null) {
            throw th3;
        }
        kotlin.jvm.internal.l.c(lValueOf);
    }

    public static final void commonCreateDirectories(okio.FileSystem fileSystem, Path dir, boolean z4) throws IOException {
        kotlin.jvm.internal.l.f(fileSystem, "<this>");
        kotlin.jvm.internal.l.f(dir, "dir");
        C1128h c1128h = new C1128h();
        for (Path pathParent = dir; pathParent != null && !fileSystem.exists(pathParent); pathParent = pathParent.parent()) {
            c1128h.addFirst(pathParent);
        }
        if (z4 && c1128h.isEmpty()) {
            throw new IOException(dir + " already exists.");
        }
        Iterator<E> it = c1128h.iterator();
        while (it.hasNext()) {
            fileSystem.createDirectory((Path) it.next());
        }
    }

    public static final void commonDeleteRecursively(okio.FileSystem fileSystem, Path fileOrDirectory, boolean z4) throws IOException {
        kotlin.jvm.internal.l.f(fileSystem, "<this>");
        kotlin.jvm.internal.l.f(fileOrDirectory, "fileOrDirectory");
        FileSystem$commonDeleteRecursively$sequence$1 fileSystem$commonDeleteRecursively$sequence$1 = new FileSystem$commonDeleteRecursively$sequence$1(fileSystem, fileOrDirectory, null);
        i iVar = new i();
        iVar.d = b.i(iVar, iVar, fileSystem$commonDeleteRecursively$sequence$1);
        while (iVar.hasNext()) {
            fileSystem.delete((Path) iVar.next(), z4 && !iVar.hasNext());
        }
    }

    public static final boolean commonExists(okio.FileSystem fileSystem, Path path) throws IOException {
        kotlin.jvm.internal.l.f(fileSystem, "<this>");
        kotlin.jvm.internal.l.f(path, "path");
        return fileSystem.metadataOrNull(path) != null;
    }

    public static final h<Path> commonListRecursively(okio.FileSystem fileSystem, Path dir, boolean z4) throws IOException {
        kotlin.jvm.internal.l.f(fileSystem, "<this>");
        kotlin.jvm.internal.l.f(dir, "dir");
        return new k(new C31201(dir, fileSystem, z4, null));
    }

    public static final FileMetadata commonMetadata(okio.FileSystem fileSystem, Path path) throws IOException {
        kotlin.jvm.internal.l.f(fileSystem, "<this>");
        kotlin.jvm.internal.l.f(path, "path");
        FileMetadata fileMetadataMetadataOrNull = fileSystem.metadataOrNull(path);
        if (fileMetadataMetadataOrNull != null) {
            return fileMetadataMetadataOrNull;
        }
        throw new FileNotFoundException(S.k(path, "no such file: "));
    }

    public static final Path symlinkTarget(okio.FileSystem fileSystem, Path path) throws IOException {
        kotlin.jvm.internal.l.f(fileSystem, "<this>");
        kotlin.jvm.internal.l.f(path, "path");
        Path symlinkTarget = fileSystem.metadata(path).getSymlinkTarget();
        if (symlinkTarget == null) {
            return null;
        }
        Path pathParent = path.parent();
        kotlin.jvm.internal.l.c(pathParent);
        return pathParent.resolve(symlinkTarget);
    }
}
