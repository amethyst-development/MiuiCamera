package com.faceunity.pta_helper;

import com.faceunity.pta_helper.encode.EncoderGIF;
import com.faceunity.pta_helper.texture.TextureReader;
import com.xiaomi.onetrack.api.al;

/* JADX INFO: loaded from: classes2.dex */
public class Test {
    public static void main() {
        EncoderGIF encoderGIF = new EncoderGIF();
        encoderGIF.init(al.f19770I, 300, 300);
        TextureReader textureReader = new TextureReader();
        textureReader.useFBO();
        textureReader.unUseFBO();
        textureReader.readBuffer(new byte[0], true);
        encoderGIF.setThreadCount(5);
        encoderGIF.encodeFrame(100L, 100);
        encoderGIF.release();
    }
}
