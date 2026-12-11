package io.github.aroum.launcher

internal const val PRIORITY_HIGH = 0
internal const val PRIORITY_MEDIUM = 1
internal const val PRIORITY_LOW = 2

internal class BackgroundWork {
    private val nextSequence = java.util.concurrent.atomic.AtomicLong(0)
    private val queue = java.util.concurrent.PriorityBlockingQueue<Runnable>()
    private val worker = java.util.concurrent.ThreadPoolExecutor(
        1, 1, 0L, java.util.concurrent.TimeUnit.MILLISECONDS, queue,
    )

    private class PriorityTask(
        val priority: Int,
        val sequence: Long,
        private val block: Runnable,
    ) : Runnable, Comparable<PriorityTask> {
        override fun run() = block.run()
        override fun compareTo(other: PriorityTask): Int =
            priority.compareTo(other.priority).let { if (it != 0) it else sequence.compareTo(other.sequence) }
    }

    val isShutdown: Boolean get() = worker.isShutdown

    fun shutdownNow() {
        worker.shutdownNow()
    }

    fun submit(priority: Int, allowWhenFull: Boolean = false, task: () -> Unit): Boolean {
        if (worker.isShutdown) return false
        if (!allowWhenFull && queue.size >= 128 && priority >= PRIORITY_MEDIUM) return false
        worker.execute(PriorityTask(priority, nextSequence.getAndIncrement(), Runnable(task)))
        return true
    }
}
