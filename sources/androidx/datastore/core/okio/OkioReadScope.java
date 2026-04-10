package androidx.datastore.core.okio;

import A.M2;
import af.InterfaceC1188e;
import androidx.datastore.core.ReadScope;
import androidx.exifinterface.media.ExifInterface;
import bf.EnumC1371a;
import cf.AbstractC1446c;
import cf.InterfaceC1448e;
import com.xiaomi.onetrack.api.al;
import java.io.Closeable;
import java.io.FileNotFoundException;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import okio.BufferedSource;
import okio.FileSystem;
import okio.Okio;
import okio.Path;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B%\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0004¢\u0006\u0004\b\u0010\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00038\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u00058\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R \u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00078\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\b\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Landroidx/datastore/core/okio/OkioReadScope;", ExifInterface.GPS_DIRECTION_TRUE, "Landroidx/datastore/core/ReadScope;", "Lokio/FileSystem;", "fileSystem", "Lokio/Path;", al.f19770I, "Landroidx/datastore/core/okio/OkioSerializer;", "serializer", "<init>", "(Lokio/FileSystem;Lokio/Path;Landroidx/datastore/core/okio/OkioSerializer;)V", "readData", "(Laf/e;)Ljava/lang/Object;", "LWe/s;", "close", "()V", "checkClose", "Lokio/FileSystem;", "getFileSystem", "()Lokio/FileSystem;", "Lokio/Path;", "getPath", "()Lokio/Path;", "Landroidx/datastore/core/okio/OkioSerializer;", "getSerializer", "()Landroidx/datastore/core/okio/OkioSerializer;", "Landroidx/datastore/core/okio/AtomicBoolean;", "closed", "Landroidx/datastore/core/okio/AtomicBoolean;", "datastore-core-okio"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class OkioReadScope<T> implements ReadScope<T> {
    private final AtomicBoolean closed;
    private final FileSystem fileSystem;
    private final Path path;
    private final OkioSerializer<T> serializer;

    /* JADX INFO: renamed from: androidx.datastore.core.okio.OkioReadScope$readData$1, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @InterfaceC1448e(c = "androidx.datastore.core.okio.OkioReadScope", f = "OkioStorage.kt", l = {180, 187}, m = "readData$suspendImpl")
    public static final class AnonymousClass1<T> extends AbstractC1446c {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ OkioReadScope<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(OkioReadScope<T> okioReadScope, InterfaceC1188e<? super AnonymousClass1> interfaceC1188e) {
            super(interfaceC1188e);
            this.this$0 = okioReadScope;
        }

        @Override // cf.AbstractC1444a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OkioReadScope.readData$suspendImpl(this.this$0, this);
        }
    }

    public OkioReadScope(FileSystem fileSystem, Path path, OkioSerializer<T> serializer) {
        l.f(fileSystem, "fileSystem");
        l.f(path, "path");
        l.f(serializer, "serializer");
        this.fileSystem = fileSystem;
        this.path = path;
        this.serializer = serializer;
        this.closed = new AtomicBoolean(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008e A[Catch: FileNotFoundException -> 0x0088, TryCatch #8 {FileNotFoundException -> 0x0088, blocks: (B:46:0x008e, B:47:0x0092, B:42:0x0084, B:39:0x007f), top: B:80:0x007f, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0092 A[Catch: FileNotFoundException -> 0x0088, TRY_LEAVE, TryCatch #8 {FileNotFoundException -> 0x0088, blocks: (B:46:0x008e, B:47:0x0092, B:42:0x0084, B:39:0x007f), top: B:80:0x007f, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00bd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x007f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0070 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00c9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static <T> Object readData$suspendImpl(OkioReadScope<T> okioReadScope, InterfaceC1188e<? super T> interfaceC1188e) throws Throwable {
        AnonymousClass1 anonymousClass1;
        OkioReadScope<T> okioReadScope2;
        Closeable closeable;
        Throwable th2;
        Object from;
        Throwable th3;
        Closeable closeable2;
        Object from2;
        Throwable th4;
        if (interfaceC1188e instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) interfaceC1188e;
            int i10 = anonymousClass1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i10 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(okioReadScope, interfaceC1188e);
            }
        }
        Object obj = anonymousClass1.result;
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        int i11 = anonymousClass1.label;
        Throwable th5 = null;
        if (i11 == 0) {
            We.l.b(obj);
            okioReadScope.checkClose();
            try {
                BufferedSource bufferedSourceBuffer = Okio.buffer(((OkioReadScope) okioReadScope).fileSystem.source(((OkioReadScope) okioReadScope).path));
                try {
                    OkioSerializer<T> okioSerializer = ((OkioReadScope) okioReadScope).serializer;
                    anonymousClass1.L$0 = okioReadScope;
                    anonymousClass1.L$1 = bufferedSourceBuffer;
                    anonymousClass1.label = 1;
                    from = okioSerializer.readFrom(bufferedSourceBuffer, anonymousClass1);
                } catch (Throwable th6) {
                    okioReadScope2 = okioReadScope;
                    closeable = bufferedSourceBuffer;
                    th2 = th6;
                    if (closeable != null) {
                    }
                    th4 = th2;
                    obj = null;
                }
                if (from == enumC1371a) {
                    return enumC1371a;
                }
                closeable = bufferedSourceBuffer;
                obj = from;
                if (closeable == null) {
                }
                if (th4 == null) {
                }
            } catch (FileNotFoundException unused) {
                if (((OkioReadScope) okioReadScope).fileSystem.exists(((OkioReadScope) okioReadScope).path)) {
                    return ((OkioReadScope) okioReadScope).serializer.getDefaultValue();
                }
                BufferedSource bufferedSourceBuffer2 = Okio.buffer(((OkioReadScope) okioReadScope).fileSystem.source(((OkioReadScope) okioReadScope).path));
                try {
                    OkioSerializer<T> okioSerializer2 = ((OkioReadScope) okioReadScope).serializer;
                    anonymousClass1.L$0 = bufferedSourceBuffer2;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.label = 2;
                    from2 = okioSerializer2.readFrom(bufferedSourceBuffer2, anonymousClass1);
                } catch (Throwable th7) {
                    th3 = th7;
                    closeable2 = bufferedSourceBuffer2;
                    if (closeable2 != null) {
                    }
                    th5 = th3;
                    obj = null;
                }
                if (from2 == enumC1371a) {
                    return enumC1371a;
                }
                obj = from2;
                closeable2 = bufferedSourceBuffer2;
                if (closeable2 != null) {
                }
                if (th5 == null) {
                }
            }
        } else {
            if (i11 == 1) {
                closeable = (Closeable) anonymousClass1.L$1;
                okioReadScope2 = (OkioReadScope) anonymousClass1.L$0;
                try {
                    We.l.b(obj);
                    if (closeable == null) {
                        try {
                            closeable.close();
                            th4 = null;
                        } catch (Throwable th8) {
                            th4 = th8;
                        }
                    } else {
                        th4 = null;
                    }
                } catch (Throwable th9) {
                    th2 = th9;
                    if (closeable != null) {
                        try {
                            try {
                                closeable.close();
                            } catch (Throwable th10) {
                                M2.c(th2, th10);
                            }
                        } catch (FileNotFoundException unused2) {
                            okioReadScope = okioReadScope2;
                            if (((OkioReadScope) okioReadScope).fileSystem.exists(((OkioReadScope) okioReadScope).path)) {
                            }
                        }
                    }
                    th4 = th2;
                    obj = null;
                }
                if (th4 == null) {
                    throw th4;
                }
                l.c(obj);
                return obj;
            }
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            closeable2 = (Closeable) anonymousClass1.L$0;
            try {
                We.l.b(obj);
                if (closeable2 != null) {
                    try {
                        closeable2.close();
                    } catch (Throwable th11) {
                        th5 = th11;
                    }
                }
            } catch (Throwable th12) {
                th3 = th12;
                if (closeable2 != null) {
                    try {
                        closeable2.close();
                    } catch (Throwable th13) {
                        M2.c(th3, th13);
                    }
                }
                th5 = th3;
                obj = null;
            }
        }
        if (th5 == null) {
            throw th5;
        }
        l.c(obj);
        return obj;
    }

    public final void checkClose() {
        if (this.closed.get()) {
            throw new IllegalStateException("This scope has already been closed.");
        }
    }

    @Override // androidx.datastore.core.Closeable
    public void close() {
        this.closed.set(true);
    }

    public final FileSystem getFileSystem() {
        return this.fileSystem;
    }

    public final Path getPath() {
        return this.path;
    }

    public final OkioSerializer<T> getSerializer() {
        return this.serializer;
    }

    @Override // androidx.datastore.core.ReadScope
    public Object readData(InterfaceC1188e<? super T> interfaceC1188e) {
        return readData$suspendImpl(this, interfaceC1188e);
    }
}
