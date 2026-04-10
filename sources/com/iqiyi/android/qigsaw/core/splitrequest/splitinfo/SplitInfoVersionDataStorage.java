package com.iqiyi.android.qigsaw.core.splitrequest.splitinfo;

import java.io.Closeable;

/* JADX INFO: loaded from: classes3.dex */
interface SplitInfoVersionDataStorage extends Closeable {
    SplitInfoVersionData readVersionData();

    boolean updateVersionData(SplitInfoVersionData splitInfoVersionData);
}
