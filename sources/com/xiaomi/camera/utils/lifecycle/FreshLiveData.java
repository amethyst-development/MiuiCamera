package com.xiaomi.camera.utils.lifecycle;

import androidx.exifinterface.media.ExifInterface;
import androidx.view.LifecycleOwner;
import androidx.view.MutableLiveData;
import androidx.view.Observer;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u0011*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002:\u0002\u0011\u0012B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J \u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u000e\u0010\u000b\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000\fH\u0016J\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u000fR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/xiaomi/camera/utils/lifecycle/FreshLiveData;", ExifInterface.GPS_DIRECTION_TRUE, "Landroidx/lifecycle/MutableLiveData;", "<init>", "()V", "version", "", "observe", "", "owner", "Landroidx/lifecycle/LifecycleOwner;", "observer", "Landroidx/lifecycle/Observer;", "setValue", "value", "(Ljava/lang/Object;)V", "postValue", "Companion", "ObserverWrapper", "common-utils_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FreshLiveData<T> extends MutableLiveData<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile int f18581a = -1;

    public static final class a<T> implements Observer<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Observer<? super T> f18582a;
        public final FreshLiveData<T> b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f18583c;

        public a(Observer<? super T> observer, FreshLiveData<T> liveData) {
            l.f(observer, "observer");
            l.f(liveData, "liveData");
            this.f18582a = observer;
            this.b = liveData;
            this.f18583c = liveData.f18581a;
        }

        @Override // androidx.view.Observer
        public final void onChanged(T t10) {
            if (this.f18583c >= this.b.f18581a) {
                return;
            }
            this.f18583c = this.b.f18581a;
            this.f18582a.onChanged(t10);
        }
    }

    @Override // androidx.view.LiveData
    public final void observe(LifecycleOwner owner, Observer<? super T> observer) {
        l.f(owner, "owner");
        l.f(observer, "observer");
        super.observe(owner, new a(observer, this));
    }

    @Override // androidx.view.MutableLiveData, androidx.view.LiveData
    public final void postValue(T value) {
        this.f18581a++;
        super.postValue(value);
    }

    @Override // androidx.view.MutableLiveData, androidx.view.LiveData
    public final void setValue(T value) {
        this.f18581a++;
        super.setValue(value);
    }
}
