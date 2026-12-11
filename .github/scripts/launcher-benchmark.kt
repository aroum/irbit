    private var benchmarkSearchNs = 0L

    private fun measureLauncherUi() {
        val fixturePackage = "io.github.aroum.launcher.benchmarkfixture"
        val deadline = android.os.SystemClock.uptimeMillis() + 20_000
        fun warmIndex() {
            val fixture = apps.filter { it.componentName.packageName == fixturePackage }
            if (fixture.size != 500) {
                if (android.os.SystemClock.uptimeMillis() < deadline) screen.postDelayed(::warmIndex, 100)
                else android.util.Log.e("LauncherBenchmark", "ERROR Expected 500 fixture components, found ${fixture.size}")
                return
            }

            apps = fixture
            android.util.Log.i("LauncherBenchmark", "INDEX ${apps.size}")
            var iteration = 0
            fun runIteration() {
                val openStart = android.os.SystemClock.elapsedRealtimeNanos()
                show(Page.APPS)
                val list = checkNotNull(screen.findViewWithTag<android.widget.ListView>("benchmark-list"))
                val search = checkNotNull(screen.findViewWithTag<android.widget.EditText>("benchmark-search"))
                val observer = screen.viewTreeObserver
                observer.addOnPreDrawListener(object : android.view.ViewTreeObserver.OnPreDrawListener {
                    override fun onPreDraw(): Boolean {
                        if (list.childCount == 0) return true
                        observer.removeOnPreDrawListener(this)
                        observer.registerFrameCommitCallback {
                            val openNs = android.os.SystemClock.elapsedRealtimeNanos() - openStart
                            screen.post {
                                val position = iteration % 5
                                benchmarkSearchNs = 0
                                search.setText("Benchmark component $position")
                                if (benchmarkSearchNs <= 0 || list.count !in 1..499) {
                                    android.util.Log.e("LauncherBenchmark", "ERROR Search did not produce filtered results")
                                    return@post
                                }
                                if (iteration >= 5) {
                                    android.util.Log.i("LauncherBenchmark", "SAMPLE ${iteration - 4} $openNs $benchmarkSearchNs")
                                }
                                show(Page.HOME)
                                iteration++
                                if (iteration < 35) screen.postDelayed(::runIteration, 100)
                                else android.util.Log.i("LauncherBenchmark", "DONE")
                            }
                        }
                        return true
                    }
                })
            }
            screen.postDelayed(::runIteration, 100)
        }
        warmIndex()
    }
