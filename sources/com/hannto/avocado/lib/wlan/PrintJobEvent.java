package com.hannto.avocado.lib.wlan;

import com.google.gson.annotations.Expose;

/* JADX INFO: loaded from: classes3.dex */
public class PrintJobEvent<T> {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @Expose
    private int f18054id;

    @Expose
    private String method;

    @Expose
    private T params;

    public int getId() {
        return this.f18054id;
    }

    public String getMethod() {
        return this.method;
    }

    public T getParams() {
        return this.params;
    }

    public void setId(int i10) {
        this.f18054id = i10;
    }

    public void setMethod(String str) {
        this.method = str;
    }

    public void setParams(T t10) {
        this.params = t10;
    }
}
