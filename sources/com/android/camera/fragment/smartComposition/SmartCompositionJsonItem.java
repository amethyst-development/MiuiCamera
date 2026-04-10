package com.android.camera.fragment.smartComposition;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public class SmartCompositionJsonItem {
    public String aspectRatio;
    public String coverFileName;
    public String fileName;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    public String f14616id;
    public String orientation;

    @NonNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("id=" + this.f14616id);
        sb2.append(",fileName=" + this.fileName);
        sb2.append(",aspectRatio" + this.aspectRatio);
        sb2.append(",coverFileName" + this.coverFileName);
        sb2.append(",orientation" + this.orientation);
        return sb2.toString();
    }
}
