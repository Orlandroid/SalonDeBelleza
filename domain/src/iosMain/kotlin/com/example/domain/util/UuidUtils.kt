package com.example.domain.util

import platform.Foundation.NSUUID

actual fun generateUuid(): String = NSUUID().UUIDString
