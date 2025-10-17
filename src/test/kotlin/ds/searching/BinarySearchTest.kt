package ds.searching

import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.shouldBe
import io.kotest.property.Arb
import io.kotest.property.arbitrary.int
import io.kotest.property.arbitrary.list
import io.kotest.property.checkAll

class BinarySearchTest : StringSpec({

    "finds present elements and returns -1 for missing" {
        val data = listOf(-3, -1, 0, 2, 2, 5, 8)
        binarySearch(data, -3) shouldBe 0
        binarySearch(data, 0) shouldBe 2
        val idx = binarySearch(data, 2)
        // any valid index of value 2 is acceptable
        data[idx] shouldBe 2
        binarySearch(data, 7) shouldBe -1
    }

    "property: finds first, middle, and last elements" {
        checkAll(Arb.list(Arb.int(min = -1000, max = 1000), 0..80)) { raw ->
            val sorted = raw.sorted()
            if (sorted.isEmpty()) {
                binarySearch(sorted, 42) shouldBe -1
            } else {
                val candidates = listOf(0, sorted.size / 2, sorted.lastIndex).distinct()
                candidates.forEach { pos ->
                    val target = sorted[pos]
                    val found = binarySearch(sorted, target)
                    (found >= 0 && sorted[found] == target) shouldBe true
                }
            }
        }
    }
})
