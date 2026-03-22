package runner

import com.intuit.karate.Runner
import com.intuit.karate.junit5.Karate

class KarateTestRunner {
    @Karate.Test
    fun testAll(): Karate {
        return Karate.run("classpath:features")
            .outputCucumberJson(true)
    }
}