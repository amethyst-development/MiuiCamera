package com.faceunity.core.entity;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002Re\u0010\u0003\u001aV\u0012\u0004\u0012\u00020\u0005\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b`\t0\u0004j*\u0012\u0004\u0012\u00020\u0005\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b`\t`\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR-\u0010\r\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0006j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b`\t¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fRe\u0010\u0010\u001aV\u0012\u0004\u0012\u00020\u0005\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007`\t0\u0004j*\u0012\u0004\u0012\u00020\u0005\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007`\t`\n¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00070\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00070\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R-\u0010\u001a\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001b0\u0006j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001b`\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u000fRe\u0010\u001d\u001aV\u0012\u0004\u0012\u00020\u0005\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u0004j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0001`\n0\u0004j*\u0012\u0004\u0012\u00020\u0005\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u0004j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0001`\n`\n¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\fR-\u0010\u001f\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`\n¢\u0006\b\n\u0000\u001a\u0004\b \u0010\fRe\u0010!\u001aV\u0012\u0004\u0012\u00020\u0005\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b`\t0\u0004j*\u0012\u0004\u0012\u00020\u0005\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b`\t`\n¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\fR-\u0010#\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0006j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b`\t¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u000f¨\u0006%"}, d2 = {"Lcom/faceunity/core/entity/FUModelCompareData;", "", "()V", "bindChildBundleMap", "Ljava/util/LinkedHashMap;", "", "Ljava/util/HashMap;", "", "Lcom/faceunity/core/entity/FUBundleData;", "Lkotlin/collections/HashMap;", "Lkotlin/collections/LinkedHashMap;", "getBindChildBundleMap", "()Ljava/util/LinkedHashMap;", "bindControllerBundleMap", "getBindControllerBundleMap", "()Ljava/util/HashMap;", "bindTexMap", "getBindTexMap", "childBundleCreateList", "Ljava/util/LinkedList;", "getChildBundleCreateList", "()Ljava/util/LinkedList;", "childBundleDestroyList", "getChildBundleDestroyList", "childTexAddList", "getChildTexAddList", "enableControllerBundleMap", "", "getEnableControllerBundleMap", "paramsMap", "getParamsMap", "replaceControllerBundleMap", "getReplaceControllerBundleMap", "unbindChildBundleMap", "getUnbindChildBundleMap", "unbindControllerBundleMap", "getUnbindControllerBundleMap", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final class FUModelCompareData {
    private final LinkedList<String> childBundleCreateList = new LinkedList<>();
    private final LinkedList<String> childBundleDestroyList = new LinkedList<>();
    private final LinkedList<String> childTexAddList = new LinkedList<>();
    private final HashMap<Long, FUBundleData> bindControllerBundleMap = new HashMap<>();
    private final HashMap<Long, Boolean> enableControllerBundleMap = new HashMap<>();
    private final HashMap<Long, FUBundleData> unbindControllerBundleMap = new HashMap<>();
    private final LinkedHashMap<Long, Long> replaceControllerBundleMap = new LinkedHashMap<>();
    private final LinkedHashMap<Long, LinkedHashMap<String, Object>> paramsMap = new LinkedHashMap<>();
    private final LinkedHashMap<Long, HashMap<String, FUBundleData>> bindChildBundleMap = new LinkedHashMap<>();
    private final LinkedHashMap<Long, HashMap<String, FUBundleData>> unbindChildBundleMap = new LinkedHashMap<>();
    private final LinkedHashMap<Long, HashMap<String, String>> bindTexMap = new LinkedHashMap<>();

    public final LinkedHashMap<Long, HashMap<String, FUBundleData>> getBindChildBundleMap() {
        return this.bindChildBundleMap;
    }

    public final HashMap<Long, FUBundleData> getBindControllerBundleMap() {
        return this.bindControllerBundleMap;
    }

    public final LinkedHashMap<Long, HashMap<String, String>> getBindTexMap() {
        return this.bindTexMap;
    }

    public final LinkedList<String> getChildBundleCreateList() {
        return this.childBundleCreateList;
    }

    public final LinkedList<String> getChildBundleDestroyList() {
        return this.childBundleDestroyList;
    }

    public final LinkedList<String> getChildTexAddList() {
        return this.childTexAddList;
    }

    public final HashMap<Long, Boolean> getEnableControllerBundleMap() {
        return this.enableControllerBundleMap;
    }

    public final LinkedHashMap<Long, LinkedHashMap<String, Object>> getParamsMap() {
        return this.paramsMap;
    }

    public final LinkedHashMap<Long, Long> getReplaceControllerBundleMap() {
        return this.replaceControllerBundleMap;
    }

    public final LinkedHashMap<Long, HashMap<String, FUBundleData>> getUnbindChildBundleMap() {
        return this.unbindChildBundleMap;
    }

    public final HashMap<Long, FUBundleData> getUnbindControllerBundleMap() {
        return this.unbindControllerBundleMap;
    }
}
