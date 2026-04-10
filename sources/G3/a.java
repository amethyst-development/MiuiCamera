package G3;

import A.O;
import G3.e;
import H.m;
import Kd.e;
import O1.C0967a;
import P5.AbstractC0984a;
import S3.g;
import a3.C1158a;
import a3.C1159b;
import android.graphics.Typeface;
import android.media.Image;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.android.camera.fragment.aiwatermark.FragmentBaseWatermark;
import com.android.camera.fragment.aiwatermark.adapter.WatermarkAdapter;
import com.android.camera.fragment.beauty.BaseImageTextAdapter;
import com.android.camera.fragment.dialog.KitTwoTypeGuideDialogFragment;
import com.android.camera.fragment.diraudio.FragmentDirectionAudio;
import com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.mark.MarketFontText;
import com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.mark.MarketResponse;
import com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.textstyle.MarketTextStyle;
import com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.textstyle.TextStyle;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.google.firebase.crashlytics.AnalyticsDeferredProxy;
import com.google.firebase.crashlytics.internal.analytics.AnalyticsEventLogger;
import com.miui.mediaeditor.apiservice.exception.ApiException;
import com.xiaomi.ocr.sdk_ocr.OCREngine;
import gb.C2641a;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Predicate;
import j6.C2802g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.function.Function;
import kotlin.jvm.internal.l;
import lc.C2901c;
import miuix.visual.check.VisualCheckGroup;
import qa.C3189a;
import rb.h;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements AbstractC0984a.j, BaseImageTextAdapter.a, ObservableOnSubscribe, VisualCheckGroup.b, Predicate, AnalyticsEventLogger, C2901c.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2998a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(Object obj, int i10) {
        this.f2998a = i10;
        this.b = obj;
    }

    @Override // lc.C2901c.a
    public void b(int i10, String str) {
        ((h.b) this.b).b(i10, str);
    }

    @Override // miuix.visual.check.VisualCheckGroup.b
    public void c(VisualCheckGroup visualCheckGroup, int i10) {
        int i11 = i10 == Sb.e.mode_checkbox_left ? 0 : 1;
        KitTwoTypeGuideDialogFragment kitTwoTypeGuideDialogFragment = (KitTwoTypeGuideDialogFragment) this.b;
        kitTwoTypeGuideDialogFragment.f14028i = i11;
        kitTwoTypeGuideDialogFragment.hb();
    }

    public void d(boolean z4) {
        C3189a c3189a = (C3189a) this.b;
        c3189a.getClass();
        if (!V9.a.a()) {
            c3189a.f(z4);
            return;
        }
        C2641a c2641a = c3189a.f27674a;
        OCREngine oCREngine = c2641a.f22232a.get();
        if (oCREngine != null && c2641a.a()) {
            oCREngine.stopOCRRegionDetect();
            c3189a.f27675c.postValue(Boolean.FALSE);
            Log.d("OCRManager", "stopRegionDetection: stopped", new Object[0]);
        }
    }

    @Override // com.android.camera.fragment.beauty.BaseImageTextAdapter.a
    public void d1(final int i10, boolean z4, View view) {
        final m itemAt;
        final String str;
        boolean zBooleanValue;
        Object obj = this.b;
        int i11 = 0;
        switch (this.f2998a) {
            case 1:
                FragmentBaseWatermark fragmentBaseWatermark = (FragmentBaseWatermark) obj;
                if (!z4) {
                    itemAt = fragmentBaseWatermark.d.getItemAt(i10);
                    str = itemAt.f3225a;
                    LogU.i("FragmentBaseWatermark", "onClick: index=" + i10 + " key=" + str);
                    int itemCount = fragmentBaseWatermark.d.getItemCount();
                    fragmentBaseWatermark.f13502a = i10;
                    fragmentBaseWatermark.Yf(i10, itemCount, true);
                    str.getClass();
                    switch (str) {
                        case "location_time_1":
                        case "location_time_2":
                        case "longitude_latitude":
                        case "location":
                            final WatermarkAdapter watermarkAdapter = fragmentBaseWatermark.d;
                            watermarkAdapter.getClass();
                            g gVar = g.a.f8386a;
                            final X3.g gVar2 = (X3.g) gVar.c(X3.g.class);
                            final FragmentActivity fragmentActivity = watermarkAdapter.b;
                            if (fragmentActivity == null || !C2802g.d() || N3.d.c()) {
                                zBooleanValue = ((Boolean) gVar.d(X3.g.class).map(new Function() { // from class: S1.a
                                    @Override // java.util.function.Function
                                    public final Object apply(Object obj2) {
                                        WatermarkAdapter watermarkAdapter2 = watermarkAdapter;
                                        watermarkAdapter2.getClass();
                                        return Boolean.valueOf(((X3.g) obj2).ic(null, new e(watermarkAdapter2, str, i10, itemAt)));
                                    }
                                }).orElse(Boolean.valueOf(N3.d.c()))).booleanValue();
                            } else {
                                C2802g.b(fragmentActivity).subscribe(new Consumer() { // from class: S1.b
                                    @Override // io.reactivex.functions.Consumer
                                    public final void accept(Object obj2) {
                                        X3.g gVar3;
                                        WatermarkAdapter watermarkAdapter2 = watermarkAdapter;
                                        watermarkAdapter2.getClass();
                                        if ((((Boolean) obj2).booleanValue() || !C2802g.d()) && (gVar3 = gVar2) != null) {
                                            gVar3.ic(fragmentActivity, new e(watermarkAdapter2, str, i10, itemAt));
                                        }
                                    }
                                }, new S1.c(i11));
                                fragmentActivity.setShowWhenLocked(false);
                                zBooleanValue = false;
                            }
                            Log.d("WatermarkAdapter", O.b("check location permission: ", zBooleanValue), new Object[0]);
                            if (zBooleanValue) {
                                q3.b.j().f(true);
                                watermarkAdapter.j(str, i10, itemAt);
                                break;
                            }
                            break;
                        default:
                            fragmentBaseWatermark.d.j(str, i10, itemAt);
                            break;
                    }
                } else {
                    fragmentBaseWatermark.getClass();
                    Log.d("FragmentBaseWatermark", "user touch the same item. do nothing.", new Object[0]);
                    break;
                }
                break;
            default:
                FragmentDirectionAudio.ah((FragmentDirectionAudio) obj, i10, z4);
                break;
        }
    }

    @Override // com.google.firebase.crashlytics.internal.analytics.AnalyticsEventLogger
    public void logEvent(String str, Bundle bundle) {
        ((AnalyticsDeferredProxy) this.b).lambda$getAnalyticsEventLogger$1(str, bundle);
    }

    @Override // P5.AbstractC0984a.j
    public boolean onPreviewFrame(Image image, AbstractC0984a abstractC0984a, int i10) {
        long timestamp;
        AtomicInteger atomicInteger;
        int i11;
        ConcurrentHashMap concurrentHashMap;
        LinkedList<Image> linkedList;
        e eVar = (e) this.b;
        AtomicBoolean atomicBoolean = eVar.e;
        if (!atomicBoolean.get()) {
            return true;
        }
        if (!atomicBoolean.get()) {
            image.close();
            return false;
        }
        ReentrantReadWriteLock.WriteLock writeLock = eVar.f3005g;
        writeLock.lock();
        try {
            try {
                timestamp = image.getTimestamp();
                atomicInteger = eVar.d;
                i11 = atomicInteger.get();
                concurrentHashMap = eVar.f3003c;
                linkedList = eVar.f3002a;
            } catch (Exception e) {
                Log.e("CacheImageDecoder", "error onPreviewFrame " + e, new Object[0]);
            }
            if (i11 < 20) {
                atomicInteger.getAndIncrement();
                linkedList.add(image);
                concurrentHashMap.put(Long.valueOf(timestamp), image);
            } else {
                if (linkedList.size() <= 0) {
                    Log.e("CacheImageDecoder", "oooh, we got max images acquired, but no one closed", new Object[0]);
                    image.close();
                    writeLock.unlock();
                    return false;
                }
                Image imageRemoveFirst = linkedList.removeFirst();
                concurrentHashMap.remove(Long.valueOf(imageRemoveFirst.getTimestamp()));
                imageRemoveFirst.close();
                atomicInteger.getAndSet(20);
                linkedList.addLast(image);
                concurrentHashMap.put(Long.valueOf(timestamp), image);
            }
            LinkedList linkedList2 = eVar.b;
            if (!linkedList2.isEmpty()) {
                Iterator it = linkedList2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    e.a aVar = (e.a) it.next();
                    if (aVar.f3010a <= timestamp) {
                        it.remove();
                        Log.i("CacheImageDecoder", "wait one incoming ts: " + timestamp + " waiting ts: " + aVar.f3010a, new Object[0]);
                        aVar.f3010a = timestamp;
                        int width = image.getWidth();
                        int height = image.getHeight();
                        String.valueOf(System.currentTimeMillis());
                        eVar.a(timestamp, width, height, aVar.e);
                        break;
                    }
                }
            }
            writeLock.unlock();
            return false;
        } catch (Throwable th2) {
            writeLock.unlock();
            throw th2;
        }
    }

    @Override // io.reactivex.ObservableOnSubscribe
    public void subscribe(ObservableEmitter emitter) {
        l.f(emitter, "emitter");
        MarketResponse marketResponse = (MarketResponse) this.b;
        if (marketResponse.getApiCode() != 0) {
            String apiMessage = marketResponse.getApiMessage();
            l.e(apiMessage, "getApiMessage(...)");
            emitter.onError(new ApiException(apiMessage, ApiException.a.i.f18097a, null, 4, null));
            emitter.onComplete();
            return;
        }
        List<MarketFontText.MarketFontResponse> cards = ((MarketFontText) marketResponse.getApiData()).getCards();
        l.e(cards, "getCards(...)");
        List<MarketFontText.MarketFontResponse> list = cards;
        ArrayList<TextStyle> arrayList = new ArrayList(Xe.m.y(list, 10));
        for (MarketFontText.MarketFontResponse marketFontResponse : list) {
            MarketTextStyle marketTextStyle = new MarketTextStyle(0);
            marketTextStyle.f15340i = marketFontResponse.getDownloadUrl();
            marketTextStyle.f15341j = marketFontResponse.getProductId();
            marketTextStyle.f15347h = marketFontResponse.getIndex();
            marketTextStyle.f15342k = marketFontResponse.getName();
            marketTextStyle.f15343l = marketFontResponse.getLang();
            marketTextStyle.f15344m = marketFontResponse.getSourceUrl();
            marketTextStyle.f10413c = marketFontResponse.getName();
            marketTextStyle.d = marketFontResponse.getIcon();
            marketTextStyle.b = marketFontResponse.getType();
            arrayList.add(marketTextStyle);
        }
        long[] jArr = C1158a.f10700a;
        if (arrayList.size() > 0) {
            for (TextStyle textStyle : arrayList) {
                if ("type_local".equals((String) textStyle.b)) {
                    textStyle.f15345f = TextStyle.j().f15345f;
                    textStyle.f15346g = 1;
                } else if ("type_extra".equals((String) textStyle.b) && C1159b.a(textStyle.i()) != null) {
                    textStyle.f15345f = Typeface.createFromFile(textStyle.i());
                    textStyle.f15346g = 1;
                }
            }
        }
        emitter.onNext(arrayList);
        emitter.onComplete();
    }

    @Override // io.reactivex.functions.Predicate
    public boolean test(Object p02) {
        l.f(p02, "p0");
        return ((Boolean) ((C0967a) this.b).invoke(p02)).booleanValue();
    }
}
