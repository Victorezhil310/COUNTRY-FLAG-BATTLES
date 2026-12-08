package com.victorflagsa.boostflagrush;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Insets;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.webkit.JavascriptInterface;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;

import com.google.android.gms.games.AchievementsClient;
import com.google.android.gms.games.GamesSignInClient;
import com.google.android.gms.games.LeaderboardsClient;
import com.google.android.gms.games.PlayGames;
import com.google.android.gms.games.PlayGamesSdk;
import com.google.android.play.core.integrity.IntegrityManager;
import com.google.android.play.core.integrity.IntegrityManagerFactory;
import com.google.android.play.core.integrity.IntegrityTokenRequest;
import com.unity3d.ads.IUnityAdsInitializationListener;
import com.unity3d.ads.UnityAds;

import java.util.Locale;

public class MainActivity extends Activity {

    private static final String ASSET_URL = "file:///android_asset/index.html";

    private WebView webView;
    private TextToSpeech tts;
    private volatile boolean ttsReady;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Initialize Google Play Games Services SDK v2
        PlayGamesSdk.initialize(this);

        // Initialize Unity Ads (Live Production Mode = false)
        UnityAds.initialize(
                getApplicationContext(),
                getString(R.string.unity_game_id),
                false,
                new IUnityAdsInitializationListener() {
                    @Override
                    public void onInitializationComplete() {}

                    @Override
                    public void onInitializationFailed(UnityAds.UnityAdsInitializationError error, String message) {}
                }
        );

        webView = new WebView(this);
        webView.setBackgroundColor(Color.BLACK);

        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setAllowFileAccess(true);
        settings.setDomStorageEnabled(true);
        settings.setMediaPlaybackRequiresUserGesture(false);
        settings.setTextZoom(100);

        webView.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                return !request.getUrl().toString().startsWith(ASSET_URL);
            }
        });
        webView.addJavascriptInterface(new TtsBridge(), "AndroidTts");
        webView.addJavascriptInterface(new PlayGamesBridge(), "PlayGamesBridge");
        webView.addJavascriptInterface(new IntegrityBridge(), "IntegrityBridge");
        webView.addJavascriptInterface(new FeedbackBridge(), "FeedbackBridge");
        webView.addJavascriptInterface(new UnityAdsBridge(), "UnityAdsBridge");

        FrameLayout root = new FrameLayout(this);
        root.setBackgroundColor(Color.BLACK);
        root.addView(webView, new FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT, FrameLayout.LayoutParams.MATCH_PARENT));

        setContentView(root);

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            root.setOnApplyWindowInsetsListener((v, insets) -> {
                Insets bars = insets.getInsets(WindowInsets.Type.systemBars() | WindowInsets.Type.displayCutout());
                FrameLayout.LayoutParams lp = (FrameLayout.LayoutParams) webView.getLayoutParams();
                lp.setMargins(bars.left, bars.top, bars.right, bars.bottom);
                webView.setLayoutParams(lp);
                return insets;
            });
            root.requestApplyInsets();

            WindowInsetsController controller = getWindow().getInsetsController();
            if (controller != null) {
                controller.setSystemBarsAppearance(0,
                        WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS
                                | WindowInsetsController.APPEARANCE_LIGHT_NAVIGATION_BARS);
                controller.setSystemBarsBehavior(WindowInsetsController.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE);
                controller.hide(WindowInsets.Type.systemBars());
            }
        } else {
            applyLegacyImmersive(root);
        }

        tts = new TextToSpeech(this, status -> {
            if (status != TextToSpeech.SUCCESS) return;
            int result = tts.setLanguage(Locale.US);
            ttsReady = result != TextToSpeech.LANG_MISSING_DATA && result != TextToSpeech.LANG_NOT_SUPPORTED;
            if (ttsReady) {
                tts.setPitch(0.85f);
                tts.setSpeechRate(1.0f);
            }
        });

        webView.requestFocus();
        webView.loadUrl(ASSET_URL);
    }

    @SuppressWarnings("deprecation")
    private void setLegacyImmersiveFlags(View root) {
        root.setSystemUiVisibility(View.SYSTEM_UI_FLAG_LAYOUT_STABLE
                | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
                | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
                | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                | View.SYSTEM_UI_FLAG_FULLSCREEN
                | View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY);
    }

    @SuppressWarnings("deprecation")
    private void applyLegacyImmersive(View root) {
        root.setOnSystemUiVisibilityChangeListener(flags -> {
            if ((flags & View.SYSTEM_UI_FLAG_FULLSCREEN) == 0) setLegacyImmersiveFlags(root);
        });
        setLegacyImmersiveFlags(root);
    }

    @Override
    protected void onPause() {
        webView.onPause();
        super.onPause();
    }

    @Override
    protected void onResume() {
        super.onResume();
        webView.onResume();
    }

    @Override
    protected void onDestroy() {
        if (tts != null) tts.shutdown();
        webView.destroy();
        super.onDestroy();
    }

    private class TtsBridge {

        @JavascriptInterface
        public boolean isReady() {
            return ttsReady;
        }

        @JavascriptInterface
        public boolean speak(String text) {
            if (!ttsReady || text == null || text.isEmpty()) return false;
            tts.speak(text, TextToSpeech.QUEUE_FLUSH, null, "boostflagrush");
            return true;
        }

        @JavascriptInterface
        public void stop() {
            if (ttsReady) tts.stop();
        }
    }

    private class PlayGamesBridge {

        @JavascriptInterface
        public void checkSignIn() {
            try {
                GamesSignInClient gamesSignInClient = PlayGames.getGamesSignInClient(MainActivity.this);
                gamesSignInClient.isAuthenticated().addOnCompleteListener(task -> {
                    boolean isAuthenticated = (task.isSuccessful() && task.getResult().isAuthenticated());
                    if (!isAuthenticated) {
                        gamesSignInClient.signIn();
                    }
                });
            } catch (Exception ignored) {}
        }

        @JavascriptInterface
        public void submitScore(long score) {
            try {
                LeaderboardsClient leaderboardsClient = PlayGames.getLeaderboardsClient(MainActivity.this);
                leaderboardsClient.submitScore("CgkI_v_V6_sCEAIQAQ", score);
            } catch (Exception ignored) {}
        }

        @JavascriptInterface
        public void unlockAchievement(String achievementId) {
            try {
                AchievementsClient achievementsClient = PlayGames.getAchievementsClient(MainActivity.this);
                achievementsClient.unlock(achievementId);
            } catch (Exception ignored) {}
        }
    }

    private class IntegrityBridge {

        @JavascriptInterface
        public void requestIntegrityToken(String nonce) {
            try {
                IntegrityManager integrityManager = IntegrityManagerFactory.create(MainActivity.this);
                integrityManager.requestIntegrityToken(
                        IntegrityTokenRequest.builder()
                                .setCloudProjectNumber(1030417220838L)
                                .setNonce(nonce != null && !nonce.isEmpty() ? nonce : "boostflagrush")
                                .build()
                );
            } catch (Exception ignored) {}
        }
    }

    private class FeedbackBridge {

        @JavascriptInterface
        public void openFeedbackUrl() {
            runOnUiThread(() -> {
                try {
                    Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(getString(R.string.feedback_url)));
                    startActivity(intent);
                } catch (Exception ignored) {}
            });
        }
    }

    private class UnityAdsBridge {

        @JavascriptInterface
        public void showInterstitial() {
            runOnUiThread(() -> {
                try {
                    UnityAds.show(MainActivity.this, getString(R.string.unity_interstitial_id));
                } catch (Exception ignored) {}
            });
        }

        @JavascriptInterface
        public void showRewarded() {
            runOnUiThread(() -> {
                try {
                    UnityAds.show(MainActivity.this, getString(R.string.unity_rewarded_id));
                } catch (Exception ignored) {}
            });
        }
    }
}
