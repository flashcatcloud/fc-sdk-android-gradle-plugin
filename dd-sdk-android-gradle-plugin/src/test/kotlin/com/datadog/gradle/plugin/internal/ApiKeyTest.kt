/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache License Version 2.0.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2020-Present Datadog, Inc.
 */

package com.datadog.gradle.plugin.internal

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ApiKeyTest {

    @Test
    fun `M mask the value W toString()`() {
        // Given
        val fakeValue = "fc0123456789abcdef0123456789abcd"
        val apiKey = ApiKey(fakeValue, ApiKeySource.ENVIRONMENT)

        // When
        val result = apiKey.toString()

        // Then
        assertThat(result).doesNotContain(fakeValue)
        assertThat(result).isEqualTo("ApiKey(value=***, source=ENVIRONMENT)")
    }
}
