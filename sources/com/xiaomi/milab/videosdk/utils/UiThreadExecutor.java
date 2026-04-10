package com.xiaomi.milab.videosdk.utils;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class UiThreadExecutor {
    private static final Handler HANDLER = new Handler(Looper.getMainLooper()) { // from class: com.xiaomi.milab.videosdk.utils.UiThreadExecutor.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Runnable callback = message.getCallback();
            if (callback == null) {
                super.handleMessage(message);
            } else {
                callback.run();
                UiThreadExecutor.decrementToken((Token) message.obj);
            }
        }
    };
    private static final Map<String, Token> TOKENS = new HashMap();

    public static final class Token {

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        final String f19187id;
        int runnablesCount;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        private Token(String str) {
            this.runnablesCount = 0;
            this.f19187id = str;
        }
    }

    private UiThreadExecutor() {
    }

    public static void cancelAll(String str) {
        Token tokenRemove;
        Map<String, Token> map = TOKENS;
        synchronized (map) {
            tokenRemove = map.remove(str);
        }
        if (tokenRemove == null) {
            return;
        }
        HANDLER.removeCallbacksAndMessages(tokenRemove);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void decrementToken(Token token) {
        String str;
        Token tokenRemove;
        Map<String, Token> map = TOKENS;
        synchronized (map) {
            try {
                int i10 = token.runnablesCount - 1;
                token.runnablesCount = i10;
                if (i10 == 0 && (tokenRemove = map.remove((str = token.f19187id))) != token) {
                    map.put(str, tokenRemove);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private static Token nextToken(String str) {
        Token token;
        Map<String, Token> map = TOKENS;
        synchronized (map) {
            try {
                token = map.get(str);
                if (token == null) {
                    token = new Token(str);
                    map.put(str, token);
                }
                token.runnablesCount++;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return token;
    }

    public static void runTask(String str, Runnable runnable, long j10) {
        if ("".equals(str)) {
            HANDLER.postDelayed(runnable, j10);
        } else {
            HANDLER.postAtTime(runnable, nextToken(str), SystemClock.uptimeMillis() + j10);
        }
    }
}
