package Eb;

import A.N2;
import A.O;
import Wb.f;
import android.content.Intent;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.xiaomi.asr.engine.MultiWakeupEngine;
import com.xiaomi.asr.engine.PhraseWakeupResult;
import com.xiaomi.asr.engine.WVPListener;
import com.xiaomi.camera.basic.Global;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f2220a = f.c("camera.feature.speechshutter", false);

    /* JADX INFO: renamed from: Eb.a$a, reason: collision with other inner class name */
    public static class C0030a implements WVPListener {
        @Override // com.xiaomi.asr.engine.WVPListener
        @JacocoForceIgnore
        public final void onAbortEnrollmentComplete() {
            Log.d("SpeechShutterWrap", "onAbortEnrollmentComplete", new Object[0]);
        }

        @Override // com.xiaomi.asr.engine.WVPListener
        public final void onAudioData(byte[] bArr) {
            Log.d("SpeechShutterWrap", "onAudioData:" + bArr.length, new Object[0]);
        }

        @Override // com.xiaomi.asr.engine.WVPListener
        @JacocoForceIgnore
        public final void onCommitEnrollmentComplete() {
            Log.d("SpeechShutterWrap", "onCommitEnrollmentComplete", new Object[0]);
        }

        @Override // com.xiaomi.asr.engine.WVPListener
        @JacocoForceIgnore
        public final void onConflictAudio() {
            Log.d("SpeechShutterWrap", "onConflictAudio", new Object[0]);
        }

        @Override // com.xiaomi.asr.engine.WVPListener
        @JacocoForceIgnore
        public final void onDebug(String str) {
            Log.d("SpeechShutterWrap", N2.g("onDebug:", str), new Object[0]);
        }

        @Override // com.xiaomi.asr.engine.WVPListener
        @JacocoForceIgnore
        public final void onEndOfSpeech() {
            Log.d("SpeechShutterWrap", "onEndOfSpeech", new Object[0]);
        }

        @Override // com.xiaomi.asr.engine.WVPListener
        @JacocoForceIgnore
        public final void onEnergyLevelAvailable(float f10, boolean z4) {
            Log.d("SpeechShutterWrap", "onEnergyLevelAvailable volume:" + f10 + ", hasSpeech:" + z4, new Object[0]);
        }

        @Override // com.xiaomi.asr.engine.WVPListener
        @JacocoForceIgnore
        public final void onEnrollAudioBufferAvailable(byte[] bArr, boolean z4) {
            Log.d("SpeechShutterWrap", "onEnrollAudioBufferAvailable:" + bArr.length + ", hasSpeech:" + z4, new Object[0]);
        }

        @Override // com.xiaomi.asr.engine.WVPListener
        @JacocoForceIgnore
        public final void onEnrollmentComplete(boolean z4, boolean z7, float f10, int i10) {
            Log.d("SpeechShutterWrap", "onEnrollmentComplete wakeup:" + z4 + ", voicePrint:" + z7 + ", type:" + i10, new Object[0]);
        }

        @Override // com.xiaomi.asr.engine.WVPListener
        @JacocoForceIgnore
        public final void onGenerateModel(boolean z4, String str) {
            Log.d("SpeechShutterWrap", "onGenerateModel success:" + z4 + ", modelFilePath:" + str, new Object[0]);
        }

        @Override // com.xiaomi.asr.engine.WVPListener
        @JacocoForceIgnore
        public final void onGrammarUpdated(boolean z4) {
            Log.d("SpeechShutterWrap", O.b("onGrammarUpdated update:", z4), new Object[0]);
        }

        @Override // com.xiaomi.asr.engine.WVPListener
        public final void onInit(boolean z4) {
            if (z4) {
                Log.d("SpeechShutterWrap", N2.g("version: ", MultiWakeupEngine.wakeupVersion()), new Object[0]);
            }
        }

        @Override // com.xiaomi.asr.engine.WVPListener
        public final void onPhraseSpotted(PhraseWakeupResult phraseWakeupResult) {
            Log.d("SpeechShutterWrap", "onPhraseSpotted " + phraseWakeupResult.toString(), new Object[0]);
            Log.d("SpeechShutterImpl", "onSpeechShutter ", new Object[0]);
            Global.getApplication().sendBroadcast(new Intent("com.android.camera.action.SPEECH_SHUTTER"));
        }

        @Override // com.xiaomi.asr.engine.WVPListener
        public final void onRelease() {
            Log.d("SpeechShutterWrap", "onRelease", new Object[0]);
        }

        @Override // com.xiaomi.asr.engine.WVPListener
        public final void onStartAudio() {
            Log.d("SpeechShutterWrap", "onStartAudio", new Object[0]);
        }

        @Override // com.xiaomi.asr.engine.WVPListener
        @JacocoForceIgnore
        public final void onStartOfSpeech() {
            Log.d("SpeechShutterWrap", "onStartOfSpeech", new Object[0]);
        }

        @Override // com.xiaomi.asr.engine.WVPListener
        public final void onStopAudio() {
            Log.d("SpeechShutterWrap", "onStopAudio", new Object[0]);
        }
    }
}
