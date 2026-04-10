package com.android.camera.ui;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public interface J {
    default String getCurrentValue() {
        return "";
    }

    default int getRealCount() {
        return 0;
    }

    default int getRotate() {
        return 0;
    }

    default void initDataList(s5.d dVar, List<String> list, String str) {
    }

    default Object mapPositionToValue(float f10) {
        return "";
    }

    default float mapValueToPosition(String componentValue) {
        kotlin.jvm.internal.l.f(componentValue, "componentValue");
        return 0.0f;
    }

    default boolean needFuzzy() {
        return false;
    }

    default void onCustomWheelScroll(boolean z4) {
    }

    default void updateColor(boolean z4) {
    }
}
