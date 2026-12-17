package com.v2ray.ang.enums

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class LanguageTest {

    @Test
    fun fromCode_mapsCodesToCorrectLanguages() {
        assertEquals(Language.AUTO, Language.fromCode("auto"))
        assertEquals(Language.ENGLISH, Language.fromCode("en"))
        assertEquals(Language.CHINA, Language.fromCode("zh-rCN"))
        assertEquals(Language.TRADITIONAL_CHINESE, Language.fromCode("zh-rTW"))
        assertEquals(Language.AUTO, Language.fromCode("unknown"))
    }

    @Test
    fun fromLanguageTag_mapsLanguageTagsToCorrectLanguages() {
        assertEquals(Language.AUTO, Language.fromLanguageTag(null))
        assertEquals(Language.AUTO, Language.fromLanguageTag(""))
        assertEquals(Language.ENGLISH, Language.fromLanguageTag("en"))
        assertEquals(Language.ENGLISH, Language.fromLanguageTag("en-US"))
        assertEquals(Language.CHINA, Language.fromLanguageTag("zh-CN"))
        assertEquals(Language.CHINA, Language.fromLanguageTag("zh-rCN"))
        assertEquals(Language.CHINA, Language.fromLanguageTag("zh-Hans"))
        assertEquals(Language.TRADITIONAL_CHINESE, Language.fromLanguageTag("zh-TW"))
        assertEquals(Language.TRADITIONAL_CHINESE, Language.fromLanguageTag("zh-rTW"))
        assertEquals(Language.TRADITIONAL_CHINESE, Language.fromLanguageTag("zh-HK"))
        assertEquals(Language.TRADITIONAL_CHINESE, Language.fromLanguageTag("zh-Hant"))
    }

    @Test
    fun languageEntriesAndValues_containAllLanguagesInOrder() {
        val expectedEntries = listOf(
            "auto",
            "English",
            "中文简体",
            "中文繁體"
        )
        val expectedValues = listOf(
            "auto",
            "en",
            "zh-rCN",
            "zh-rTW"
        )

        assertEquals(expectedEntries, Language.languageEntries)
        assertEquals(expectedValues, Language.languageValues)
    }
}
