package com.example.movieexplorer.presentation.details

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.interop.UIKitView
import kotlinx.cinterop.ExperimentalForeignApi
import platform.CoreGraphics.CGRectMake
import platform.Foundation.NSURL
import platform.WebKit.WKWebView
import platform.WebKit.WKWebViewConfiguration

@OptIn(ExperimentalForeignApi::class)
@Composable
actual fun YouTubePlayer(
    videoId: String,
    modifier: Modifier
) {
    UIKitView(
        modifier = modifier,
        factory = {
            val configuration = WKWebViewConfiguration().apply {
                allowsInlineMediaPlayback = true
            }

            WKWebView(
                frame = CGRectMake(0.0, 0.0, 0.0, 0.0),
                configuration = configuration
            ).apply {
                val html = $$"""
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
                            src="src="https://www.youtube.com/embed/$videoId?autoplay=1&playsinline=1&rel=0""
                            allow="accelerometer; autoplay; clipboard-write;
                                   allow="autoplay; encrypted-media; gyroscope; picture-in-picture;
                                   web-share"
                            allowfullscreen>
                        </iframe>
                    </body>
                    </html>
                """.trimIndent()

                loadHTMLString(
                    html,
                    baseURL = NSURL(string = "https://www.youtube.com")
                )
            }
        },
        update = {}
    )
}
