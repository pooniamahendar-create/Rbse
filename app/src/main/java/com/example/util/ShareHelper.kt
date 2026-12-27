package com.example.util

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import com.example.data.content.StudyNotesCatalog
import com.example.data.local.ExamAlertEntity
import com.example.data.local.PaperDetailContent
import com.example.data.local.PaperEntity
import com.example.data.local.StudyNoteEntity
import com.example.data.local.SubjectEntity

enum class ShareOutcome {
    LAUNCHED_DIRECT,
    FALLBACK_CHOOSER,
    COPIED
}

object ShareHelper {

    private const val WHATSAPP_PACKAGE = "com.whatsapp"
    private const val WHATSAPP_BUSINESS_PACKAGE = "com.whatsapp.w4b"

    fun shareToWhatsApp(context: Context, title: String, body: String): ShareOutcome {
        val targetPkg = findInstalledWhatsAppPackage(context)
        if (targetPkg != null) {
            val intent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                setPackage(targetPkg)
                putExtra(Intent.EXTRA_SUBJECT, title)
                putExtra(Intent.EXTRA_TEXT, body)
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            return try {
                context.startActivity(intent)
                ShareOutcome.LAUNCHED_DIRECT
            } catch (_: Exception) {
                launchChooser(context, title, body)
                ShareOutcome.FALLBACK_CHOOSER
            }
        }
        launchChooser(context, title, body)
        return ShareOutcome.FALLBACK_CHOOSER
    }

    fun shareViaEmail(context: Context, emailSubject: String, body: String): ShareOutcome {
        val mailIntent = Intent(Intent.ACTION_SENDTO).apply {
            data = Uri.parse("mailto:")
            putExtra(Intent.EXTRA_SUBJECT, emailSubject)
            putExtra(Intent.EXTRA_TEXT, body)
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        return try {
            if (mailIntent.resolveActivity(context.packageManager) != null) {
                context.startActivity(mailIntent)
                ShareOutcome.LAUNCHED_DIRECT
            } else {
                launchChooser(context, emailSubject, body)
                ShareOutcome.FALLBACK_CHOOSER
            }
        } catch (_: Exception) {
            launchChooser(context, emailSubject, body)
            ShareOutcome.FALLBACK_CHOOSER
        }
    }

    fun shareGeneric(context: Context, title: String, body: String) {
        launchChooser(context, title, body)
    }

    fun copyToClipboard(context: Context, label: String, text: String): ShareOutcome {
        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as? ClipboardManager
        clipboard?.setPrimaryClip(ClipData.newPlainText(label, text))
        return ShareOutcome.COPIED
    }

    private fun launchChooser(context: Context, title: String, body: String) {
        val sendIntent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_SUBJECT, title)
            putExtra(Intent.EXTRA_TEXT, body)
        }
        val chooser = Intent.createChooser(sendIntent, "Share via").apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        try {
            context.startActivity(chooser)
        } catch (_: Exception) {
            // No activity available on device
        }
    }

    private fun findInstalledWhatsAppPackage(context: Context): String? {
        val pm = context.packageManager
        for (pkg in listOf(WHATSAPP_PACKAGE, WHATSAPP_BUSINESS_PACKAGE)) {
            val installed = try {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                    pm.getPackageInfo(pkg, PackageManager.PackageInfoFlags.of(0))
                } else {
                    @Suppress("DEPRECATION")
                    pm.getPackageInfo(pkg, 0)
                }
                true
            } catch (_: PackageManager.NameNotFoundException) {
                false
            }
            if (installed) return pkg
        }
        return null
    }

    fun formatPaperText(
        subject: SubjectEntity?,
        paper: PaperEntity,
        detail: PaperDetailContent,
        includeAnswerKey: Boolean
    ): String = buildString {
        val subjName = subject?.name ?: "RBSE Subject"
        appendLine("*RBSE Scholar • Syllabus 2027*")
        appendLine("*Class ${paper.boardClass} — $subjName*")
        appendLine("${paper.title} (${paper.syllabusTag})")
        appendLine("Max Theory Marks: ${paper.totalMarks} | Time: 3h 15m")
        appendLine("────────────────────")
        detail.sections.forEach { section ->
            appendLine()
            appendLine("*${section.title}*")
            section.questions.forEach { q ->
                appendLine()
                appendLine("*Q${q.number}.* (${q.marks}M) ${q.prompt}")
                if (q.options.isNotEmpty()) {
                    q.options.forEach { opt -> appendLine("   $opt") }
                }
                if (includeAnswerKey) {
                    appendLine("   *Ans Key:* ${q.answerKey}")
                    if (q.markingHint.isNotBlank()) {
                        appendLine("   _Hint: ${q.markingHint}_")
                    }
                }
            }
        }
        appendLine()
        appendLine("────────────────────")
        appendLine("Shared via RBSE Scholar (2027 Offline Study App)")
    }

    fun formatNoteText(subject: SubjectEntity?, note: StudyNoteEntity): String = buildString {
        val subjName = subject?.name ?: "RBSE"
        appendLine("*RBSE Scholar • Study Note (2027)*")
        appendLine("*Class ${note.boardClass} — $subjName*")
        appendLine("*${note.title}*")
        appendLine("${note.unitLabel} • Weightage: ${note.weightageMarks} Marks")
        appendLine("────────────────────")
        StudyNotesCatalog.decodePoints(note.keyPointsEncoded).forEachIndexed { idx, pt ->
            appendLine("${idx + 1}. $pt")
        }
        if (note.highlightBoxBody.isNotBlank()) {
            appendLine()
            appendLine("*${note.highlightBoxTitle}*")
            appendLine(note.highlightBoxBody)
        }
        appendLine()
        appendLine("────────────────────")
        appendLine("Shared via RBSE Scholar")
    }

    fun formatAlertText(alert: ExamAlertEntity): String = buildString {
        val label = when (alert.category) {
            "NOTIFICATION" -> "RBSE 2027 Notification"
            "EXAM_TIP" -> "RBSE Exam Tip"
            else -> "Study Strategy"
        }
        appendLine("*$label*")
        appendLine("*${alert.title}*")
        appendLine(alert.dateLabel)
        appendLine("────────────────────")
        appendLine(alert.fullContent)
        appendLine()
        appendLine("Shared via RBSE Scholar")
    }
}
