package androidx.datastore.core;

import Cg.m;
import Cg.p;
import Eg.C0833f;
import Eg.F;
import Eg.J;
import Eg.Q;
import Hg.InterfaceC0882e;
import Ng.e;
import We.f;
import We.l;
import We.s;
import af.InterfaceC1188e;
import af.InterfaceC1191h;
import androidx.exifinterface.media.ExifInterface;
import bf.EnumC1371a;
import cf.AbstractC1446c;
import cf.AbstractC1452i;
import cf.InterfaceC1448e;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileLock;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 <2\u00020\u0001:\u0001<B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\r\u001a\u00020\f*\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u000f\u001a\u00020\f*\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ<\u0010\u0016\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00102$\b\u0004\u0010\u0015\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0011H\u0082H¢\u0006\u0004\b\u0016\u0010\u0017J4\u0010\u0019\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00102\u001c\u0010\u0015\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0018H\u0096@¢\u0006\u0004\b\u0019\u0010\u001aJ:\u0010\u001c\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00102\"\u0010\u0015\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u001b\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0011H\u0096@¢\u0006\u0004\b\u001c\u0010\u0017J\u0010\u0010\u001e\u001a\u00020\u001dH\u0096@¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u001dH\u0096@¢\u0006\u0004\b \u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010!R\u001a\u0010\u0005\u001a\u00020\u00048\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b#\u0010$R \u0010&\u001a\b\u0012\u0004\u0012\u00020\f0%8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0014\u0010*\u001a\u00020\b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010,\u001a\u00020\b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b,\u0010+R\u0014\u0010-\u001a\u00020\b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b-\u0010+R\u0014\u0010/\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u001b\u00104\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u0010$R\u001a\u00106\u001a\b\u0012\u0004\u0012\u00020\u0012058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00102R\u001b\u0010;\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\u001a\u0004\b7\u00108*\u0004\b9\u0010:¨\u0006="}, d2 = {"Landroidx/datastore/core/MultiProcessCoordinator;", "Landroidx/datastore/core/InterProcessCoordinator;", "Laf/h;", "context", "Ljava/io/File;", "file", "<init>", "(Laf/h;Ljava/io/File;)V", "", "suffix", "fileWithSuffix", "(Ljava/lang/String;)Ljava/io/File;", "LWe/s;", "createIfNotExists", "(Ljava/io/File;)V", "createParentDirectories", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlin/Function2;", "Landroidx/datastore/core/SharedCounter;", "Laf/e;", "", "block", "withLazyCounter", "(Llf/p;Laf/e;)Ljava/lang/Object;", "Lkotlin/Function1;", "lock", "(Llf/l;Laf/e;)Ljava/lang/Object;", "", "tryLock", "", "getVersion", "(Laf/e;)Ljava/lang/Object;", "incrementAndGetVersion", "Laf/h;", "Ljava/io/File;", "getFile", "()Ljava/io/File;", "LHg/e;", "updateNotifications", "LHg/e;", "getUpdateNotifications", "()LHg/e;", "LOCK_SUFFIX", "Ljava/lang/String;", "VERSION_SUFFIX", "LOCK_ERROR_MESSAGE", "LNg/a;", "inMemoryMutex", "LNg/a;", "lockFile$delegate", "LWe/f;", "getLockFile", "lockFile", "LWe/f;", "lazySharedCounter", "getSharedCounter", "()Landroidx/datastore/core/SharedCounter;", "getSharedCounter$delegate", "(Landroidx/datastore/core/MultiProcessCoordinator;)Ljava/lang/Object;", "sharedCounter", "Companion", "datastore-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MultiProcessCoordinator implements InterProcessCoordinator {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String DEADLOCK_ERROR_MESSAGE = "Resource deadlock would occur";
    private static final long INITIAL_WAIT_MILLIS = 10;
    private static final long MAX_WAIT_MILLIS = 60000;
    private final String LOCK_ERROR_MESSAGE;
    private final String LOCK_SUFFIX;
    private final String VERSION_SUFFIX;
    private final InterfaceC1191h context;
    private final File file;
    private final Ng.a inMemoryMutex;
    private final f<SharedCounter> lazySharedCounter;

    /* JADX INFO: renamed from: lockFile$delegate, reason: from kotlin metadata */
    private final f lockFile;
    private final InterfaceC0882e<s> updateNotifications;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u000f\u0010\u000e¨\u0006\u0010"}, d2 = {"Landroidx/datastore/core/MultiProcessCoordinator$Companion;", "", "<init>", "()V", "Ljava/io/FileOutputStream;", "lockFileStream", "Ljava/nio/channels/FileLock;", "getExclusiveFileLockWithRetryIfDeadlock", "(Ljava/io/FileOutputStream;Laf/e;)Ljava/lang/Object;", "", "DEADLOCK_ERROR_MESSAGE", "Ljava/lang/String;", "", "INITIAL_WAIT_MILLIS", "J", "MAX_WAIT_MILLIS", "datastore-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR  A[MD:():void (m)] (LINE:1) call: androidx.datastore.core.MultiProcessCoordinator.Companion.<init>():void type: THIS */
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Removed duplicated region for block: B:29:0x007e  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x0046 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0076 -> B:27:0x0079). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object getExclusiveFileLockWithRetryIfDeadlock(FileOutputStream fileOutputStream, InterfaceC1188e<? super FileLock> interfaceC1188e) throws IOException {
            MultiProcessCoordinator$Companion$getExclusiveFileLockWithRetryIfDeadlock$1 multiProcessCoordinator$Companion$getExclusiveFileLockWithRetryIfDeadlock$1;
            long j10;
            if (interfaceC1188e instanceof MultiProcessCoordinator$Companion$getExclusiveFileLockWithRetryIfDeadlock$1) {
                multiProcessCoordinator$Companion$getExclusiveFileLockWithRetryIfDeadlock$1 = (MultiProcessCoordinator$Companion$getExclusiveFileLockWithRetryIfDeadlock$1) interfaceC1188e;
                int i10 = multiProcessCoordinator$Companion$getExclusiveFileLockWithRetryIfDeadlock$1.label;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    multiProcessCoordinator$Companion$getExclusiveFileLockWithRetryIfDeadlock$1.label = i10 - Integer.MIN_VALUE;
                } else {
                    multiProcessCoordinator$Companion$getExclusiveFileLockWithRetryIfDeadlock$1 = new MultiProcessCoordinator$Companion$getExclusiveFileLockWithRetryIfDeadlock$1(this, interfaceC1188e);
                }
            }
            Object obj = multiProcessCoordinator$Companion$getExclusiveFileLockWithRetryIfDeadlock$1.result;
            EnumC1371a enumC1371a = EnumC1371a.f11494a;
            int i11 = multiProcessCoordinator$Companion$getExclusiveFileLockWithRetryIfDeadlock$1.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j10 = multiProcessCoordinator$Companion$getExclusiveFileLockWithRetryIfDeadlock$1.J$0;
                fileOutputStream = (FileOutputStream) multiProcessCoordinator$Companion$getExclusiveFileLockWithRetryIfDeadlock$1.L$0;
                l.b(obj);
                j10 *= (long) 2;
                if (j10 <= MultiProcessCoordinator.MAX_WAIT_MILLIS) {
                    FileLock fileLockLock = fileOutputStream.getChannel().lock(0L, Long.MAX_VALUE, false);
                    kotlin.jvm.internal.l.e(fileLockLock, "lockFileStream.getChanne…LUE, /* shared= */ false)");
                    return fileLockLock;
                }
                try {
                } catch (IOException e) {
                    String message = e.getMessage();
                    if (message == null || !p.Q(message, MultiProcessCoordinator.DEADLOCK_ERROR_MESSAGE, false)) {
                        throw e;
                    }
                    multiProcessCoordinator$Companion$getExclusiveFileLockWithRetryIfDeadlock$1.L$0 = fileOutputStream;
                    multiProcessCoordinator$Companion$getExclusiveFileLockWithRetryIfDeadlock$1.J$0 = j10;
                    multiProcessCoordinator$Companion$getExclusiveFileLockWithRetryIfDeadlock$1.label = 1;
                    if (Q.b(j10, multiProcessCoordinator$Companion$getExclusiveFileLockWithRetryIfDeadlock$1) == enumC1371a) {
                        return enumC1371a;
                    }
                }
                FileLock fileLockLock2 = fileOutputStream.getChannel().lock(0L, Long.MAX_VALUE, false);
                kotlin.jvm.internal.l.e(fileLockLock2, "lockFileStream.getChanne…LUE, /* shared= */ false)");
                return fileLockLock2;
            }
            l.b(obj);
            j10 = MultiProcessCoordinator.INITIAL_WAIT_MILLIS;
            if (j10 <= MultiProcessCoordinator.MAX_WAIT_MILLIS) {
            }
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        private Companion() {
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.core.MultiProcessCoordinator$lock$1, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @InterfaceC1448e(c = "androidx.datastore.core.MultiProcessCoordinator", f = "MultiProcessCoordinator.android.kt", l = {211, 47, 48}, m = "lock")
    public static final class AnonymousClass1<T> extends AbstractC1446c {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(InterfaceC1188e<? super AnonymousClass1> interfaceC1188e) {
            super(interfaceC1188e);
        }

        @Override // cf.AbstractC1444a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MultiProcessCoordinator.this.lock(null, this);
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.core.MultiProcessCoordinator$tryLock$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @InterfaceC1448e(c = "androidx.datastore.core.MultiProcessCoordinator", f = "MultiProcessCoordinator.android.kt", l = {62, 87}, m = "tryLock")
    public static final class C12431<T> extends AbstractC1446c {
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C12431(InterfaceC1188e<? super C12431> interfaceC1188e) {
            super(interfaceC1188e);
        }

        @Override // cf.AbstractC1444a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MultiProcessCoordinator.this.tryLock(null, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: androidx.datastore.core.MultiProcessCoordinator$withLazyCounter$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "LEg/F;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    @InterfaceC1448e(c = "androidx.datastore.core.MultiProcessCoordinator$withLazyCounter$2", f = "MultiProcessCoordinator.android.kt", l = {163}, m = "invokeSuspend")
    public static final class AnonymousClass2<T> extends AbstractC1452i implements lf.p<F, InterfaceC1188e<? super T>, Object> {
        final /* synthetic */ lf.p<SharedCounter, InterfaceC1188e<? super T>, Object> $block;
        int label;
        final /* synthetic */ MultiProcessCoordinator this$0;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: lf.p<? super androidx.datastore.core.SharedCounter, ? super af.e<? super T>, ? extends java.lang.Object> */
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(lf.p<? super SharedCounter, ? super InterfaceC1188e<? super T>, ? extends Object> pVar, MultiProcessCoordinator multiProcessCoordinator, InterfaceC1188e<? super AnonymousClass2> interfaceC1188e) {
            super(2, interfaceC1188e);
            this.$block = pVar;
            this.this$0 = multiProcessCoordinator;
        }

        @Override // cf.AbstractC1444a
        public final InterfaceC1188e<s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
            return new AnonymousClass2(this.$block, this.this$0, interfaceC1188e);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Method merged with bridge method: invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
        @Override // lf.p
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Object mo1invoke(F f10, InterfaceC1188e<? super T> interfaceC1188e) {
            return ((AnonymousClass2) create(f10, interfaceC1188e)).invokeSuspend(s.f9920a);
        }

        @Override // cf.AbstractC1444a
        public final Object invokeSuspend(Object obj) {
            EnumC1371a enumC1371a = EnumC1371a.f11494a;
            int i10 = this.label;
            if (i10 == 0) {
                l.b(obj);
                lf.p<SharedCounter, InterfaceC1188e<? super T>, Object> pVar = this.$block;
                SharedCounter sharedCounter = this.this$0.getSharedCounter();
                this.label = 1;
                obj = pVar.mo1invoke(sharedCounter, this);
                if (obj == enumC1371a) {
                    return enumC1371a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l.b(obj);
            }
            return obj;
        }

        public final Object invokeSuspend$$forInline(Object obj) {
            return this.$block.mo1invoke(this.this$0.getSharedCounter(), this);
        }
    }

    public MultiProcessCoordinator(InterfaceC1191h context, File file) {
        kotlin.jvm.internal.l.f(context, "context");
        kotlin.jvm.internal.l.f(file, "file");
        this.context = context;
        this.file = file;
        this.updateNotifications = MulticastFileObserver.INSTANCE.observe(file);
        this.LOCK_SUFFIX = ".lock";
        this.VERSION_SUFFIX = ".version";
        this.LOCK_ERROR_MESSAGE = "fcntl failed: EAGAIN";
        this.inMemoryMutex = e.a();
        this.lockFile = Ag.a.w(new MultiProcessCoordinator$lockFile$2(this));
        this.lazySharedCounter = Ag.a.w(new MultiProcessCoordinator$lazySharedCounter$1(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void createIfNotExists(File file) throws IOException {
        createParentDirectories(file);
        if (file.exists()) {
            return;
        }
        file.createNewFile();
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

    /* JADX INFO: Access modifiers changed from: private */
    public final File fileWithSuffix(String suffix) {
        return new File(this.file.getAbsolutePath() + suffix);
    }

    private final File getLockFile() {
        return (File) this.lockFile.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SharedCounter getSharedCounter() {
        return this.lazySharedCounter.getValue();
    }

    private final <T> Object withLazyCounter(lf.p<? super SharedCounter, ? super InterfaceC1188e<? super T>, ? extends Object> pVar, InterfaceC1188e<? super T> interfaceC1188e) {
        if (this.lazySharedCounter.isInitialized()) {
            return pVar.mo1invoke(getSharedCounter(), interfaceC1188e);
        }
        return C0833f.e(new AnonymousClass2(pVar, this, null), this.context, interfaceC1188e);
    }

    public final File getFile() {
        return this.file;
    }

    @Override // androidx.datastore.core.InterProcessCoordinator
    public InterfaceC0882e<s> getUpdateNotifications() {
        return this.updateNotifications;
    }

    @Override // androidx.datastore.core.InterProcessCoordinator
    public Object getVersion(InterfaceC1188e<? super Integer> interfaceC1188e) {
        if (this.lazySharedCounter.isInitialized()) {
            return new Integer(getSharedCounter().getValue());
        }
        return C0833f.e(new MultiProcessCoordinator$getVersion$$inlined$withLazyCounter$1(this, null), this.context, interfaceC1188e);
    }

    @Override // androidx.datastore.core.InterProcessCoordinator
    public Object incrementAndGetVersion(InterfaceC1188e<? super Integer> interfaceC1188e) {
        if (this.lazySharedCounter.isInitialized()) {
            return new Integer(getSharedCounter().incrementAndGetValue());
        }
        return C0833f.e(new MultiProcessCoordinator$incrementAndGetVersion$$inlined$withLazyCounter$1(this, null), this.context, interfaceC1188e);
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[MOVE]}, finally: {[MOVE, THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:61:0x00e1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:68:? */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:77:0x0022 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX DEBUG: Incorrect finally slice size: {[MOVE, MOVE] complete}, expected: {[MOVE, THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b9 A[Catch: all -> 0x00bd, TRY_ENTER, TRY_LEAVE, TryCatch #7 {all -> 0x00bd, blocks: (B:41:0x00b9, B:55:0x00d7, B:56:0x00da), top: B:77:0x0022, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d7 A[Catch: all -> 0x00bd, TRY_ENTER, TryCatch #7 {all -> 0x00bd, blocks: (B:41:0x00b9, B:55:0x00d7, B:56:0x00da), top: B:77:0x0022, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r0v10, types: [Ng.a] */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.io.Closeable, java.lang.Object, lf.l<? super af.e<? super T>, ? extends java.lang.Object>] */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4, types: [Ng.a] */
    /* JADX WARN: Type inference failed for: r11v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [lf.l] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v23, types: [Ng.a] */
    /* JADX WARN: Type inference failed for: r9v27 */
    /* JADX WARN: Type inference failed for: r9v9 */
    @Override // androidx.datastore.core.InterProcessCoordinator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public <T> Object lock(lf.l<? super InterfaceC1188e<? super T>, ? extends Object> lVar, InterfaceC1188e<? super T> interfaceC1188e) throws Throwable {
        AnonymousClass1 anonymousClass1;
        ?? r10;
        FileOutputStream fileOutputStream;
        Throwable th2;
        ?? r11;
        ?? r92;
        ?? r22;
        java.io.Closeable closeable;
        FileLock fileLock;
        FileLock fileLock2;
        Object objInvoke;
        ?? r02;
        ?? r112;
        if (interfaceC1188e instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) interfaceC1188e;
            int i10 = anonymousClass1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i10 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(interfaceC1188e);
            }
        }
        ?? r113 = anonymousClass1.result;
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        int i11 = anonymousClass1.label;
        try {
            try {
                try {
                    if (i11 == 0) {
                        l.b(r113);
                        Ng.a aVar = this.inMemoryMutex;
                        anonymousClass1.L$0 = this;
                        anonymousClass1.L$1 = lVar;
                        anonymousClass1.L$2 = aVar;
                        anonymousClass1.label = 1;
                        Object objB = aVar.b(anonymousClass1);
                        r10 = lVar;
                        r113 = aVar;
                        if (objB == enumC1371a) {
                            return enumC1371a;
                        }
                    } else {
                        if (i11 != 1) {
                            if (i11 != 2) {
                                if (i11 != 3) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                fileLock = (FileLock) anonymousClass1.L$2;
                                closeable = (java.io.Closeable) anonymousClass1.L$1;
                                Ng.a aVar2 = (Ng.a) anonymousClass1.L$0;
                                try {
                                    l.b(r113);
                                    r02 = aVar2;
                                    r112 = r113;
                                    if (fileLock != null) {
                                        fileLock.release();
                                    }
                                    try {
                                        J.b(closeable, null);
                                        r02.c(null);
                                        return r112;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        r113 = r02;
                                        r113.c(null);
                                        throw th;
                                    }
                                } catch (Throwable th4) {
                                    th2 = th4;
                                    if (fileLock != null) {
                                    }
                                    throw th2;
                                }
                            }
                            closeable = (java.io.Closeable) anonymousClass1.L$2;
                            r92 = (Ng.a) anonymousClass1.L$1;
                            lf.l lVar2 = (lf.l) anonymousClass1.L$0;
                            try {
                                l.b(r113);
                                r22 = lVar2;
                                r92 = r92;
                                r11 = r113;
                                fileLock2 = (FileLock) r11;
                            } catch (Throwable th5) {
                                th2 = th5;
                                fileLock = null;
                                if (fileLock != null) {
                                }
                                throw th2;
                            }
                            try {
                                anonymousClass1.L$0 = r92;
                                anonymousClass1.L$1 = closeable;
                                anonymousClass1.L$2 = fileLock2;
                                anonymousClass1.label = 3;
                                objInvoke = r22.invoke(anonymousClass1);
                                if (objInvoke != enumC1371a) {
                                    return enumC1371a;
                                }
                                r02 = r92;
                                fileLock = fileLock2;
                                r112 = objInvoke;
                                if (fileLock != null) {
                                }
                                J.b(closeable, null);
                                r02.c(null);
                                return r112;
                            } catch (Throwable th6) {
                                fileLock = fileLock2;
                                th2 = th6;
                                if (fileLock != null) {
                                }
                                throw th2;
                            }
                        }
                        Ng.a aVar3 = (Ng.a) anonymousClass1.L$2;
                        boolean z4 = (lf.l<? super InterfaceC1188e<? super T>, ? extends Object>) ((lf.l) anonymousClass1.L$1);
                        MultiProcessCoordinator multiProcessCoordinator = (MultiProcessCoordinator) anonymousClass1.L$0;
                        l.b(r113);
                        r113 = aVar3;
                        this = multiProcessCoordinator;
                        r10 = z4;
                    }
                    Companion companion = INSTANCE;
                    anonymousClass1.L$0 = r10;
                    anonymousClass1.L$1 = r113;
                    anonymousClass1.L$2 = fileOutputStream;
                    anonymousClass1.label = 2;
                    Object exclusiveFileLockWithRetryIfDeadlock = companion.getExclusiveFileLockWithRetryIfDeadlock(fileOutputStream, anonymousClass1);
                    if (exclusiveFileLockWithRetryIfDeadlock == enumC1371a) {
                        return enumC1371a;
                    }
                    ?? r72 = r113;
                    r11 = exclusiveFileLockWithRetryIfDeadlock;
                    r92 = r72;
                    r22 = r10;
                    closeable = fileOutputStream;
                    fileLock2 = (FileLock) r11;
                    anonymousClass1.L$0 = r92;
                    anonymousClass1.L$1 = closeable;
                    anonymousClass1.L$2 = fileLock2;
                    anonymousClass1.label = 3;
                    objInvoke = r22.invoke(anonymousClass1);
                    if (objInvoke != enumC1371a) {
                    }
                } catch (Throwable th7) {
                    th2 = th7;
                    fileLock = null;
                    if (fileLock != null) {
                        fileLock.release();
                    }
                    throw th2;
                }
                fileOutputStream = new FileOutputStream(this.getLockFile());
            } catch (Throwable th8) {
                th = th8;
                r113.c(null);
                throw th;
            }
        } catch (Throwable th9) {
            r113 = anonymousClass1;
            try {
                throw th9;
            } catch (Throwable th10) {
                J.b(lVar, th9);
                throw th10;
            }
        }
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[MOVE]}, finally: {[MOVE, THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:22:0x0055 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:93:0x0027 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX DEBUG: Incorrect finally slice size: {[MOVE] complete}, expected: {[MOVE, THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00e1 A[Catch: all -> 0x00e5, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x00e5, blocks: (B:61:0x00e1, B:75:0x00fc, B:76:0x00ff), top: B:93:0x0027, outer: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00fc A[Catch: all -> 0x00e5, TRY_ENTER, TryCatch #5 {all -> 0x00e5, blocks: (B:61:0x00e1, B:75:0x00fc, B:76:0x00ff), top: B:93:0x0027, outer: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Type inference failed for: r1v0, types: [androidx.datastore.core.MultiProcessCoordinator] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r2v0, types: [lf.p] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [Ng.a] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r4v0, types: [bf.a, java.io.Closeable, java.lang.Object] */
    @Override // androidx.datastore.core.InterProcessCoordinator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public <T> Object tryLock(lf.p<? super Boolean, ? super InterfaceC1188e<? super T>, ? extends Object> pVar, InterfaceC1188e<? super T> interfaceC1188e) throws Throwable {
        C12431 c12431;
        FileLock fileLock;
        String message;
        FileLock fileLockTryLock;
        Ng.a aVar;
        java.io.Closeable closeable;
        Ng.a aVar2;
        boolean z4;
        ?? r12 = this;
        ?? r22 = pVar;
        if (interfaceC1188e instanceof C12431) {
            c12431 = (C12431) interfaceC1188e;
            int i10 = c12431.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c12431.label = i10 - Integer.MIN_VALUE;
            } else {
                c12431 = new C12431(interfaceC1188e);
            }
        }
        Object objMo1invoke = c12431.result;
        ?? r42 = EnumC1371a.f11494a;
        int i11 = c12431.label;
        try {
            try {
                if (i11 == 0) {
                    l.b(objMo1invoke);
                    Ng.a aVar3 = r12.inMemoryMutex;
                    boolean zA = aVar3.a(null);
                    try {
                        if (!zA) {
                            Boolean bool = Boolean.FALSE;
                            c12431.L$0 = aVar3;
                            c12431.Z$0 = zA;
                            c12431.label = 1;
                            objMo1invoke = r22.mo1invoke(bool, c12431);
                            if (objMo1invoke == r42) {
                                return r42;
                            }
                            aVar2 = aVar3;
                            z4 = zA;
                            if (z4) {
                            }
                            return objMo1invoke;
                        }
                        FileInputStream fileInputStream = new FileInputStream(getLockFile());
                        try {
                            try {
                                fileLockTryLock = fileInputStream.getChannel().tryLock(0L, Long.MAX_VALUE, true);
                            } catch (IOException e) {
                                String message2 = e.getMessage();
                                if ((message2 == null || !m.P(message2, r12.LOCK_ERROR_MESSAGE, false)) && ((message = e.getMessage()) == null || !m.P(message, DEADLOCK_ERROR_MESSAGE, false))) {
                                    throw e;
                                }
                                fileLockTryLock = null;
                            }
                            try {
                                Boolean boolValueOf = Boolean.valueOf(fileLockTryLock != null);
                                c12431.L$0 = aVar3;
                                c12431.L$1 = fileInputStream;
                                c12431.L$2 = fileLockTryLock;
                                c12431.Z$0 = zA;
                                c12431.label = 2;
                                objMo1invoke = r22.mo1invoke(boolValueOf, c12431);
                                if (objMo1invoke == r42) {
                                    return r42;
                                }
                                fileLock = fileLockTryLock;
                                aVar = aVar3;
                                r12 = zA;
                                closeable = fileInputStream;
                                if (fileLock != null) {
                                }
                                J.b(closeable, null);
                                if (r12 != 0) {
                                }
                                return objMo1invoke;
                            } catch (Throwable th2) {
                                th = th2;
                                fileLock = fileLockTryLock;
                                if (fileLock != null) {
                                }
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            fileLock = null;
                            if (fileLock != null) {
                            }
                            throw th;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        r22 = aVar3;
                        r12 = zA;
                    }
                } else {
                    if (i11 == 1) {
                        z4 = c12431.Z$0;
                        aVar2 = (Ng.a) c12431.L$0;
                        l.b(objMo1invoke);
                        if (z4) {
                            aVar2.c(null);
                        }
                        return objMo1invoke;
                    }
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    boolean z7 = c12431.Z$0;
                    fileLock = (FileLock) c12431.L$2;
                    closeable = (java.io.Closeable) c12431.L$1;
                    aVar = (Ng.a) c12431.L$0;
                    try {
                        l.b(objMo1invoke);
                        r12 = z7;
                        if (fileLock != null) {
                            fileLock.release();
                        }
                        try {
                            J.b(closeable, null);
                            if (r12 != 0) {
                                aVar.c(null);
                            }
                            return objMo1invoke;
                        } catch (Throwable th5) {
                            th = th5;
                            r22 = aVar;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        if (fileLock != null) {
                            fileLock.release();
                        }
                        throw th;
                    }
                }
            } catch (Throwable th7) {
                r22 = c12431;
                try {
                    throw th7;
                } catch (Throwable th8) {
                    J.b(r42, th7);
                    throw th8;
                }
            }
        } catch (Throwable th9) {
            th = th9;
        }
        if (r12 != 0) {
            r22.c(null);
        }
        throw th;
    }
}
