package androidx.datastore.core.okio;

import A.M2;
import We.s;
import af.InterfaceC1188e;
import androidx.datastore.core.WriteScope;
import androidx.exifinterface.media.ExifInterface;
import bf.EnumC1371a;
import cf.AbstractC1446c;
import cf.InterfaceC1448e;
import com.xiaomi.onetrack.api.al;
import java.io.Closeable;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import okio.BufferedSink;
import okio.FileHandle;
import okio.FileSystem;
import okio.Okio;
import okio.Path;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B%\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/datastore/core/okio/OkioWriteScope;", ExifInterface.GPS_DIRECTION_TRUE, "Landroidx/datastore/core/okio/OkioReadScope;", "Landroidx/datastore/core/WriteScope;", "Lokio/FileSystem;", "fileSystem", "Lokio/Path;", al.f19770I, "Landroidx/datastore/core/okio/OkioSerializer;", "serializer", "<init>", "(Lokio/FileSystem;Lokio/Path;Landroidx/datastore/core/okio/OkioSerializer;)V", "value", "LWe/s;", "writeData", "(Ljava/lang/Object;Laf/e;)Ljava/lang/Object;", "datastore-core-okio"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class OkioWriteScope<T> extends OkioReadScope<T> implements WriteScope<T> {

    /* JADX INFO: renamed from: androidx.datastore.core.okio.OkioWriteScope$writeData$1, reason: invalid class name */
    @InterfaceC1448e(c = "androidx.datastore.core.okio.OkioWriteScope", f = "OkioStorage.kt", l = {216}, m = "writeData")
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class AnonymousClass1 extends AbstractC1446c {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ OkioWriteScope<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(OkioWriteScope<T> okioWriteScope, InterfaceC1188e<? super AnonymousClass1> interfaceC1188e) {
            super(interfaceC1188e);
            this.this$0 = okioWriteScope;
        }

        @Override // cf.AbstractC1444a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.writeData(null, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OkioWriteScope(FileSystem fileSystem, Path path, OkioSerializer<T> serializer) {
        super(fileSystem, path, serializer);
        l.f(fileSystem, "fileSystem");
        l.f(path, "path");
        l.f(serializer, "serializer");
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:14:0x0034 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:50:0x00a3 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:69:? */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0096 A[Catch: all -> 0x00a3, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x00a3, blocks: (B:44:0x0096, B:52:0x00a5, B:19:0x0052), top: B:67:0x0052 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a5 A[Catch: all -> 0x00a3, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x00a3, blocks: (B:44:0x0096, B:52:0x00a5, B:19:0x0052), top: B:67:0x0052 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0085 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00a8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.lang.Object, okio.FileHandle] */
    /* JADX WARN: Type inference failed for: r10v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v8, types: [okio.FileHandle] */
    @Override // androidx.datastore.core.WriteScope
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object writeData(T t10, InterfaceC1188e<? super s> interfaceC1188e) throws Throwable {
        AnonymousClass1 anonymousClass1;
        ?? r02;
        Closeable closeable;
        s sVar;
        Throwable th2;
        ?? r10;
        s sVar2;
        ?? r92;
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
        Throwable th3 = null;
        if (i11 == 0) {
            We.l.b(obj);
            checkClose();
            ?? OpenReadWrite = getFileSystem().openReadWrite(getPath());
            try {
                BufferedSink bufferedSinkBuffer = Okio.buffer(FileHandle.sink$default(OpenReadWrite, 0L, 1, null));
                try {
                    OkioSerializer<T> serializer = getSerializer();
                    anonymousClass1.L$0 = OpenReadWrite;
                    anonymousClass1.L$1 = OpenReadWrite;
                    anonymousClass1.L$2 = bufferedSinkBuffer;
                    anonymousClass1.label = 1;
                    if (serializer.writeTo(t10, bufferedSinkBuffer, anonymousClass1) == enumC1371a) {
                        return enumC1371a;
                    }
                    ?? r93 = OpenReadWrite;
                    r02 = r93;
                    closeable = bufferedSinkBuffer;
                    r92 = r93;
                } catch (Throwable th4) {
                    th = th4;
                    r02 = OpenReadWrite;
                    closeable = bufferedSinkBuffer;
                    if (closeable != null) {
                        try {
                            closeable.close();
                        } catch (Throwable th5) {
                            try {
                                M2.c(th, th5);
                            } catch (Throwable th6) {
                                th = th6;
                                OpenReadWrite = r02;
                                if (OpenReadWrite != 0) {
                                }
                                th3 = th;
                                sVar = null;
                            }
                        }
                    }
                    th2 = th;
                    r10 = r02;
                    sVar2 = null;
                }
            } catch (Throwable th7) {
                th = th7;
                if (OpenReadWrite != 0) {
                    try {
                        OpenReadWrite.close();
                    } catch (Throwable th8) {
                        M2.c(th, th8);
                    }
                }
                th3 = th;
                sVar = null;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            closeable = (Closeable) anonymousClass1.L$2;
            FileHandle fileHandle = (FileHandle) anonymousClass1.L$1;
            r02 = (Closeable) anonymousClass1.L$0;
            try {
                We.l.b(obj);
                r02 = r02;
                r92 = fileHandle;
            } catch (Throwable th9) {
                th = th9;
                if (closeable != null) {
                }
                th2 = th;
                r10 = r02;
                sVar2 = null;
            }
        }
        r92.flush();
        sVar2 = s.f9920a;
        if (closeable != null) {
            try {
                closeable.close();
                th2 = null;
            } catch (Throwable th10) {
                th2 = th10;
            }
            r10 = r02;
            if (th2 == null) {
                throw th2;
            }
            l.c(sVar2);
            sVar = s.f9920a;
            if (r10 != 0) {
                try {
                    r10.close();
                } catch (Throwable th11) {
                    th3 = th11;
                }
            }
        } else {
            th2 = null;
            r10 = r02;
            if (th2 == null) {
            }
        }
        if (th3 != null) {
            throw th3;
        }
        l.c(sVar);
        return s.f9920a;
    }
}
