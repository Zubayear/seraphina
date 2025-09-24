package com.lucienvirecourt.seraphina.startup

import com.fasterxml.jackson.module.kotlin.kotlinModule
import io.vertx.core.json.jackson.DatabindCodec
import io.vertx.kotlin.coroutines.CoroutineVerticle
import io.vertx.kotlin.coroutines.coAwait

class AppLauncher : CoroutineVerticle() {
  override suspend fun start() {
    setupJackson()
    super.start()
  }

  fun setupJackson() {
    DatabindCodec.mapper().registerModule(kotlinModule())
  }
}
