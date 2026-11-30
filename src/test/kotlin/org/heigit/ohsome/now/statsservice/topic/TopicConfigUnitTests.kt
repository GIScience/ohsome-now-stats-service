package org.heigit.ohsome.now.statsservice.topic

import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test


class TopicConfigUnitTests {

    private val validNames = listOf("education", "poi", "amenity", "edit")
    private val mixedNames = listOf("education", "poi", "amenity", "kartoffelsupp")


    @Test
    fun areTopicsValid() {

        assertTrue(areTopicsValid(validNames))
        assertFalse(areTopicsValid(mixedNames))

    }


}