package io.github.yasarmahomedabbas.immichtv

import org.robolectric.RuntimeEnvironment
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

/**
 * The TV runs the release build, signed with the release key. A debug build under the same
 * package can't be installed over it, so self-verification couldn't put a branch on the TV.
 * The debug build has its own package and installs next to the release.
 */
@RunWith(RobolectricTestRunner::class)
class DebugPackageTest {
    @Test
    fun debugBuildHasItsOwnPackage() {
        val app = RuntimeEnvironment.getApplication()
        assertEquals("io.github.yasarmahomedabbas.immichtv.debug", app.packageName)
    }
}
