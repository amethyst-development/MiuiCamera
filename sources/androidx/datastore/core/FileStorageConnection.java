package androidx.datastore.core;

import A.M2;
import Ng.e;
import We.s;
import af.InterfaceC1188e;
import androidx.exifinterface.media.ExifInterface;
import bf.EnumC1371a;
import cf.AbstractC1446c;
import cf.InterfaceC1448e;
import java.io.File;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import lf.InterfaceC2906a;
import lf.p;
import lf.q;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B3\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\n*\u00020\u0003H\u0002¢\u0006\u0004\b\u0010\u0010\u0011JF\u0010\u0019\u001a\u00028\u0001\"\u0004\b\u0001\u0010\u00122.\u0010\u0018\u001a*\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0014\u0012\u0004\u0012\u00020\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0013H\u0096@¢\u0006\u0004\b\u0019\u0010\u001aJ:\u0010\u001d\u001a\u00020\n2(\u0010\u0018\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u001bH\u0096@¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001f\u0010\u000fR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010 R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010!R\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\"\u001a\u0004\b#\u0010$R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010%R\u0014\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010*\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006,"}, d2 = {"Landroidx/datastore/core/FileStorageConnection;", ExifInterface.GPS_DIRECTION_TRUE, "Landroidx/datastore/core/StorageConnection;", "Ljava/io/File;", "file", "Landroidx/datastore/core/Serializer;", "serializer", "Landroidx/datastore/core/InterProcessCoordinator;", "coordinator", "Lkotlin/Function0;", "LWe/s;", "onClose", "<init>", "(Ljava/io/File;Landroidx/datastore/core/Serializer;Landroidx/datastore/core/InterProcessCoordinator;Llf/a;)V", "checkNotClosed", "()V", "createParentDirectories", "(Ljava/io/File;)V", "R", "Lkotlin/Function3;", "Landroidx/datastore/core/ReadScope;", "", "Laf/e;", "", "block", "readScope", "(Llf/q;Laf/e;)Ljava/lang/Object;", "Lkotlin/Function2;", "Landroidx/datastore/core/WriteScope;", "writeScope", "(Llf/p;Laf/e;)Ljava/lang/Object;", "close", "Ljava/io/File;", "Landroidx/datastore/core/Serializer;", "Landroidx/datastore/core/InterProcessCoordinator;", "getCoordinator", "()Landroidx/datastore/core/InterProcessCoordinator;", "Llf/a;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "closed", "Ljava/util/concurrent/atomic/AtomicBoolean;", "LNg/a;", "transactionMutex", "LNg/a;", "datastore-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class FileStorageConnection<T> implements StorageConnection<T> {
    private final java.util.concurrent.atomic.AtomicBoolean closed;
    private final InterProcessCoordinator coordinator;
    private final File file;
    private final InterfaceC2906a<s> onClose;
    private final Serializer<T> serializer;
    private final Ng.a transactionMutex;

    /* JADX INFO: renamed from: androidx.datastore.core.FileStorageConnection$readScope$1, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @InterfaceC1448e(c = "androidx.datastore.core.FileStorageConnection", f = "FileStorage.kt", l = {101}, m = "readScope")
    public static final class AnonymousClass1<R> extends AbstractC1446c {
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ FileStorageConnection<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(FileStorageConnection<T> fileStorageConnection, InterfaceC1188e<? super AnonymousClass1> interfaceC1188e) {
            super(interfaceC1188e);
            this.this$0 = fileStorageConnection;
        }

        @Override // cf.AbstractC1444a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.readScope(null, this);
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.core.FileStorageConnection$writeScope$1, reason: invalid class name and case insensitive filesystem */
    @InterfaceC1448e(c = "androidx.datastore.core.FileStorageConnection", f = "FileStorage.kt", l = {214, 118}, m = "writeScope")
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class C12421 extends AbstractC1446c {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ FileStorageConnection<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12421(FileStorageConnection<T> fileStorageConnection, InterfaceC1188e<? super C12421> interfaceC1188e) {
            super(interfaceC1188e);
            this.this$0 = fileStorageConnection;
        }

        @Override // cf.AbstractC1444a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.writeScope(null, this);
        }
    }

    public FileStorageConnection(File file, Serializer<T> serializer, InterProcessCoordinator coordinator, InterfaceC2906a<s> onClose) {
        l.f(file, "file");
        l.f(serializer, "serializer");
        l.f(coordinator, "coordinator");
        l.f(onClose, "onClose");
        this.file = file;
        this.serializer = serializer;
        this.coordinator = coordinator;
        this.onClose = onClose;
        this.closed = new java.util.concurrent.atomic.AtomicBoolean(false);
        this.transactionMutex = e.a();
    }

    private final void checkNotClosed() {
        if (this.closed.get()) {
            throw new IllegalStateException("StorageConnection has already been disposed.");
        }
    }

    private final void createParentDirectories(File file) throws IOException {
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
            if (parentFile.isDirectory()) {
                return;
            }
            throw new IOException("Unable to create parent directories of " + file);
        }
    }

    @Override // androidx.datastore.core.Closeable
    public void close() {
        this.closed.set(true);
        this.onClose.invoke();
    }

    @Override // androidx.datastore.core.StorageConnection
    public InterProcessCoordinator getCoordinator() {
        return this.coordinator;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x007c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.datastore.core.StorageConnection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public <R> Object readScope(q<? super ReadScope<T>, ? super Boolean, ? super InterfaceC1188e<? super R>, ? extends Object> qVar, InterfaceC1188e<? super R> interfaceC1188e) throws Throwable {
        AnonymousClass1 anonymousClass1;
        boolean zA;
        Throwable th2;
        Closeable closeable;
        FileStorageConnection<T> fileStorageConnection;
        boolean z4;
        if (interfaceC1188e instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) interfaceC1188e;
            int i10 = anonymousClass1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i10 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(this, interfaceC1188e);
            }
        }
        Object obj = anonymousClass1.result;
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        int i11 = anonymousClass1.label;
        if (i11 == 0) {
            We.l.b(obj);
            checkNotClosed();
            zA = this.transactionMutex.a(null);
            try {
                FileReadScope fileReadScope = new FileReadScope(this.file, this.serializer);
                try {
                    Boolean boolValueOf = Boolean.valueOf(zA);
                    anonymousClass1.L$0 = this;
                    anonymousClass1.L$1 = fileReadScope;
                    anonymousClass1.Z$0 = zA;
                    anonymousClass1.label = 1;
                    Object objInvoke = qVar.invoke(fileReadScope, boolValueOf, anonymousClass1);
                    if (objInvoke == enumC1371a) {
                        return enumC1371a;
                    }
                    fileStorageConnection = this;
                    z4 = zA;
                    obj = objInvoke;
                    closeable = fileReadScope;
                    closeable.close();
                    th = null;
                    if (th != null) {
                    }
                } catch (Throwable th3) {
                    th2 = th3;
                    closeable = fileReadScope;
                    closeable.close();
                    throw th2;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z4 = anonymousClass1.Z$0;
            closeable = (Closeable) anonymousClass1.L$1;
            fileStorageConnection = (FileStorageConnection) anonymousClass1.L$0;
            try {
                We.l.b(obj);
                try {
                    closeable.close();
                    th = null;
                } catch (Throwable th5) {
                    th = th5;
                }
                if (th != null) {
                    if (z4) {
                        fileStorageConnection.transactionMutex.c(null);
                    }
                    return obj;
                }
                try {
                    throw th;
                } catch (Throwable th6) {
                    th = th6;
                    zA = z4;
                    this = fileStorageConnection;
                }
            } catch (Throwable th7) {
                zA = z4;
                this = fileStorageConnection;
                th2 = th7;
                try {
                    closeable.close();
                    throw th2;
                } catch (Throwable th8) {
                    M2.c(th2, th8);
                    throw th2;
                }
            }
        }
        if (zA) {
            this.transactionMutex.c(null);
        }
        throw th;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:56:0x0107 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:58:0x0109 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:72:? */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b9 A[Catch: all -> 0x00e9, IOException -> 0x00ec, TRY_ENTER, TryCatch #5 {all -> 0x00e9, blocks: (B:34:0x00b9, B:36:0x00bf, B:39:0x00c8, B:40:0x00e8, B:45:0x00f0, B:48:0x00f8, B:55:0x0106, B:54:0x0103), top: B:75:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f8 A[Catch: all -> 0x00e9, IOException -> 0x00ec, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x00e9, blocks: (B:34:0x00b9, B:36:0x00bf, B:39:0x00c8, B:40:0x00e8, B:45:0x00f0, B:48:0x00f8, B:55:0x0106, B:54:0x0103), top: B:75:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Type inference failed for: r10v14, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4, types: [Ng.a] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [Ng.a] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.io.File, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.io.File, java.lang.Object] */
    @Override // androidx.datastore.core.StorageConnection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object writeScope(p<? super WriteScope<T>, ? super InterfaceC1188e<? super s>, ? extends Object> pVar, InterfaceC1188e<? super s> interfaceC1188e) throws Throwable {
        C12421 c12421;
        ?? file;
        ?? r10;
        FileWriteScope fileWriteScope;
        Throwable th2;
        Closeable closeable;
        FileStorageConnection<T> fileStorageConnection;
        ?? r22;
        ?? r92;
        if (interfaceC1188e instanceof C12421) {
            c12421 = (C12421) interfaceC1188e;
            int i10 = c12421.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c12421.label = i10 - Integer.MIN_VALUE;
            } else {
                c12421 = new C12421(this, interfaceC1188e);
            }
        }
        Object obj = c12421.result;
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        int i11 = c12421.label;
        try {
            try {
                try {
                    try {
                        try {
                            if (i11 == 0) {
                                We.l.b(obj);
                                checkNotClosed();
                                createParentDirectories(this.file);
                                Ng.a aVar = this.transactionMutex;
                                c12421.L$0 = this;
                                c12421.L$1 = pVar;
                                c12421.L$2 = aVar;
                                c12421.label = 1;
                                Object objB = aVar.b(c12421);
                                r10 = aVar;
                                if (objB == enumC1371a) {
                                    return enumC1371a;
                                }
                            } else {
                                if (i11 != 1) {
                                    if (i11 != 2) {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    closeable = (Closeable) c12421.L$3;
                                    File file2 = (File) c12421.L$2;
                                    Ng.a aVar2 = (Ng.a) c12421.L$1;
                                    fileStorageConnection = (FileStorageConnection) c12421.L$0;
                                    try {
                                        We.l.b(obj);
                                        r22 = aVar2;
                                        r92 = file2;
                                        s sVar = s.f9920a;
                                        try {
                                            closeable.close();
                                            th = null;
                                        } catch (Throwable th3) {
                                            th = th3;
                                        }
                                        if (th == null) {
                                            throw th;
                                        }
                                        if (r92.exists() && !FileMoves_androidKt.atomicMoveTo(r92, fileStorageConnection.file)) {
                                            throw new IOException("Unable to rename " + r92 + " to " + fileStorageConnection.file + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                                        }
                                        s sVar2 = s.f9920a;
                                        r22.c(null);
                                        return s.f9920a;
                                    } catch (Throwable th4) {
                                        th2 = th4;
                                        try {
                                            closeable.close();
                                        } catch (Throwable th5) {
                                            M2.c(th2, th5);
                                        }
                                        throw th2;
                                    }
                                }
                                Ng.a aVar3 = (Ng.a) c12421.L$2;
                                pVar = (p) c12421.L$1;
                                FileStorageConnection<T> fileStorageConnection2 = (FileStorageConnection) c12421.L$0;
                                We.l.b(obj);
                                r10 = aVar3;
                                this = fileStorageConnection2;
                            }
                            c12421.L$0 = this;
                            c12421.L$1 = r10;
                            c12421.L$2 = file;
                            c12421.L$3 = fileWriteScope;
                            c12421.label = 2;
                            if (pVar.mo1invoke(fileWriteScope, c12421) == enumC1371a) {
                                return enumC1371a;
                            }
                            fileStorageConnection = this;
                            r22 = r10;
                            r92 = file;
                            closeable = fileWriteScope;
                            s sVar3 = s.f9920a;
                            closeable.close();
                            th = null;
                            if (th == null) {
                            }
                        } catch (Throwable th6) {
                            th2 = th6;
                            closeable = fileWriteScope;
                            closeable.close();
                            throw th2;
                        }
                        fileWriteScope = new FileWriteScope(file, this.serializer);
                    } catch (IOException e) {
                        e = e;
                        if (file.exists()) {
                            file.delete();
                        }
                        throw e;
                    }
                    file = new File(this.file.getAbsolutePath() + ".tmp");
                } catch (Throwable th7) {
                    th = th7;
                    r10.c(null);
                    throw th;
                }
            } catch (Throwable th8) {
                th = th8;
                r10 = enumC1371a;
                r10.c(null);
                throw th;
            }
        } catch (IOException e2) {
            e = e2;
            file = pVar;
            r10 = enumC1371a;
        }
    }
}
