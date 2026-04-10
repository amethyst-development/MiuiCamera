package com.android.camera.module.video;

import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ArrayList<String> f15822a;
    public static final ArrayList<String> b;

    static {
        ArrayList<String> arrayList = new ArrayList<>(8);
        f15822a = arrayList;
        ArrayList<String> arrayList2 = new ArrayList<>(8);
        b = arrayList2;
        arrayList.add("slow_motion_480");
        arrayList.add("slow_motion_960");
        arrayList.add("slow_motion_1920");
        arrayList.add("slow_motion_3840");
        arrayList2.add("slow_motion_120");
        arrayList2.add("slow_motion_240");
        arrayList2.add("slow_motion_480_direct");
        arrayList2.add("slow_motion_960_direct");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final int a(String str) {
        if (str == null) {
            return PsExtractor.VIDEO_STREAM_MASK;
        }
        switch (str.hashCode()) {
            case -1299788783:
                if (!str.equals("slow_motion_1920")) {
                }
                break;
            case -1299730100:
                if (!str.equals("slow_motion_3840")) {
                }
                break;
            case -1150304479:
                if (str.equals("slow_motion_480")) {
                }
                break;
            case -1150299736:
                str.equals("slow_motion_960");
                break;
        }
        return PsExtractor.VIDEO_STREAM_MASK;
    }
}
