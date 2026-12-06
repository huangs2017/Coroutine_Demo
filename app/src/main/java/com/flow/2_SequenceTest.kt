package com.flow

import kotlinx.coroutines.runBlocking

// Sequence 提供生产数据的逻辑，内部不保存数据（使用一条生产一条）
fun main() = runBlocking {
    val nums = sequence { //
        while (true) {
            yield(getData()) //
        }
    }

    for (num in nums) { //
        println(num)
        if (num == 1) break
    }

/*
    val sequence = (1..10).asSequence()
        .map { it * 2 }
        .filter { it % 3 == 0 }

    // 只有在调用toList()或for循环时，才会按需逐个计算
    for (num in sequence) {
        println(num)
    }
*/

}


fun getData(): Int {
    return 1
}