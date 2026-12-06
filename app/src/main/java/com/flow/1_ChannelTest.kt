package com.flow

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.ObsoleteCoroutinesApi
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.channels.actor
import kotlinx.coroutines.channels.produce
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlin.coroutines.EmptyCoroutineContext

// Channel 使用示例
fun main() = runBlocking {
    val scope = CoroutineScope(EmptyCoroutineContext)
    val channel = Channel<Int>() //
    scope.launch {
        for (num in 1..100) {
            channel.send(num) //
            delay(1000)
        }
    }
    scope.launch {
        for (num in channel) { //
            println("Number: $num")
        }
    }
    delay(10000)
}


/*
// 把 Channel 的创建和发送消息合到一起
fun main2() = runBlocking {
    val scope = CoroutineScope(EmptyCoroutineContext)
    val receiver = scope.produce { // 提供一个协程，在内部创建 Channel 并提供 SendChannel，返回 ReceiveChannel
        for (num in 1..100) {
            send(num) //
            delay(1000)
        }
    }
    scope.launch {
        for (num in receiver) { //
            println("Number: $num")
        }
    }
    delay(10000)
}


// 把 Channel 的创建和接收消息合到一起
@OptIn(ObsoleteCoroutinesApi::class)
fun main3() = runBlocking {
    val scope = CoroutineScope(EmptyCoroutineContext)
    val sender = scope.actor<Int> { //提供一个协程，在内部创建 Channel 并提供 ReceiveChannel，返回 SendChannel
        for (num in this) { //
            println("Number: $num")
        }
    }
    scope.launch {
        for (num in 1..100) {
            sender.send(num) //
            delay(1000)
        }
    }
    delay(10000)
}
*/