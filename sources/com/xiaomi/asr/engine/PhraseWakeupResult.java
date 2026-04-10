package com.xiaomi.asr.engine;

import A.Q;

/* JADX INFO: loaded from: classes4.dex */
public class PhraseWakeupResult {
    private boolean isAec;
    private boolean isVBPassed;
    private boolean isVoconWakeupPassed;
    private PhraseWakeupResultDebugInfo mDebugInfo = new PhraseWakeupResultDebugInfo();
    private float mScore;
    private String mVoconPhrase;
    private long mWakeupEndTime;
    private long mWakeupStartTime;

    public static final class PhraseWakeupResultDebugInfo {
        private byte[] mCacheCMVNData;
        private byte[] mCacheSVData;

        public byte[] getCacheCMVNData() {
            return this.mCacheCMVNData;
        }

        public byte[] getCacheSVData() {
            return this.mCacheSVData;
        }

        public void setCacheCMVNData(byte[] bArr) {
            this.mCacheCMVNData = bArr;
        }

        public void setCacheSVData(byte[] bArr) {
            this.mCacheSVData = bArr;
        }
    }

    public PhraseWakeupResultDebugInfo getDebugInfo() {
        return this.mDebugInfo;
    }

    public float getScore() {
        return this.mScore;
    }

    public String getVoconPhrase() {
        return this.mVoconPhrase;
    }

    public long getWakeupEndTime() {
        return this.mWakeupEndTime;
    }

    public long getWakeupStartTime() {
        return this.mWakeupStartTime;
    }

    public boolean isAec() {
        return this.isAec;
    }

    public boolean isVBPassed() {
        return this.isVBPassed;
    }

    public boolean isVoconWakeupPassed() {
        return this.isVoconWakeupPassed;
    }

    public void setAec(boolean z4) {
        this.isAec = z4;
    }

    public void setDebugInfo(PhraseWakeupResultDebugInfo phraseWakeupResultDebugInfo) {
        this.mDebugInfo = phraseWakeupResultDebugInfo;
    }

    public void setScore(float f10) {
        this.mScore = f10;
    }

    public void setVBPassed(boolean z4) {
        this.isVBPassed = z4;
    }

    public void setVoconPhrase(String str) {
        this.mVoconPhrase = str;
    }

    public void setVoconWakeupPassed(boolean z4) {
        this.isVoconWakeupPassed = z4;
    }

    public void setWakeupEndTime(long j10) {
        this.mWakeupEndTime = j10;
    }

    public void setWakeupStartTime(long j10) {
        this.mWakeupStartTime = j10;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("PhraseWakeupResult{mVoconPhrase='");
        sb2.append(this.mVoconPhrase);
        sb2.append("', isVoconWakeupPassed=");
        sb2.append(this.isVoconWakeupPassed);
        sb2.append(", mWakeupStartTime=");
        sb2.append(this.mWakeupStartTime);
        sb2.append(", mWakeupEndTime=");
        sb2.append(this.mWakeupEndTime);
        sb2.append(", mScore=");
        sb2.append(this.mScore);
        sb2.append(", isAec=");
        sb2.append(this.isAec);
        sb2.append(", isVBPassed=");
        return Q.g(sb2, this.isVBPassed, '}');
    }
}
