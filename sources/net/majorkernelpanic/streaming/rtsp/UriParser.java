package net.majorkernelpanic.streaming.rtsp;

import android.content.ContentValues;
import java.io.IOException;
import java.net.InetAddress;
import java.net.URI;
import java.net.URLEncoder;
import java.net.UnknownHostException;
import net.majorkernelpanic.streaming.Session;
import net.majorkernelpanic.streaming.SessionBuilder;
import net.majorkernelpanic.streaming.audio.AudioQuality;
import net.majorkernelpanic.streaming.video.VideoQuality;
import tv.danmaku.ijk.media.player.misc.IjkMediaFormat;

/* JADX INFO: loaded from: classes7.dex */
public class UriParser {
    public static final String TAG = "UriParser";

    public static Session parse(String str) throws IllegalStateException, IOException {
        String str2;
        SessionBuilder sessionBuilderCopyOf = SessionBuilder.copyOf(SessionBuilder.getInstance());
        String query = URI.create(str).getQuery();
        String[] strArrSplit = query == null ? new String[0] : query.split("&");
        ContentValues contentValues = new ContentValues();
        for (String str3 : strArrSplit) {
            String[] strArrSplit2 = str3.split("=");
            try {
                str2 = strArrSplit2[1];
            } catch (ArrayIndexOutOfBoundsException unused) {
                str2 = "";
            }
            contentValues.put(URLEncoder.encode(strArrSplit2[0], "UTF-8"), URLEncoder.encode(str2, "UTF-8"));
        }
        if (contentValues.size() > 0) {
            sessionBuilderCopyOf.setAudioEncoder(0).setVideoEncoder(0);
            for (String str4 : contentValues.keySet()) {
                String asString = contentValues.getAsString(str4);
                if (str4.equalsIgnoreCase("multicast")) {
                    if (asString == null || asString.isEmpty()) {
                        sessionBuilderCopyOf.setDestination("228.5.6.7");
                    } else {
                        try {
                            if (!InetAddress.getByName(asString).isMulticastAddress()) {
                                throw new IllegalStateException("Invalid multicast address !");
                            }
                            sessionBuilderCopyOf.setDestination(asString);
                        } catch (UnknownHostException unused2) {
                            throw new IllegalStateException("Invalid multicast address !");
                        }
                    }
                } else if (str4.equalsIgnoreCase("unicast")) {
                    if (asString != null && !asString.isEmpty()) {
                        sessionBuilderCopyOf.setDestination(asString);
                    }
                } else if (str4.equalsIgnoreCase("ttl")) {
                    if (asString != null && !asString.isEmpty()) {
                        try {
                            int i10 = Integer.parseInt(asString);
                            if (i10 < 0 || i10 > 255) {
                                throw new IllegalStateException("ttl < 0 || ttl > 255");
                            }
                            sessionBuilderCopyOf.setTimeToLive(i10);
                        } catch (Exception unused3) {
                            throw new IllegalStateException("The TTL must be a positive integer !");
                        }
                    }
                } else if (str4.equalsIgnoreCase(IjkMediaFormat.CODEC_NAME_H264)) {
                    sessionBuilderCopyOf.setVideoQuality(VideoQuality.parseQuality(str4, asString)).setVideoEncoder(1);
                } else if (str4.equalsIgnoreCase("h265")) {
                    sessionBuilderCopyOf.setVideoQuality(VideoQuality.parseQuality(str4, asString)).setVideoEncoder(2);
                } else if (str4.equalsIgnoreCase("aac")) {
                    sessionBuilderCopyOf.setAudioQuality(AudioQuality.parseQuality(str4, asString)).setAudioEncoder(1);
                } else if (str4.equalsIgnoreCase("heartbeat") && asString != null && !asString.isEmpty()) {
                    try {
                        int i11 = Integer.parseInt(asString);
                        if (i11 < 0) {
                            throw new IllegalStateException("interval < 0");
                        }
                        sessionBuilderCopyOf.setSoTimeout(i11);
                    } catch (Exception unused4) {
                        throw new IllegalStateException("The heartbeat interval must be a positive integer !");
                    }
                }
            }
        }
        if (sessionBuilderCopyOf.getVideoEncoder() == 0 && sessionBuilderCopyOf.getAudioEncoder() == 0) {
            SessionBuilder sessionBuilder = SessionBuilder.getInstance();
            sessionBuilderCopyOf.setVideoEncoder(sessionBuilder.getVideoEncoder());
            sessionBuilderCopyOf.setAudioEncoder(sessionBuilder.getAudioEncoder());
        }
        return sessionBuilderCopyOf.build();
    }
}
