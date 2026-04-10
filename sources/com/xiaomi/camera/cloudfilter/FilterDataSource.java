package com.xiaomi.camera.cloudfilter;

import Ae.b;
import Ag.a;
import D7.e;
import D7.i;
import Eg.C0833f;
import Eg.C0843k;
import Eg.F;
import Eg.J;
import Eg.X;
import J9.c;
import We.f;
import We.k;
import We.l;
import We.s;
import af.InterfaceC1188e;
import bf.EnumC1371a;
import cf.AbstractC1452i;
import cf.InterfaceC1448e;
import com.android.camera.log.Log;
import com.xiaomi.camera.cloudfilter.database.base.FilterDatabase;
import com.xiaomi.camera.cloudfilter.database.entity.ResourceDownloadInfo;
import com.xiaomi.camera.cloudfilter.entity.CloudFilterData;
import com.xiaomi.camera.cloudfilter.util.Encode;
import com.xiaomi.camera.cloudfilter.validate.Verifier;
import java.io.File;
import java.io.FileInputStream;
import java.io.Serializable;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import lf.p;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0086@¢\u0006\u0002\u0010\u0010J\u0018\u0010\u0011\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0012\u001a\u00020\u0013H\u0082@¢\u0006\u0002\u0010\u0014J\u0016\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0006H\u0086@¢\u0006\u0002\u0010\u0017J\u001e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0013H\u0086@¢\u0006\u0002\u0010\u001bR'\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\t¨\u0006\u001d"}, d2 = {"Lcom/xiaomi/camera/cloudfilter/FilterDataSource;", "", "<init>", "()V", "downloadInfoMap", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lcom/xiaomi/camera/cloudfilter/database/entity/ResourceDownloadInfo;", "getDownloadInfoMap", "()Ljava/util/concurrent/ConcurrentHashMap;", "downloadInfoMap$delegate", "Lkotlin/Lazy;", "loadCloudFilter", "Lcom/xiaomi/camera/cloudfilter/entity/CloudFilterData;", "supportCvType", "", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadCloudFilterInternal", "filterModule", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isResourceExist", "filterId", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "downloadSuccess", "", "fullFilePath", "(ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "cloud-filter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FilterDataSource {
    private static final String CLOUD_ITEM_KEY = "filter_config";
    private static final String FILTER_LEICA_MODULE = "camera_app_filter_leica";
    private static final String FILTER_NOT_LEICA_MODULE = "camera_app_filter_none_leica";
    private static final String TAG = "FilterDataSource";
    private final f downloadInfoMap$delegate = a.w(new c(5));

    /* JADX INFO: renamed from: com.xiaomi.camera.cloudfilter.FilterDataSource$downloadSuccess$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Result;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @InterfaceC1448e(c = "com.xiaomi.camera.cloudfilter.FilterDataSource$downloadSuccess$2", f = "FilterDataSource.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends AbstractC1452i implements p<F, InterfaceC1188e<? super k<? extends Integer>>, Object> {
        final /* synthetic */ int $filterId;
        final /* synthetic */ String $fullFilePath;
        int label;
        final /* synthetic */ FilterDataSource this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, int i10, FilterDataSource filterDataSource, InterfaceC1188e<? super AnonymousClass2> interfaceC1188e) {
            super(2, interfaceC1188e);
            this.$fullFilePath = str;
            this.$filterId = i10;
            this.this$0 = filterDataSource;
        }

        @Override // cf.AbstractC1444a
        public final InterfaceC1188e<s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
            return new AnonymousClass2(this.$fullFilePath, this.$filterId, this.this$0, interfaceC1188e);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(F f10, InterfaceC1188e<? super k<Integer>> interfaceC1188e) {
            return ((AnonymousClass2) create(f10, interfaceC1188e)).invokeSuspend(s.f9920a);
        }

        /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
        @Override // cf.AbstractC1444a
        public final Object invokeSuspend(Object obj) {
            Serializable serializableA;
            EnumC1371a enumC1371a = EnumC1371a.f11494a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l.b(obj);
            FileInputStream fileInputStream = new FileInputStream(this.$fullFilePath);
            try {
                try {
                    MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                    byte[] bArr = new byte[4096];
                    while (true) {
                        int i10 = fileInputStream.read(bArr);
                        if (i10 <= 0) {
                            break;
                        }
                        messageDigest.update(bArr, 0, i10);
                    }
                    String strByteArrayToHexString = Encode.byteArrayToHexString(messageDigest.digest());
                    J.b(fileInputStream, null);
                    int i11 = this.$filterId;
                    String str = this.$fullFilePath;
                    kotlin.jvm.internal.l.c(strByteArrayToHexString);
                    ResourceDownloadInfo resourceDownloadInfo = new ResourceDownloadInfo(i11, str, strByteArrayToHexString);
                    FilterDataSource filterDataSource = this.this$0;
                    int i12 = this.$filterId;
                    if (FilterDatabase.INSTANCE.getInstance().resourceDownloadDao().insert(resourceDownloadInfo) != -1) {
                        filterDataSource.getDownloadInfoMap().put(new Integer(i12), resourceDownloadInfo);
                        serializableA = new Integer(17);
                    } else {
                        serializableA = l.a(new Throwable("insert database failed"));
                    }
                    return new k(serializableA);
                } catch (NoSuchAlgorithmException e) {
                    throw new RuntimeException("NoSuchAlgorithmException", e);
                }
            } finally {
            }
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // lf.p
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Object mo1invoke(F f10, InterfaceC1188e<? super k<? extends Integer>> interfaceC1188e) {
            return invoke2(f10, (InterfaceC1188e<? super k<Integer>>) interfaceC1188e);
        }
    }

    /* JADX INFO: renamed from: com.xiaomi.camera.cloudfilter.FilterDataSource$isResourceExist$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @InterfaceC1448e(c = "com.xiaomi.camera.cloudfilter.FilterDataSource$isResourceExist$2", f = "FilterDataSource.kt", l = {}, m = "invokeSuspend")
    public static final class C21842 extends AbstractC1452i implements p<F, InterfaceC1188e<? super Boolean>, Object> {
        final /* synthetic */ int $filterId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C21842(int i10, InterfaceC1188e<? super C21842> interfaceC1188e) {
            super(2, interfaceC1188e);
            this.$filterId = i10;
        }

        @Override // cf.AbstractC1444a
        public final InterfaceC1188e<s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
            return new C21842(this.$filterId, interfaceC1188e);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Method merged with bridge method: invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
        @Override // lf.p
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo1invoke(F f10, InterfaceC1188e<? super Boolean> interfaceC1188e) {
            return ((C21842) create(f10, interfaceC1188e)).invokeSuspend(s.f9920a);
        }

        @Override // cf.AbstractC1444a
        public final Object invokeSuspend(Object obj) {
            boolean zVerify;
            EnumC1371a enumC1371a = EnumC1371a.f11494a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l.b(obj);
            ResourceDownloadInfo downloadInfo = FilterDatabase.INSTANCE.getInstance().resourceDownloadDao().getDownloadInfo(this.$filterId);
            if (downloadInfo != null) {
                zVerify = new Verifier.Md5(downloadInfo.getMd5()).verify(new File(downloadInfo.getSavedPath()));
            } else {
                zVerify = false;
            }
            return Boolean.valueOf(zVerify);
        }
    }

    /* JADX INFO: renamed from: com.xiaomi.camera.cloudfilter.FilterDataSource$loadCloudFilter$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/xiaomi/camera/cloudfilter/entity/CloudFilterData;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @InterfaceC1448e(c = "com.xiaomi.camera.cloudfilter.FilterDataSource$loadCloudFilter$2", f = "FilterDataSource.kt", l = {38}, m = "invokeSuspend")
    public static final class C21852 extends AbstractC1452i implements p<F, InterfaceC1188e<? super CloudFilterData>, Object> {
        final /* synthetic */ boolean $supportCvType;
        Object L$0;
        int label;
        final /* synthetic */ FilterDataSource this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C21852(boolean z4, FilterDataSource filterDataSource, InterfaceC1188e<? super C21852> interfaceC1188e) {
            super(2, interfaceC1188e);
            this.$supportCvType = z4;
            this.this$0 = filterDataSource;
        }

        @Override // cf.AbstractC1444a
        public final InterfaceC1188e<s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
            return new C21852(this.$supportCvType, this.this$0, interfaceC1188e);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Method merged with bridge method: invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
        @Override // lf.p
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo1invoke(F f10, InterfaceC1188e<? super CloudFilterData> interfaceC1188e) {
            return ((C21852) create(f10, interfaceC1188e)).invokeSuspend(s.f9920a);
        }

        @Override // cf.AbstractC1444a
        public final Object invokeSuspend(Object obj) throws Throwable {
            EnumC1371a enumC1371a = EnumC1371a.f11494a;
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    l.b(obj);
                    String str = this.$supportCvType ? FilterDataSource.FILTER_LEICA_MODULE : FilterDataSource.FILTER_NOT_LEICA_MODULE;
                    FilterDataSource filterDataSource = this.this$0;
                    this.L$0 = null;
                    this.label = 1;
                    obj = filterDataSource.loadCloudFilterInternal(str, this);
                    if (obj == enumC1371a) {
                        return enumC1371a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    l.b(obj);
                }
                return (CloudFilterData) obj;
            } catch (Exception unused) {
                return null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConcurrentHashMap downloadInfoMap_delegate$lambda$0() {
        return new ConcurrentHashMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ConcurrentHashMap<Integer, ResourceDownloadInfo> getDownloadInfoMap() {
        return (ConcurrentHashMap) this.downloadInfoMap$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object loadCloudFilterInternal(final String str, InterfaceC1188e<? super CloudFilterData> interfaceC1188e) throws Throwable {
        final C0843k c0843k = new C0843k(1, b.m(interfaceC1188e));
        c0843k.s();
        D7.b.c(str, new e() { // from class: com.xiaomi.camera.cloudfilter.FilterDataSource$loadCloudFilterInternal$2$1
            @Override // D7.e
            public final void onRequestResult(i<G7.i> iVar) {
                if (!iVar.a()) {
                    Object obj = iVar.f1905a;
                    Throwable th2 = obj instanceof i.a ? ((i.a) obj).f1906a : null;
                    if (th2 != null) {
                        c0843k.resumeWith(l.a(th2));
                        return;
                    }
                    return;
                }
                try {
                    CloudFilterData cloudFilterData = (CloudFilterData) D7.b.a(CloudFilterData.class, str, "filter_config");
                    Log.v("FilterDataSource", "loadCloudFilter success");
                    c0843k.resumeWith(cloudFilterData);
                } catch (Exception e) {
                    c0843k.resumeWith(l.a(e));
                }
            }
        }, 4);
        Object objQ = c0843k.q();
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        return objQ;
    }

    public final Object downloadSuccess(int i10, String str, InterfaceC1188e<? super s> interfaceC1188e) {
        Lg.c cVar = X.f2441a;
        Object objE = C0833f.e(new AnonymousClass2(str, i10, this, null), Lg.b.f5006a, interfaceC1188e);
        return objE == EnumC1371a.f11494a ? objE : s.f9920a;
    }

    public final Object isResourceExist(int i10, InterfaceC1188e<? super Boolean> interfaceC1188e) {
        Lg.c cVar = X.f2441a;
        return C0833f.e(new C21842(i10, null), Lg.b.f5006a, interfaceC1188e);
    }

    public final Object loadCloudFilter(boolean z4, InterfaceC1188e<? super CloudFilterData> interfaceC1188e) {
        Lg.c cVar = X.f2441a;
        return C0833f.e(new C21852(z4, this, null), Lg.b.f5006a, interfaceC1188e);
    }
}
