package com.applemusicktv.ui.screens

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast

internal const val OFFICIAL_WEBSITE_URL = "https://amtv.oubaga.workers.dev"
internal const val OFFICIAL_WEBSITE_LABEL = "amtv.oubaga.workers.dev"
internal const val GITHUB_ISSUES_URL = "https://github.com/Oubaga/Apple-Music-TV-Night/issues"
internal const val GITHUB_ISSUES_LABEL = "github.com/Oubaga/Apple-Music-TV-Night"

internal fun updateFailureMessage(english: Boolean): String = if (english)
    "Check your connection and try again. Some TV brands restrict app self-updates. Please visit the official website to manually download and install the update."
else
    "请检查网络或稍后重试。部分电视品牌限制应用自升级，请前往官网手动下载安装包以更新。"

internal fun officialWebsiteIntent(): Intent = Intent(Intent.ACTION_VIEW, Uri.parse(OFFICIAL_WEBSITE_URL))
    .addCategory(Intent.CATEGORY_BROWSABLE)
    .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)

internal fun openOfficialWebsite(context: Context, english: Boolean) = openUrl(context, OFFICIAL_WEBSITE_URL, OFFICIAL_WEBSITE_LABEL, english)

internal fun openFeedback(context: Context, english: Boolean) = openUrl(context, GITHUB_ISSUES_URL, GITHUB_ISSUES_LABEL, english)

private fun openUrl(context: Context, url: String, label: String, english: Boolean) {
    try {
        context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url))
            .addCategory(Intent.CATEGORY_BROWSABLE)
            .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
    } catch (_: ActivityNotFoundException) {
        Toast.makeText(context, if (english) "No browser available. Visit $label on another device." else "未找到浏览器，请在其他设备访问 $label。", Toast.LENGTH_LONG).show()
    } catch (_: SecurityException) {
        Toast.makeText(context, if (english) "Unable to open the browser. Visit $label on another device." else "无法打开浏览器，请在其他设备访问 $label。", Toast.LENGTH_LONG).show()
    }
}
