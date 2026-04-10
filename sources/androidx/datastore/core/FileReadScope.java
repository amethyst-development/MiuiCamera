package androidx.datastore.core;

import Eg.J;
import af.InterfaceC1188e;
import androidx.exifinterface.media.ExifInterface;
import bf.EnumC1371a;
import cf.AbstractC1446c;
import cf.InterfaceC1448e;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0004¢\u0006\u0004\b\u000e\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00038\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Landroidx/datastore/core/FileReadScope;", ExifInterface.GPS_DIRECTION_TRUE, "Landroidx/datastore/core/ReadScope;", "Ljava/io/File;", "file", "Landroidx/datastore/core/Serializer;", "serializer", "<init>", "(Ljava/io/File;Landroidx/datastore/core/Serializer;)V", "readData", "(Laf/e;)Ljava/lang/Object;", "LWe/s;", "close", "()V", "checkNotClosed", "Ljava/io/File;", "getFile", "()Ljava/io/File;", "Landroidx/datastore/core/Serializer;", "getSerializer", "()Landroidx/datastore/core/Serializer;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "closed", "Ljava/util/concurrent/atomic/AtomicBoolean;", "datastore-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class FileReadScope<T> implements ReadScope<T> {
    private final java.util.concurrent.atomic.AtomicBoolean closed;
    private final File file;
    private final Serializer<T> serializer;

    /* JADX INFO: renamed from: androidx.datastore.core.FileReadScope$readData$1, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @InterfaceC1448e(c = "androidx.datastore.core.FileReadScope", f = "FileStorage.kt", l = {169, 178}, m = "readData$suspendImpl")
    public static final class AnonymousClass1<T> extends AbstractC1446c {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ FileReadScope<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(FileReadScope<T> fileReadScope, InterfaceC1188e<? super AnonymousClass1> interfaceC1188e) {
            super(interfaceC1188e);
            this.this$0 = fileReadScope;
        }

        @Override // cf.AbstractC1444a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FileReadScope.readData$suspendImpl(this.this$0, this);
        }
    }

    public FileReadScope(File file, Serializer<T> serializer) {
        l.f(file, "file");
        l.f(serializer, "serializer");
        this.file = file;
        this.serializer = serializer;
        this.closed = new java.util.concurrent.atomic.AtomicBoolean(false);
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:22:0x0047 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:65:0x0021 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v11, types: [androidx.datastore.core.FileReadScope] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static <T> Object readData$suspendImpl(FileReadScope<T> fileReadScope, InterfaceC1188e<? super T> interfaceC1188e) {
        AnonymousClass1 anonymousClass1;
        Throwable th2;
        java.io.Closeable closeable;
        java.io.Closeable closeable2;
        Throwable th3;
        if (interfaceC1188e instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) interfaceC1188e;
            int i10 = anonymousClass1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i10 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(fileReadScope, interfaceC1188e);
            }
        }
        Object obj = anonymousClass1.result;
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        ?? r22 = anonymousClass1.label;
        try {
        } catch (FileNotFoundException unused) {
            fileReadScope = (FileReadScope<T>) r22;
            if (((FileReadScope) fileReadScope).file.exists()) {
                return ((FileReadScope) fileReadScope).serializer.getDefaultValue();
            }
            FileInputStream fileInputStream = new FileInputStream(((FileReadScope) fileReadScope).file);
            try {
                Serializer<T> serializer = ((FileReadScope) fileReadScope).serializer;
                anonymousClass1.L$0 = fileInputStream;
                anonymousClass1.L$1 = null;
                anonymousClass1.label = 2;
                Object from = serializer.readFrom(fileInputStream, anonymousClass1);
                if (from == enumC1371a) {
                    return enumC1371a;
                }
                obj = from;
                closeable = fileInputStream;
                J.b(closeable, null);
                return obj;
            } catch (Throwable th4) {
                th2 = th4;
                closeable = fileInputStream;
                try {
                    throw th2;
                } finally {
                }
            }
        }
        if (r22 != 0) {
            if (r22 != 1) {
                if (r22 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                closeable = (java.io.Closeable) anonymousClass1.L$0;
                try {
                    We.l.b(obj);
                    J.b(closeable, null);
                    return obj;
                } catch (Throwable th5) {
                    th2 = th5;
                    throw th2;
                }
            }
            closeable2 = (java.io.Closeable) anonymousClass1.L$1;
            r22 = (FileReadScope) anonymousClass1.L$0;
            try {
                We.l.b(obj);
                J.b(closeable2, null);
                return obj;
            } catch (Throwable th6) {
                th3 = th6;
                try {
                    throw th3;
                } finally {
                }
            }
        }
        We.l.b(obj);
        fileReadScope.checkNotClosed();
        try {
            FileInputStream fileInputStream2 = new FileInputStream(((FileReadScope) fileReadScope).file);
            try {
                Serializer<T> serializer2 = ((FileReadScope) fileReadScope).serializer;
                anonymousClass1.L$0 = fileReadScope;
                anonymousClass1.L$1 = fileInputStream2;
                anonymousClass1.label = 1;
                Object from2 = serializer2.readFrom(fileInputStream2, anonymousClass1);
                if (from2 == enumC1371a) {
                    return enumC1371a;
                }
                closeable2 = fileInputStream2;
                obj = from2;
                J.b(closeable2, null);
                return obj;
            } catch (Throwable th7) {
                r22 = fileReadScope;
                closeable2 = fileInputStream2;
                th3 = th7;
                throw th3;
            }
        } catch (FileNotFoundException unused2) {
            if (((FileReadScope) fileReadScope).file.exists()) {
            }
        }
    }

    public final void checkNotClosed() {
        if (this.closed.get()) {
            throw new IllegalStateException("This scope has already been closed.");
        }
    }

    @Override // androidx.datastore.core.Closeable
    public void close() {
        this.closed.set(true);
    }

    public final File getFile() {
        return this.file;
    }

    public final Serializer<T> getSerializer() {
        return this.serializer;
    }

    @Override // androidx.datastore.core.ReadScope
    public Object readData(InterfaceC1188e<? super T> interfaceC1188e) {
        return readData$suspendImpl(this, interfaceC1188e);
    }
}
