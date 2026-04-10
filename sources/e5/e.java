package e5;

import android.speech.tts.TextToSpeech;
import android.util.Pair;
import e5.d;
import java.util.function.BiConsumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e implements BiConsumer {
    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        TextToSpeech textToSpeech;
        d.c cVar = (d.c) obj;
        Pair<String, Integer> pair = (Pair) obj2;
        cVar.getClass();
        String str = (String) pair.first;
        d dVar = d.this;
        if (str.equals(dVar.f21591j) && (textToSpeech = dVar.f21587f.f21583a) != null) {
            textToSpeech.stop();
        }
        cVar.a(pair, true);
    }
}
