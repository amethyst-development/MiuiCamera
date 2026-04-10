package androidx.datastore.migrations;

import We.f;
import We.l;
import We.s;
import Xe.u;
import af.InterfaceC1188e;
import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.concurrent.futures.a;
import androidx.datastore.core.DataMigration;
import androidx.exifinterface.media.ExifInterface;
import bf.EnumC1371a;
import cf.AbstractC1446c;
import cf.AbstractC1452i;
import cf.InterfaceC1448e;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;
import lf.p;
import lf.q;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010#\n\u0002\b\u0004\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u00013B\u0089\u0001\b\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012$\b\u0002\u0010\r\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\t\u0012(\u0010\u0010\u001a$\b\u0001\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000e\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0014\u0010\u0015Bw\b\u0017\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012$\b\u0002\u0010\r\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\t\u0012(\u0010\u0010\u001a$\b\u0001\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000e¢\u0006\u0004\b\u0014\u0010\u0016By\b\u0017\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0017\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012$\b\u0002\u0010\r\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\t\u0012(\u0010\u0010\u001a$\b\u0001\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000e¢\u0006\u0004\b\u0014\u0010\u0018J\u001f\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001cH\u0002¢\u0006\u0004\b \u0010!J\u0018\u0010#\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b#\u0010$J\u0018\u0010\u0010\u001a\u00028\u00002\u0006\u0010\"\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\u0010\u0010$J\u0010\u0010%\u001a\u00020\u0019H\u0096@¢\u0006\u0004\b%\u0010&R0\u0010\r\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010'R6\u0010\u0010\u001a$\b\u0001\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010(R\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010)R\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010*R\u001b\u0010/\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u001c\u00101\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u0001008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102¨\u00064"}, d2 = {"Landroidx/datastore/migrations/SharedPreferencesMigration;", ExifInterface.GPS_DIRECTION_TRUE, "Landroidx/datastore/core/DataMigration;", "Lkotlin/Function0;", "Landroid/content/SharedPreferences;", "produceSharedPreferences", "", "", "keysToMigrate", "Lkotlin/Function2;", "Laf/e;", "", "", "shouldRunMigration", "Lkotlin/Function3;", "Landroidx/datastore/migrations/SharedPreferencesView;", "migrate", "Landroid/content/Context;", "context", "name", "<init>", "(Llf/a;Ljava/util/Set;Llf/p;Llf/q;Landroid/content/Context;Ljava/lang/String;)V", "(Llf/a;Ljava/util/Set;Llf/p;Llf/q;)V", "sharedPreferencesName", "(Landroid/content/Context;Ljava/lang/String;Ljava/util/Set;Llf/p;Llf/q;)V", "LWe/s;", "deleteSharedPreferences", "(Landroid/content/Context;Ljava/lang/String;)V", "Ljava/io/File;", "getSharedPrefsFile", "(Landroid/content/Context;Ljava/lang/String;)Ljava/io/File;", "prefsFile", "getSharedPrefsBackup", "(Ljava/io/File;)Ljava/io/File;", "currentData", "shouldMigrate", "(Ljava/lang/Object;Laf/e;)Ljava/lang/Object;", "cleanUp", "(Laf/e;)Ljava/lang/Object;", "Llf/p;", "Llf/q;", "Landroid/content/Context;", "Ljava/lang/String;", "sharedPrefs$delegate", "LWe/f;", "getSharedPrefs", "()Landroid/content/SharedPreferences;", "sharedPrefs", "", "keySet", "Ljava/util/Set;", "Api24Impl", "datastore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SharedPreferencesMigration<T> implements DataMigration<T> {
    private final Context context;
    private final Set<String> keySet;
    private final q<SharedPreferencesView, T, InterfaceC1188e<? super T>, Object> migrate;
    private final String name;

    /* JADX INFO: renamed from: sharedPrefs$delegate, reason: from kotlin metadata */
    private final f sharedPrefs;
    private final p<T, InterfaceC1188e<? super Boolean>, Object> shouldRunMigration;

    /* JADX INFO: renamed from: androidx.datastore.migrations.SharedPreferencesMigration$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0002H\u008a@"}, d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, "it"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @InterfaceC1448e(c = "androidx.datastore.migrations.SharedPreferencesMigration$1", f = "SharedPreferencesMigration.android.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends AbstractC1452i implements p<T, InterfaceC1188e<? super Boolean>, Object> {
        int label;

        public AnonymousClass1(InterfaceC1188e<? super AnonymousClass1> interfaceC1188e) {
            super(2, interfaceC1188e);
        }

        @Override // cf.AbstractC1444a
        public final InterfaceC1188e<s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
            return new AnonymousClass1(interfaceC1188e);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Method merged with bridge method: invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
        @Override // lf.p
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo1invoke(T t10, InterfaceC1188e<? super Boolean> interfaceC1188e) {
            return ((AnonymousClass1) create(t10, interfaceC1188e)).invokeSuspend(s.f9920a);
        }

        @Override // cf.AbstractC1444a
        public final Object invokeSuspend(Object obj) {
            EnumC1371a enumC1371a = EnumC1371a.f11494a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l.b(obj);
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.migrations.SharedPreferencesMigration$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0002H\u008a@"}, d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, "it"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @InterfaceC1448e(c = "androidx.datastore.migrations.SharedPreferencesMigration$2", f = "SharedPreferencesMigration.android.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends AbstractC1452i implements p<T, InterfaceC1188e<? super Boolean>, Object> {
        int label;

        public AnonymousClass2(InterfaceC1188e<? super AnonymousClass2> interfaceC1188e) {
            super(2, interfaceC1188e);
        }

        @Override // cf.AbstractC1444a
        public final InterfaceC1188e<s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
            return new AnonymousClass2(interfaceC1188e);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Method merged with bridge method: invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
        @Override // lf.p
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo1invoke(T t10, InterfaceC1188e<? super Boolean> interfaceC1188e) {
            return ((AnonymousClass2) create(t10, interfaceC1188e)).invokeSuspend(s.f9920a);
        }

        @Override // cf.AbstractC1444a
        public final Object invokeSuspend(Object obj) {
            EnumC1371a enumC1371a = EnumC1371a.f11494a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l.b(obj);
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.migrations.SharedPreferencesMigration$3, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0002H\u008a@"}, d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, "it"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @InterfaceC1448e(c = "androidx.datastore.migrations.SharedPreferencesMigration$3", f = "SharedPreferencesMigration.android.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass3 extends AbstractC1452i implements p<T, InterfaceC1188e<? super Boolean>, Object> {
        int label;

        public AnonymousClass3(InterfaceC1188e<? super AnonymousClass3> interfaceC1188e) {
            super(2, interfaceC1188e);
        }

        @Override // cf.AbstractC1444a
        public final InterfaceC1188e<s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
            return new AnonymousClass3(interfaceC1188e);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Method merged with bridge method: invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
        @Override // lf.p
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo1invoke(T t10, InterfaceC1188e<? super Boolean> interfaceC1188e) {
            return ((AnonymousClass3) create(t10, interfaceC1188e)).invokeSuspend(s.f9920a);
        }

        @Override // cf.AbstractC1444a
        public final Object invokeSuspend(Object obj) {
            EnumC1371a enumC1371a = EnumC1371a.f11494a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l.b(obj);
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.migrations.SharedPreferencesMigration$4, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroid/content/SharedPreferences;", ExifInterface.GPS_DIRECTION_TRUE, "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class AnonymousClass4 extends Lambda implements InterfaceC2906a<SharedPreferences> {
        final /* synthetic */ Context $context;
        final /* synthetic */ String $sharedPreferencesName;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(Context context, String str) {
            super(0);
            this.$context = context;
            this.$sharedPreferencesName = str;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Method merged with bridge method: invoke()Ljava/lang/Object; */
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // lf.InterfaceC2906a
        public final SharedPreferences invoke() {
            SharedPreferences sharedPreferences = this.$context.getSharedPreferences(this.$sharedPreferencesName, 0);
            kotlin.jvm.internal.l.e(sharedPreferences, "context.getSharedPrefere…me, Context.MODE_PRIVATE)");
            return sharedPreferences;
        }
    }

    @RequiresApi(24)
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bÃ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007¨\u0006\t"}, d2 = {"Landroidx/datastore/migrations/SharedPreferencesMigration$Api24Impl;", "", "()V", "deleteSharedPreferences", "", "context", "Landroid/content/Context;", "name", "", "datastore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Api24Impl {
        public static final Api24Impl INSTANCE = new Api24Impl();

        private Api24Impl() {
        }

        @DoNotInline
        public static final boolean deleteSharedPreferences(Context context, String name) {
            kotlin.jvm.internal.l.f(context, "context");
            kotlin.jvm.internal.l.f(name, "name");
            return context.deleteSharedPreferences(name);
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.migrations.SharedPreferencesMigration$shouldMigrate$1, reason: invalid class name and case insensitive filesystem */
    @InterfaceC1448e(c = "androidx.datastore.migrations.SharedPreferencesMigration", f = "SharedPreferencesMigration.android.kt", l = {151}, m = "shouldMigrate")
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class C12471 extends AbstractC1446c {
        Object L$0;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ SharedPreferencesMigration<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12471(SharedPreferencesMigration<T> sharedPreferencesMigration, InterfaceC1188e<? super C12471> interfaceC1188e) {
            super(interfaceC1188e);
            this.this$0 = sharedPreferencesMigration;
        }

        @Override // cf.AbstractC1444a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.shouldMigrate(null, this);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SharedPreferencesMigration(Context context, String sharedPreferencesName, Set<String> keysToMigrate, q<? super SharedPreferencesView, ? super T, ? super InterfaceC1188e<? super T>, ? extends Object> migrate) {
        this(context, sharedPreferencesName, keysToMigrate, null, migrate, 8, null);
        kotlin.jvm.internal.l.f(context, "context");
        kotlin.jvm.internal.l.f(sharedPreferencesName, "sharedPreferencesName");
        kotlin.jvm.internal.l.f(keysToMigrate, "keysToMigrate");
        kotlin.jvm.internal.l.f(migrate, "migrate");
    }

    private final void deleteSharedPreferences(Context context, String name) {
        Api24Impl.deleteSharedPreferences(context, name);
    }

    private final SharedPreferences getSharedPrefs() {
        return (SharedPreferences) this.sharedPrefs.getValue();
    }

    private final File getSharedPrefsBackup(File prefsFile) {
        return new File(prefsFile.getPath() + ".bak");
    }

    private final File getSharedPrefsFile(Context context, String name) {
        return new File(new File(context.getApplicationInfo().dataDir, "shared_prefs"), a.g(name, ".xml"));
    }

    @Override // androidx.datastore.core.DataMigration
    public Object cleanUp(InterfaceC1188e<? super s> interfaceC1188e) throws IOException {
        Context context;
        String str;
        SharedPreferences.Editor editorEdit = getSharedPrefs().edit();
        Set<String> set = this.keySet;
        if (set == null) {
            editorEdit.clear();
        } else {
            Iterator<T> it = set.iterator();
            while (it.hasNext()) {
                editorEdit.remove((String) it.next());
            }
        }
        if (!editorEdit.commit()) {
            throw new IOException("Unable to delete migrated keys from SharedPreferences.");
        }
        if (getSharedPrefs().getAll().isEmpty() && (context = this.context) != null && (str = this.name) != null) {
            deleteSharedPreferences(context, str);
        }
        Set<String> set2 = this.keySet;
        if (set2 != null) {
            set2.clear();
        }
        return s.f9920a;
    }

    @Override // androidx.datastore.core.DataMigration
    public Object migrate(T t10, InterfaceC1188e<? super T> interfaceC1188e) {
        return this.migrate.invoke(new SharedPreferencesView(getSharedPrefs(), this.keySet), t10, interfaceC1188e);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.datastore.core.DataMigration
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object shouldMigrate(T t10, InterfaceC1188e<? super Boolean> interfaceC1188e) {
        C12471 c12471;
        if (interfaceC1188e instanceof C12471) {
            c12471 = (C12471) interfaceC1188e;
            int i10 = c12471.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c12471.label = i10 - Integer.MIN_VALUE;
            } else {
                c12471 = new C12471(this, interfaceC1188e);
            }
        }
        Object objMo1invoke = c12471.result;
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        int i11 = c12471.label;
        boolean z4 = true;
        if (i11 == 0) {
            l.b(objMo1invoke);
            p<T, InterfaceC1188e<? super Boolean>, Object> pVar = this.shouldRunMigration;
            c12471.L$0 = this;
            c12471.label = 1;
            objMo1invoke = pVar.mo1invoke(t10, c12471);
            if (objMo1invoke == enumC1371a) {
                return enumC1371a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (SharedPreferencesMigration) c12471.L$0;
            l.b(objMo1invoke);
        }
        if (!((Boolean) objMo1invoke).booleanValue()) {
            return Boolean.FALSE;
        }
        Set<String> set = this.keySet;
        if (set == null) {
            Map<String, ?> all = this.getSharedPrefs().getAll();
            kotlin.jvm.internal.l.e(all, "sharedPrefs.all");
            if (all.isEmpty()) {
                z4 = false;
            }
        } else {
            SharedPreferences sharedPrefs = this.getSharedPrefs();
            if (set == null || !set.isEmpty()) {
                Iterator<T> it = set.iterator();
                while (it.hasNext()) {
                    if (sharedPrefs.contains((String) it.next())) {
                        break;
                    }
                }
                z4 = false;
            }
        }
        return Boolean.valueOf(z4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SharedPreferencesMigration(Context context, String sharedPreferencesName, q<? super SharedPreferencesView, ? super T, ? super InterfaceC1188e<? super T>, ? extends Object> migrate) {
        this(context, sharedPreferencesName, null, null, migrate, 12, null);
        kotlin.jvm.internal.l.f(context, "context");
        kotlin.jvm.internal.l.f(sharedPreferencesName, "sharedPreferencesName");
        kotlin.jvm.internal.l.f(migrate, "migrate");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SharedPreferencesMigration(InterfaceC2906a<? extends SharedPreferences> produceSharedPreferences, Set<String> keysToMigrate, q<? super SharedPreferencesView, ? super T, ? super InterfaceC1188e<? super T>, ? extends Object> migrate) {
        this(produceSharedPreferences, keysToMigrate, (p) null, migrate, 4, (DefaultConstructorMarker) null);
        kotlin.jvm.internal.l.f(produceSharedPreferences, "produceSharedPreferences");
        kotlin.jvm.internal.l.f(keysToMigrate, "keysToMigrate");
        kotlin.jvm.internal.l.f(migrate, "migrate");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SharedPreferencesMigration(InterfaceC2906a<? extends SharedPreferences> produceSharedPreferences, q<? super SharedPreferencesView, ? super T, ? super InterfaceC1188e<? super T>, ? extends Object> migrate) {
        this(produceSharedPreferences, (Set) null, (p) null, migrate, 6, (DefaultConstructorMarker) null);
        kotlin.jvm.internal.l.f(produceSharedPreferences, "produceSharedPreferences");
        kotlin.jvm.internal.l.f(migrate, "migrate");
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: lf.p<? super T, ? super af.e<? super java.lang.Boolean>, ? extends java.lang.Object> */
    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: lf.q<? super androidx.datastore.migrations.SharedPreferencesView, ? super T, ? super af.e<? super T>, ? extends java.lang.Object> */
    /* JADX WARN: Multi-variable type inference failed */
    private SharedPreferencesMigration(InterfaceC2906a<? extends SharedPreferences> interfaceC2906a, Set<String> set, p<? super T, ? super InterfaceC1188e<? super Boolean>, ? extends Object> pVar, q<? super SharedPreferencesView, ? super T, ? super InterfaceC1188e<? super T>, ? extends Object> qVar, Context context, String str) {
        this.shouldRunMigration = pVar;
        this.migrate = qVar;
        this.context = context;
        this.name = str;
        this.sharedPrefs = Ag.a.w(interfaceC2906a);
        this.keySet = set == SharedPreferencesMigration_androidKt.getMIGRATE_ALL_KEYS() ? null : u.v0(set);
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0011: CONSTRUCTOR 
      (wrap:lf.a<? extends android.content.SharedPreferences>:?: CAST (lf.a<? extends android.content.SharedPreferences>) (r8v0 lf.a))
      (wrap:java.util.Set<java.lang.String>:?: CAST (java.util.Set<java.lang.String>) (r9v0 java.util.Set))
      (wrap:lf.p:?: TERNARY null = ((wrap:int:0x0000: ARITH (r14v0 int) & (4 int) A[WRAPPED]) != (0 int)) ? (wrap:lf.p:0x0007: CONSTRUCTOR (null af.e) A[MD:(af.e<? super androidx.datastore.migrations.SharedPreferencesMigration$1>):void (m), WRAPPED] (LINE:14) call: androidx.datastore.migrations.SharedPreferencesMigration.1.<init>(af.e):void type: CONSTRUCTOR) : (r10v0 lf.p))
      (r11v0 lf.q)
      (r12v0 android.content.Context)
      (r13v0 java.lang.String)
     A[MD:(lf.a<? extends android.content.SharedPreferences>, java.util.Set<java.lang.String>, lf.p<? super T, ? super af.e<? super java.lang.Boolean>, ? extends java.lang.Object>, lf.q<? super androidx.datastore.migrations.SharedPreferencesView, ? super T, ? super af.e<? super T>, ? extends java.lang.Object>, android.content.Context, java.lang.String):void (m)] (LINE:15) call: androidx.datastore.migrations.SharedPreferencesMigration.<init>(lf.a, java.util.Set, lf.p, lf.q, android.content.Context, java.lang.String):void type: THIS */
    public /* synthetic */ SharedPreferencesMigration(InterfaceC2906a interfaceC2906a, Set set, p pVar, q qVar, Context context, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((InterfaceC2906a<? extends SharedPreferences>) interfaceC2906a, (Set<String>) set, (i10 & 4) != 0 ? new AnonymousClass1(null) : pVar, qVar, context, str);
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0012: CONSTRUCTOR 
      (wrap:lf.a<? extends android.content.SharedPreferences>:?: CAST (lf.a<? extends android.content.SharedPreferences>) (r1v0 lf.a))
      (wrap:java.util.Set<java.lang.String>:?: CAST (java.util.Set<java.lang.String>) (wrap:java.util.Set:?: TERNARY null = ((wrap:int:0x0000: ARITH (r5v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? (wrap:java.util.Set:0x0004: INVOKE  STATIC call: androidx.datastore.migrations.SharedPreferencesMigration_androidKt.getMIGRATE_ALL_KEYS():java.util.Set A[MD:():java.util.Set<java.lang.String> (m), WRAPPED] (LINE:16)) : (r2v0 java.util.Set)))
      (wrap:lf.p:?: TERNARY null = ((wrap:int:0x0008: ARITH (r5v0 int) & (4 int) A[WRAPPED]) != (0 int)) ? (wrap:lf.p:0x000f: CONSTRUCTOR (null af.e) A[MD:(af.e<? super androidx.datastore.migrations.SharedPreferencesMigration$2>):void (m), WRAPPED] (LINE:17) call: androidx.datastore.migrations.SharedPreferencesMigration.2.<init>(af.e):void type: CONSTRUCTOR) : (r3v0 lf.p))
      (r4v0 lf.q)
     A[MD:(lf.a<? extends android.content.SharedPreferences>, java.util.Set<java.lang.String>, lf.p<? super T, ? super af.e<? super java.lang.Boolean>, ? extends java.lang.Object>, lf.q<? super androidx.datastore.migrations.SharedPreferencesView, ? super T, ? super af.e<? super T>, ? extends java.lang.Object>):void (m)] (LINE:18) call: androidx.datastore.migrations.SharedPreferencesMigration.<init>(lf.a, java.util.Set, lf.p, lf.q):void type: THIS */
    public /* synthetic */ SharedPreferencesMigration(InterfaceC2906a interfaceC2906a, Set set, p pVar, q qVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((InterfaceC2906a<? extends SharedPreferences>) interfaceC2906a, (Set<String>) ((i10 & 2) != 0 ? SharedPreferencesMigration_androidKt.getMIGRATE_ALL_KEYS() : set), (i10 & 4) != 0 ? new AnonymousClass2(null) : pVar, qVar);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SharedPreferencesMigration(InterfaceC2906a<? extends SharedPreferences> produceSharedPreferences, Set<String> keysToMigrate, p<? super T, ? super InterfaceC1188e<? super Boolean>, ? extends Object> shouldRunMigration, q<? super SharedPreferencesView, ? super T, ? super InterfaceC1188e<? super T>, ? extends Object> migrate) {
        this(produceSharedPreferences, keysToMigrate, shouldRunMigration, migrate, (Context) null, (String) null);
        kotlin.jvm.internal.l.f(produceSharedPreferences, "produceSharedPreferences");
        kotlin.jvm.internal.l.f(keysToMigrate, "keysToMigrate");
        kotlin.jvm.internal.l.f(shouldRunMigration, "shouldRunMigration");
        kotlin.jvm.internal.l.f(migrate, "migrate");
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0018: CONSTRUCTOR 
      (r7v0 android.content.Context)
      (r8v0 java.lang.String)
      (wrap:java.util.Set:0x0008: TERNARY null = ((wrap:int:0x0000: ARITH (r12v0 int) & (4 int) A[WRAPPED]) != (0 int)) ? (wrap:java.util.Set:0x0004: INVOKE  STATIC call: androidx.datastore.migrations.SharedPreferencesMigration_androidKt.getMIGRATE_ALL_KEYS():java.util.Set A[MD:():java.util.Set<java.lang.String> (m), WRAPPED] (LINE:20)) : (r9v0 java.util.Set))
      (wrap:lf.p:?: TERNARY null = ((wrap:int:0x0009: ARITH (r12v0 int) & (8 int) A[WRAPPED]) != (0 int)) ? (wrap:lf.p:0x0010: CONSTRUCTOR (null af.e) A[MD:(af.e<? super androidx.datastore.migrations.SharedPreferencesMigration$3>):void (m), WRAPPED] (LINE:21) call: androidx.datastore.migrations.SharedPreferencesMigration.3.<init>(af.e):void type: CONSTRUCTOR) : (r10v0 lf.p))
      (r11v0 lf.q)
     A[MD:(android.content.Context, java.lang.String, java.util.Set<java.lang.String>, lf.p<? super T, ? super af.e<? super java.lang.Boolean>, ? extends java.lang.Object>, lf.q<? super androidx.datastore.migrations.SharedPreferencesView, ? super T, ? super af.e<? super T>, ? extends java.lang.Object>):void (m)] (LINE:22) call: androidx.datastore.migrations.SharedPreferencesMigration.<init>(android.content.Context, java.lang.String, java.util.Set, lf.p, lf.q):void type: THIS */
    public /* synthetic */ SharedPreferencesMigration(Context context, String str, Set set, p pVar, q qVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, (i10 & 4) != 0 ? SharedPreferencesMigration_androidKt.getMIGRATE_ALL_KEYS() : set, (i10 & 8) != 0 ? new AnonymousClass3(null) : pVar, qVar);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SharedPreferencesMigration(Context context, String sharedPreferencesName, Set<String> keysToMigrate, p<? super T, ? super InterfaceC1188e<? super Boolean>, ? extends Object> shouldRunMigration, q<? super SharedPreferencesView, ? super T, ? super InterfaceC1188e<? super T>, ? extends Object> migrate) {
        this(new AnonymousClass4(context, sharedPreferencesName), keysToMigrate, shouldRunMigration, migrate, context, sharedPreferencesName);
        kotlin.jvm.internal.l.f(context, "context");
        kotlin.jvm.internal.l.f(sharedPreferencesName, "sharedPreferencesName");
        kotlin.jvm.internal.l.f(keysToMigrate, "keysToMigrate");
        kotlin.jvm.internal.l.f(shouldRunMigration, "shouldRunMigration");
        kotlin.jvm.internal.l.f(migrate, "migrate");
    }
}
