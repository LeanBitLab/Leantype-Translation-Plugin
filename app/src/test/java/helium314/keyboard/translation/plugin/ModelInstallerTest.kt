// SPDX-License-Identifier: GPL-3.0-only
package helium314.keyboard.translation.plugin

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertThrows
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.File
import java.io.IOException
import java.util.zip.ZipEntry
import java.util.zip.ZipOutputStream

class ModelInstallerTest {
    @get:Rule
    val folder = TemporaryFolder()

    private lateinit var staging: File
    private lateinit var target: File
    private val installed get() = File(target, "0").listFiles().orEmpty().associate { it.name to it.readText() }

    @Before
    fun setUp() {
        staging = File(folder.root, "staging")
        target = File(folder.root, "models/en_de")
        File(target, "0").mkdirs()
        File(target, "0/old.bin").writeText("old")
    }

    private fun zip(vararg files: Pair<String, String>) = File(folder.root, "model.zip").apply {
        ZipOutputStream(outputStream()).use { out ->
            files.forEach { (name, content) ->
                out.putNextEntry(ZipEntry(name))
                out.write(content.toByteArray())
                out.closeEntry()
            }
        }
    }

    private fun assertRefused(zip: File) {
        assertThrows(IOException::class.java) { installModel(zip, staging, target) }
        assertEquals(mapOf("old.bin" to "old"), installed)
        assertFalse(staging.exists())
    }

    @Test
    fun replacesTheOldModel() {
        installModel(zip("en_de/" to "", "en_de/a.bin" to "A", "en_de/b.bin" to "B"), staging, target)
        assertEquals(mapOf("a.bin" to "A", "b.bin" to "B"), installed)
        assertFalse(staging.exists())
    }

    @Test
    fun incompleteDownloadKeepsTheOldModel() {
        val zip = zip("en_de/a.bin" to "A".repeat(500), "en_de/b.bin" to "B".repeat(500))
        zip.writeBytes(zip.readBytes().let { it.copyOf(it.size - 40) })
        assertRefused(zip)
    }

    @Test
    fun zipWithoutFilesKeepsTheOldModel() = assertRefused(zip("en_de/" to ""))

    @Test
    fun namesCannotLeaveTheFolder() {
        installModel(zip("../../evil.bin" to "x", "en_de/.." to "y", "en_de/a.bin" to "A"), staging, target)
        assertEquals(mapOf("evil.bin" to "x", "a.bin" to "A"), installed)
        assertFalse(File(folder.root, "evil.bin").exists())
    }
}
