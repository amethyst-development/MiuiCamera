package com.xiaomi.onetrack.h.c;

import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    HashMap<String, HashMap<String, Integer>> f20291a;
    private String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f20292c;
    private HashMap<String, Integer> d;

    /* JADX INFO: renamed from: com.xiaomi.onetrack.h.c.a$a, reason: collision with other inner class name */
    public static class C0285a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f20293a;
        private int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private HashMap<String, HashMap<String, Integer>> f20294c;
        private HashMap<String, Integer> d;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public C0285a a(String str) {
            this.f20293a = str;
            return this;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public C0285a b(HashMap<String, Integer> map) {
            this.d = map;
            return this;
        }

        public C0285a a(int i10) {
            this.b = i10;
            return this;
        }

        public C0285a a(HashMap<String, HashMap<String, Integer>> map) {
            this.f20294c = map;
            return this;
        }

        public a a() {
            return new a(this);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public String a() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int b() {
        return this.f20292c;
    }

    public HashMap<String, HashMap<String, Integer>> c() {
        return this.f20291a;
    }

    public HashMap<String, Integer> d() {
        return this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    private a(C0285a c0285a) {
        this.b = c0285a.f20293a;
        this.f20292c = c0285a.b;
        this.f20291a = c0285a.f20294c;
        this.d = c0285a.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void a(String str) {
        this.b = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void b(HashMap<String, Integer> map) {
        this.d = map;
    }

    public void a(int i10) {
        this.f20292c = i10;
    }

    public void a(HashMap<String, HashMap<String, Integer>> map) {
        this.f20291a = map;
    }
}
