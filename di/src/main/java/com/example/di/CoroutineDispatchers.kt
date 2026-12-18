package com.example.di

import kotlinx.coroutines.CoroutineDispatcher

class CoroutineDispatchers
    constructor(
        @param:DefaultDispatcher
        val default: CoroutineDispatcher,
        @param:MainDispatcher
        val main: CoroutineDispatcher,
        @param:IoDispatcher
        val io: CoroutineDispatcher,
        @param:MainImmediateDispatcher
        val immediate: CoroutineDispatcher
    )

@Retention(AnnotationRetention.BINARY)
annotation class DefaultDispatcher

@Retention(AnnotationRetention.BINARY)
annotation class IoDispatcher

@Retention(AnnotationRetention.BINARY)
annotation class MainDispatcher

@Retention(AnnotationRetention.BINARY)
annotation class MainImmediateDispatcher
