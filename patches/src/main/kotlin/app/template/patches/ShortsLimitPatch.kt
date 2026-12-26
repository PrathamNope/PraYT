package app.template.patches

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility
import app.morphe.patcher.patch.patch

object MainOnCreateFingerprint : Fingerprint(
    definingClass = "Lcom/google/android/apps/youtube/app/watchwhile/MainActivity;",
    name = "onCreate",
    returnType = "V",
    parameters = listOf("Landroid/os/Bundle;")
)

@Suppress("unused")
val shortsLimitPatch = patch(
    name = "Shorts daily limit",
    description = "Shorts ko din mein 10 minute tak limit karta hai.",
    default = true
) {
    compatibleWith(
        Compatibility(
            name = "YouTube",
            packageName = "com.google.android.youtube",
            apkFileType = ApkFileType.APK,
            appIconColor = 0xFF0033,
            targets = listOf(AppTarget(version = null))
        )
    )

    extendWith("extensions/extension.mpe")

    execute {
        MainOnCreateFingerprint.method.addInstructions(
            0,
            "invoke-static/range { p0 .. p0 }, Lapp/template/extension/ShortsLimit;->start(Landroid/app/Activity;)V"
        )
    }
}
