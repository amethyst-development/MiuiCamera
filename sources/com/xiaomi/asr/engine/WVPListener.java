package com.xiaomi.asr.engine;

/* JADX INFO: loaded from: classes4.dex */
public interface WVPListener {
    void onAbortEnrollmentComplete();

    void onAudioData(byte[] bArr);

    void onCommitEnrollmentComplete();

    void onConflictAudio();

    void onDebug(String str);

    void onEndOfSpeech();

    void onEnergyLevelAvailable(float f10, boolean z4);

    void onEnrollAudioBufferAvailable(byte[] bArr, boolean z4);

    void onEnrollmentComplete(boolean z4, boolean z7, float f10, int i10);

    void onGenerateModel(boolean z4, String str);

    void onGrammarUpdated(boolean z4);

    void onInit(boolean z4);

    void onPhraseSpotted(PhraseWakeupResult phraseWakeupResult);

    void onRelease();

    void onStartAudio();

    void onStartOfSpeech();

    void onStopAudio();
}
