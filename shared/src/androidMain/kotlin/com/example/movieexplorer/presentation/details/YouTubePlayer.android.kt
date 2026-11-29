
package com.example.movieexplorer.presentation.details

import android.annotation.SuppressLint
import android.util.Log
import android.webkit.ConsoleMessage
import android.webkit.WebChromeClient
import android.webkit.WebResourceError
import android.webkit.WebResourceRequest
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.AndroidView

@SuppressLint("SetJavaScriptEnabled")
@Composable
actual fun YouTubePlayer(
    videoId: String,
    modifier: Modifier
) {
    AndroidView(
        modifier = modifier,
        factory = { context ->

            WebView.setWebContentsDebuggingEnabled(true)

            val appOrigin = "https://${context.packageName}"

            WebView(context).apply {

                settings.javaScriptEnabled = true
                settings.domStorageEnabled = true
                settings.mediaPlaybackRequiresUserGesture = true
                settings.loadWithOverviewMode = true
                settings.useWideViewPort = true

                webViewClient = object : WebViewClient() {

                    override fun onReceivedError(
                        view: WebView,
                        request: WebResourceRequest,
                        error: WebResourceError
                    ) {
                        super.onReceivedError(view, request, error)

                        Log.e(
                            "YouTubePlayer",
                            "WebView error: ${error.description}, URL: ${request.url}"
                        )
                    }

                    override fun onReceivedHttpError(
                        view: WebView,
                        request: WebResourceRequest,
                        errorResponse: android.webkit.WebResourceResponse
                    ) {
                        super.onReceivedHttpError(
                            view,
                            request,
                            errorResponse
                        )

                        Log.e(
                            "YouTubePlayer",
                            "HTTP error: ${errorResponse.statusCode}, URL: ${request.url}"
                        )
                    }
                }

                webChromeClient = object : WebChromeClient() {

                    override fun onConsoleMessage(
                        consoleMessage: ConsoleMessage
                    ): Boolean {
                        Log.d(
                            "YouTubePlayer",
                            "${consoleMessage.message()} " +
                                    "at ${consoleMessage.sourceId()}:${consoleMessage.lineNumber()}"
                        )

                        return true
                    }
                }

                val html = """
                    <!DOCTYPE html>
                    <html>
                    <head>
                        <meta name="viewport"
                              content="width=device-width, initial-scale=1.0">

                        <style>
                            html, body {
                                margin: 0;
                                padding: 0;
                                width: 100%;
                                height: 100%;
                                overflow: hidden;
                                background: #000;
                            }

                            iframe {
                                width: 100%;
                                height: 100%;
                                border: 0;
                            }
                        </style>
                    </head>

                    <body>
                        <iframe
                            src="https://www.youtube.com/embed/$videoId?enablejsapi=1&playsinline=1&controls=1&rel=0&origin=$appOrigin"
                            referrerpolicy="strict-origin"
                            allow="autoplay; encrypted-media; picture-in-picture; fullscreen"
                            allowfullscreen>
                        </iframe>
                    </body>
                    </html>
                """.trimIndent()

                loadDataWithBaseURL(
                    appOrigin,
                    html,
                    "text/html",
                    "UTF-8",
                    null
                )
            }
        },

        update = { webView ->
            // Recreate the player only when the video ID changes.
            val currentVideoId = webView.tag as? String

            if (currentVideoId != videoId) {
                webView.tag = videoId

                val appOrigin = "https://${webView.context.packageName}"

                val html = """
                    <!DOCTYPE html>
                    <html>
                    <head>
                        <meta name="viewport"
                              content="width=device-width, initial-scale=1.0">

                        <style>
                            html, body {
                                margin: 0;
                                padding: 0;
                                width: 100%;
                                height: 100%;
                                overflow: hidden;
                                background: #000;
                            }

                            iframe {
                                width: 100%;
                                height: 100%;
                                border: 0;
                            }
                        </style>
                    </head>

                    <body>
                        <iframe
                            src="https://www.youtube.com/embed/$videoId?enablejsapi=1&playsinline=1&controls=1&rel=0&origin=$appOrigin"
                            referrerpolicy="strict-origin"
                            allow="autoplay; encrypted-media; picture-in-picture; fullscreen"
                            allowfullscreen>
                        </iframe>
                    </body>
                    </html>
                """.trimIndent()

                webView.loadDataWithBaseURL(
                    appOrigin,
                    html,
                    "text/html",
                    "UTF-8",
                    null
                )
            }
        }
    )
}
