// SPDX-License-Identifier: GPL-3.0-only
package helium314.keyboard.translation.plugin

import java.io.File
import java.io.FileOutputStream
import java.io.IOException
import java.util.zip.ZipFile

/** Installs all files of [zip] or none. ZipFile refuses an incomplete file, which a stream can take for a whole one. */
internal fun installModel(zip: File, staging: File, targetDir: File) {
    try {
        staging.deleteRecursively()
        staging.mkdirs()
        ZipFile(zip).use { zipFile ->
            for (entry in zipFile.entries()) {
                val name = entry.name.substringAfterLast("/")
                if (entry.isDirectory || name.isEmpty() || name == "..") continue
                zipFile.getInputStream(entry).use { input -> FileOutputStream(File(staging, name)).use { input.copyTo(it) } }
            }
        }
        if (staging.listFiles().isNullOrEmpty()) throw IOException("no files in the model zip")
        targetDir.mkdirs()
        val versionDir = File(targetDir, "0") // where ML Kit looks for the files
        versionDir.deleteRecursively()
        if (!staging.renameTo(versionDir)) throw IOException("could not install the model")
    } finally {
        staging.deleteRecursively()
    }
}
