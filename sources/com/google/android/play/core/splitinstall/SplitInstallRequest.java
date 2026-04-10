package com.google.android.play.core.splitinstall;

import A.P;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class SplitInstallRequest {
    private final List<String> moduleNames;

    public static class Builder {
        private final List<String> moduleNames;

        public Builder addModule(String str) {
            this.moduleNames.add(str);
            return this;
        }

        public SplitInstallRequest build() {
            return new SplitInstallRequest(this);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        private Builder() {
            this.moduleNames = new ArrayList();
        }
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public List<String> getModuleNames() {
        return this.moduleNames;
    }

    public String toString() {
        String strValueOf = String.valueOf(this.moduleNames);
        return P.f(new StringBuilder(strValueOf.length() + 34), "SplitInstallRequest{modulesNames=", strValueOf, "}");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    private SplitInstallRequest(Builder builder) {
        this.moduleNames = new ArrayList(builder.moduleNames);
    }
}
