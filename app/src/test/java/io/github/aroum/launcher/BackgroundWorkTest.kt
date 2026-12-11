package io.github.aroum.launcher

import java.util.concurrent.CountDownLatch
import java.util.concurrent.LinkedBlockingQueue
import java.util.concurrent.TimeUnit.SECONDS
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class BackgroundWorkTest {
    @Test fun acceptsCalendarAndOneIconRetryWhenOrdinaryWorkIsRejected() {
        val worker = BackgroundWork()
        val active = CountDownLatch(1)
        val release = CountDownLatch(1)
        val completed = LinkedBlockingQueue<String>()
        try {
            assertTrue(worker.submit(PRIORITY_HIGH) {
                active.countDown()
                release.await(10, SECONDS)
            })
            assertTrue(active.await(10, SECONDS))
            repeat(128) { assertTrue(worker.submit(PRIORITY_MEDIUM) {}) }
            assertFalse(worker.submit(PRIORITY_MEDIUM) { completed.add("rejected") })
            assertTrue(worker.submit(PRIORITY_MEDIUM, allowWhenFull = true) { completed.add("retry") })
            assertTrue(worker.submit(PRIORITY_HIGH) { completed.add("calendar") })

            release.countDown()
            assertEquals("calendar", completed.poll(10, SECONDS))
            assertEquals("retry", completed.poll(10, SECONDS))
            assertTrue(worker.submit(PRIORITY_MEDIUM) { completed.add("icon") })
            assertEquals("icon", completed.poll(10, SECONDS))
        } finally {
            release.countDown()
            worker.shutdownNow()
        }
    }
}
