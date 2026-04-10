package androidx.datastore.core.okio;

import A.M2;
import Ng.a;
import Ng.e;
import We.s;
import af.InterfaceC1188e;
import androidx.datastore.core.Closeable;
import androidx.datastore.core.InterProcessCoordinator;
import androidx.datastore.core.ReadScope;
import androidx.datastore.core.StorageConnection;
import androidx.datastore.core.WriteScope;
import androidx.exifinterface.media.ExifInterface;
import bf.EnumC1371a;
import cf.AbstractC1446c;
import cf.InterfaceC1448e;
import com.xiaomi.onetrack.api.al;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import lf.InterfaceC2906a;
import lf.p;
import lf.q;
import okio.FileSystem;
import okio.Path;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B;\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011JF\u0010\u0019\u001a\u00028\u0001\"\u0004\b\u0001\u0010\u00122.\u0010\u0018\u001a*\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0014\u0012\u0004\u0012\u00020\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0013H\u0096@¢\u0006\u0004\b\u0019\u0010\u001aJ:\u0010\u001d\u001a\u00020\f2(\u0010\u0018\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u001bH\u0096@¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001f\u0010\u0011R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010 R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010!R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\"R\u001a\u0010\n\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010#\u001a\u0004\b$\u0010%R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010&R\u0014\u0010(\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010+\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006-"}, d2 = {"Landroidx/datastore/core/okio/OkioStorageConnection;", ExifInterface.GPS_DIRECTION_TRUE, "Landroidx/datastore/core/StorageConnection;", "Lokio/FileSystem;", "fileSystem", "Lokio/Path;", al.f19770I, "Landroidx/datastore/core/okio/OkioSerializer;", "serializer", "Landroidx/datastore/core/InterProcessCoordinator;", "coordinator", "Lkotlin/Function0;", "LWe/s;", "onClose", "<init>", "(Lokio/FileSystem;Lokio/Path;Landroidx/datastore/core/okio/OkioSerializer;Landroidx/datastore/core/InterProcessCoordinator;Llf/a;)V", "checkNotClosed", "()V", "R", "Lkotlin/Function3;", "Landroidx/datastore/core/ReadScope;", "", "Laf/e;", "", "block", "readScope", "(Llf/q;Laf/e;)Ljava/lang/Object;", "Lkotlin/Function2;", "Landroidx/datastore/core/WriteScope;", "writeScope", "(Llf/p;Laf/e;)Ljava/lang/Object;", "close", "Lokio/FileSystem;", "Lokio/Path;", "Landroidx/datastore/core/okio/OkioSerializer;", "Landroidx/datastore/core/InterProcessCoordinator;", "getCoordinator", "()Landroidx/datastore/core/InterProcessCoordinator;", "Llf/a;", "Landroidx/datastore/core/okio/AtomicBoolean;", "closed", "Landroidx/datastore/core/okio/AtomicBoolean;", "LNg/a;", "transactionMutex", "LNg/a;", "datastore-core-okio"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class OkioStorageConnection<T> implements StorageConnection<T> {
    private final AtomicBoolean closed;
    private final InterProcessCoordinator coordinator;
    private final FileSystem fileSystem;
    private final InterfaceC2906a<s> onClose;
    private final Path path;
    private final OkioSerializer<T> serializer;
    private final a transactionMutex;

    /* JADX INFO: renamed from: androidx.datastore.core.okio.OkioStorageConnection$readScope$1, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @InterfaceC1448e(c = "androidx.datastore.core.okio.OkioStorageConnection", f = "OkioStorage.kt", l = {113}, m = "readScope")
    public static final class AnonymousClass1<R> extends AbstractC1446c {
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ OkioStorageConnection<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(OkioStorageConnection<T> okioStorageConnection, InterfaceC1188e<? super AnonymousClass1> interfaceC1188e) {
            super(interfaceC1188e);
            this.this$0 = okioStorageConnection;
        }

        @Override // cf.AbstractC1444a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.readScope(null, this);
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.core.okio.OkioStorageConnection$writeScope$1, reason: invalid class name and case insensitive filesystem */
    @InterfaceC1448e(c = "androidx.datastore.core.okio.OkioStorageConnection", f = "OkioStorage.kt", l = {236, 137}, m = "writeScope")
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class C12461 extends AbstractC1446c {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ OkioStorageConnection<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12461(OkioStorageConnection<T> okioStorageConnection, InterfaceC1188e<? super C12461> interfaceC1188e) {
            super(interfaceC1188e);
            this.this$0 = okioStorageConnection;
        }

        @Override // cf.AbstractC1444a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.writeScope(null, this);
        }
    }

    public OkioStorageConnection(FileSystem fileSystem, Path path, OkioSerializer<T> serializer, InterProcessCoordinator coordinator, InterfaceC2906a<s> onClose) {
        l.f(fileSystem, "fileSystem");
        l.f(path, "path");
        l.f(serializer, "serializer");
        l.f(coordinator, "coordinator");
        l.f(onClose, "onClose");
        this.fileSystem = fileSystem;
        this.path = path;
        this.serializer = serializer;
        this.coordinator = coordinator;
        this.onClose = onClose;
        this.closed = new AtomicBoolean(false);
        this.transactionMutex = e.a();
    }

    private final void checkNotClosed() {
        if (this.closed.get()) {
            throw new IllegalStateException("StorageConnection has already been disposed.");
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

    /* JADX WARN: Removed duplicated region for block: B:28:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x007e A[EXC_TOP_SPLITTER, SYNTHETIC] */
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
        OkioStorageConnection<T> okioStorageConnection;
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
                OkioReadScope okioReadScope = new OkioReadScope(this.fileSystem, this.path, this.serializer);
                try {
                    Boolean boolValueOf = Boolean.valueOf(zA);
                    anonymousClass1.L$0 = this;
                    anonymousClass1.L$1 = okioReadScope;
                    anonymousClass1.Z$0 = zA;
                    anonymousClass1.label = 1;
                    Object objInvoke = qVar.invoke(okioReadScope, boolValueOf, anonymousClass1);
                    if (objInvoke == enumC1371a) {
                        return enumC1371a;
                    }
                    okioStorageConnection = this;
                    z4 = zA;
                    obj = objInvoke;
                    closeable = okioReadScope;
                    closeable.close();
                    th = null;
                    if (th != null) {
                    }
                } catch (Throwable th3) {
                    th2 = th3;
                    closeable = okioReadScope;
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
            okioStorageConnection = (OkioStorageConnection) anonymousClass1.L$0;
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
                        okioStorageConnection.transactionMutex.c(null);
                    }
                    return obj;
                }
                try {
                    throw th;
                } catch (Throwable th6) {
                    th = th6;
                    zA = z4;
                    this = okioStorageConnection;
                }
            } catch (Throwable th7) {
                zA = z4;
                this = okioStorageConnection;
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

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:56:0x00fc */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00cf A[Catch: all -> 0x00df, IOException -> 0x00e2, TRY_ENTER, TryCatch #1 {IOException -> 0x00e2, blocks: (B:37:0x00cf, B:39:0x00d7, B:48:0x00ed, B:55:0x00fb, B:54:0x00f8), top: B:71:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ed A[Catch: all -> 0x00df, IOException -> 0x00e2, TRY_ENTER, TRY_LEAVE, TryCatch #1 {IOException -> 0x00e2, blocks: (B:37:0x00cf, B:39:0x00d7, B:48:0x00ed, B:55:0x00fb, B:54:0x00f8), top: B:71:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v3, types: [androidx.datastore.core.okio.OkioStorageConnection] */
    /* JADX WARN: Type inference failed for: r0v4, types: [okio.FileSystem] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r10v1, types: [okio.Path] */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [Ng.a] */
    /* JADX WARN: Type inference failed for: r1v1, types: [okio.FileSystem] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.datastore.core.StorageConnection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object writeScope(p<? super WriteScope<T>, ? super InterfaceC1188e<? super s>, ? extends Object> pVar, InterfaceC1188e<? super s> interfaceC1188e) throws Throwable {
        C12461 c12461;
        ?? r10;
        ?? r02;
        p<? super WriteScope<T>, ? super InterfaceC1188e<? super s>, ? extends Object> pVar2;
        Path path;
        a aVar;
        Path path2;
        OkioWriteScope okioWriteScope;
        Throwable th2;
        Closeable closeable;
        OkioStorageConnection<T> okioStorageConnection;
        a aVar2;
        Path path3;
        if (interfaceC1188e instanceof C12461) {
            C12461 c124612 = (C12461) interfaceC1188e;
            int i10 = c124612.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c124612.label = i10 - Integer.MIN_VALUE;
                c12461 = c124612;
            } else {
                c12461 = new C12461(this, interfaceC1188e);
            }
        }
        ?? r11 = c12461.result;
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        int i11 = c12461.label;
        try {
            try {
                try {
                } catch (IOException e) {
                    e = e;
                    r02 = c12461;
                    r10 = pVar;
                }
                try {
                    try {
                        if (i11 == 0) {
                            We.l.b(r11);
                            checkNotClosed();
                            Path pathParent = this.path.parent();
                            if (pathParent == null) {
                                throw new IllegalStateException("must have a parent path");
                            }
                            this.fileSystem.createDirectories(pathParent, false);
                            a aVar3 = this.transactionMutex;
                            c12461.L$0 = this;
                            c12461.L$1 = pVar;
                            c12461.L$2 = pathParent;
                            c12461.L$3 = aVar3;
                            c12461.label = 1;
                            if (aVar3.b(c12461) == enumC1371a) {
                                return enumC1371a;
                            }
                            pVar2 = pVar;
                            path = pathParent;
                            aVar = aVar3;
                        } else {
                            if (i11 != 1) {
                                if (i11 != 2) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                closeable = (Closeable) c12461.L$3;
                                Path path4 = (p<? super WriteScope<T>, ? super InterfaceC1188e<? super s>, ? extends Object>) ((Path) c12461.L$2);
                                a aVar4 = (a) c12461.L$1;
                                okioStorageConnection = (OkioStorageConnection) c12461.L$0;
                                try {
                                    We.l.b(r11);
                                    aVar2 = aVar4;
                                    path3 = path4;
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
                                    if (okioStorageConnection.fileSystem.exists(path3)) {
                                        okioStorageConnection.fileSystem.atomicMove(path3, okioStorageConnection.path);
                                    }
                                    s sVar2 = s.f9920a;
                                    aVar2.c(null);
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
                            a aVar5 = (a) c12461.L$3;
                            path = (Path) c12461.L$2;
                            p<? super WriteScope<T>, ? super InterfaceC1188e<? super s>, ? extends Object> pVar3 = (p) c12461.L$1;
                            OkioStorageConnection<T> okioStorageConnection2 = (OkioStorageConnection) c12461.L$0;
                            We.l.b(r11);
                            aVar = aVar5;
                            this = okioStorageConnection2;
                            pVar2 = pVar3;
                        }
                        c12461.L$0 = this;
                        c12461.L$1 = aVar;
                        c12461.L$2 = path2;
                        c12461.L$3 = okioWriteScope;
                        c12461.label = 2;
                        if (pVar2.mo1invoke(okioWriteScope, c12461) == enumC1371a) {
                            return enumC1371a;
                        }
                        okioStorageConnection = this;
                        aVar2 = aVar;
                        closeable = okioWriteScope;
                        path3 = path2;
                        s sVar3 = s.f9920a;
                        closeable.close();
                        th = null;
                        if (th == null) {
                        }
                    } catch (Throwable th6) {
                        th2 = th6;
                        closeable = okioWriteScope;
                        closeable.close();
                        throw th2;
                    }
                    this.fileSystem.delete(path2, false);
                    okioWriteScope = new OkioWriteScope(this.fileSystem, path2, this.serializer);
                } catch (IOException e2) {
                    r02 = this;
                    e = e2;
                    r10 = path2;
                    if (!r02.fileSystem.exists(r10)) {
                        throw e;
                    }
                    try {
                        r02.fileSystem.delete(r10);
                        throw e;
                    } catch (IOException unused) {
                        throw e;
                    }
                }
                path2 = (p<? super WriteScope<T>, ? super InterfaceC1188e<? super s>, ? extends Object>) path.resolve(this.path.name() + ".tmp");
            } catch (Throwable th7) {
                th = th7;
                r11.c(null);
                throw th;
            }
        } catch (Throwable th8) {
            th = th8;
            r11 = enumC1371a;
            r11.c(null);
            throw th;
        }
    }
}
