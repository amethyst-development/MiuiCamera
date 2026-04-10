package com.xiaomi.camera.location.internal;

import androidx.annotation.Keep;
import androidx.exifinterface.media.ExifInterface;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.onetrack.api.al;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\r\u001a\u00028\u0000HÆ\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J(\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00028\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0018\u0010\u0003\u001a\u00028\u00008\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/xiaomi/camera/location/internal/BaseResponse;", ExifInterface.GPS_DIRECTION_TRUE, "", al.f19774N, "status", "", "<init>", "(Ljava/lang/Object;I)V", "getResult", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getStatus", "()I", "component1", "component2", "copy", "(Ljava/lang/Object;I)Lcom/xiaomi/camera/location/internal/BaseResponse;", "equals", "", "other", "hashCode", "toString", "", "reverse-geocoding_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class BaseResponse<T> {

    @SerializedName(al.f19774N)
    private final T result;

    @SerializedName("status")
    private final int status;

    public BaseResponse(T t10, int i10) {
        this.result = t10;
        this.status = i10;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.xiaomi.camera.location.internal.BaseResponse */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BaseResponse copy$default(BaseResponse baseResponse, Object obj, int i10, int i11, Object obj2) {
        if ((i11 & 1) != 0) {
            obj = baseResponse.result;
        }
        if ((i11 & 2) != 0) {
            i10 = baseResponse.status;
        }
        return baseResponse.copy(obj, i10);
    }

    public final T component1() {
        return this.result;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    public final BaseResponse<T> copy(T result, int status) {
        return new BaseResponse<>(result, status);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BaseResponse)) {
            return false;
        }
        BaseResponse baseResponse = (BaseResponse) other;
        return l.a(this.result, baseResponse.result) && this.status == baseResponse.status;
    }

    public final T getResult() {
        return this.result;
    }

    public final int getStatus() {
        return this.status;
    }

    public int hashCode() {
        T t10 = this.result;
        return Integer.hashCode(this.status) + ((t10 == null ? 0 : t10.hashCode()) * 31);
    }

    public String toString() {
        return "BaseResponse(result=" + this.result + ", status=" + this.status + ")";
    }
}
