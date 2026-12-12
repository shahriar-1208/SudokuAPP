package com.example.sudoku

import android.annotation.SuppressLint
import android.graphics.Color
import android.os.Bundle
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AppCompatActivity

/** Pauses the running game (same as tapping the Pause button). */
private const val JS_PAUSE =
    "(function(){var b=document.getElementById('pauseBtn');" +
    "if(b&&!b.disabled&&b.textContent==='Pause'){b.click();}})();"

/** Back button: close any open panel, then return to the menu, otherwise exit the app. */
private const val JS_BACK =
    "(function(){var s=document.getElementById('solver'),l=document.getElementById('lbModal')," +
    "t=document.getElementById('setModal'),g=document.getElementById('gameMain'),q=document.getElementById('quitModal');" +
    "if(s&&!s.hidden){document.getElementById('sClose').click();return 'closed';}" +
    "if(l&&!l.hidden){document.getElementById('lbClose').click();return 'closed';}" +
    "if(t&&!t.hidden){document.getElementById('setClose').click();return 'closed';}" +
    "if(q&&!q.hidden){document.getElementById('quitCancel').click();return 'closed';}" +
    "if(g&&!g.hidden){document.getElementById('menuBtn').click();return 'closed';}" +
    "return 'exit';})();"

class MainActivity : AppCompatActivity() {

    private lateinit var webView: WebView

    @SuppressLint("SetJavaScriptEnabled")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        webView = WebView(this).apply {
            setBackgroundColor(Color.WHITE)
            webViewClient = WebViewClient()
            settings.apply {
                javaScriptEnabled = true
                domStorageEnabled = true      // leaderboard records + chosen theme use localStorage
                allowFileAccess = false       // android_asset pages still load; blocks other files
                allowContentAccess = false
            }
        }
        setContentView(webView)

        if (savedInstanceState != null) {
            webView.restoreState(savedInstanceState)
        } else {
            webView.loadUrl("file:///android_asset/index.html")
        }

        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                webView.evaluateJavascript(JS_BACK) { result ->
                    if (result == null || result.contains("exit")) finish()
                }
            }
        })
    }

    override fun onPause() {
        webView.evaluateJavascript(JS_PAUSE, null)   // leaving the app pauses the timer
        super.onPause()
    }

    override fun onStart() {
        super.onStart()
        webView.onResume()
    }

    override fun onStop() {
        webView.onPause()
        super.onStop()
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        webView.saveState(outState)
    }

    override fun onDestroy() {
        webView.destroy()
        super.onDestroy()
    }
}
