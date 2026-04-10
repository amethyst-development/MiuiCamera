package com.android.camera.module.loader.camera2;

import android.hardware.camera2.CaptureRequest;
import android.os.Parcel;
import android.os.Parcelable;
import com.android.camera.log.Log;

/* JADX INFO: loaded from: classes2.dex */
public class FocusTask implements Parcelable {
    public static final Parcelable.Creator<FocusTask> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f15663a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f15664c;
    public boolean d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f15665f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f15666g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f15667h;

    public class a implements Parcelable.Creator<FocusTask> {
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final FocusTask createFromParcel(Parcel parcel) {
            return new FocusTask(parcel);
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final FocusTask[] newArray(int i10) {
            return new FocusTask[i10];
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public FocusTask(int i10) {
        this.e = -1;
        this.f15665f = false;
        this.f15666g = false;
        this.f15663a = i10;
        this.b = System.currentTimeMillis();
    }

    public final long c() {
        if (this.b != 0) {
            return this.f15664c;
        }
        throw new RuntimeException("unknown focus time");
    }

    public final boolean d() {
        return this.f15664c == 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final void e(CaptureRequest captureRequest) {
        this.e = captureRequest.hashCode();
        Log.d("FocusTask", "setRequest the task=" + hashCode() + ", request=" + this.e, new Object[0]);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f15663a);
        parcel.writeLong(this.b);
        parcel.writeLong(this.f15664c);
        parcel.writeByte(this.d ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.e);
        parcel.writeByte(this.f15665f ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f15666g ? (byte) 1 : (byte) 0);
    }

    public FocusTask(Parcel parcel) {
        this.e = -1;
        this.f15665f = false;
        this.f15666g = false;
        this.f15663a = parcel.readInt();
        this.b = parcel.readLong();
        this.f15664c = parcel.readLong();
        this.d = parcel.readByte() != 0;
        this.e = parcel.readInt();
        this.f15665f = parcel.readByte() != 0;
        this.f15666g = parcel.readByte() != 0;
    }
}
