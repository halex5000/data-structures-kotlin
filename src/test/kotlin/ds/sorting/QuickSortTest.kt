package ds.sorting

import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.shouldBe
import io.kotest.property.Arb
import io.kotest.property.arbitrary.int
import io.kotest.property.arbitrary.list
import io.kotest.property.checkAll

class QuickSortTest : StringSpec({

    "sorts small arrays deterministically" {
        val data = intArrayOf(3, 1, 2, 2, -5)
        quickSort(data)
        data.toList() shouldBe listOf(-5, 1, 2, 2, 3)
    }

    "handles empty and single-element arrays" {
        val empty = intArrayOf()
        quickSort(empty)
        empty.toList() shouldBe emptyList()

        val single = intArrayOf(42)
        quickSort(single)
        single.toList() shouldBe listOf(42)
    }

    "property: output is sorted permutation of input" {
        checkAll(Arb.list(Arb.int(min = -10_000, max = 10_000), 0..200)) { values ->
            val ints = values.toIntArray()
            val originalSize = ints.size
            val sortedCopy = values.sorted()
            quickSort(ints)

            // Sorted and same size
            ints.toList() shouldBe sortedCopy
            ints.size shouldBe originalSize
        }
    }
})
