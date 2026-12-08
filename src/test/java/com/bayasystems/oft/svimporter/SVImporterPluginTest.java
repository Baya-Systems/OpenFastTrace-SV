package com.bayasystems.oft.svimporter;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.itsallcode.openfasttrace.importer.tag.TagImporterFactory;
import org.junit.jupiter.api.Test;

class SVImporterPluginTest {

    @Test
    void outranksTagImporterForSharedExtensions() {
        assertTrue(new SVImporterPlugin().getPriority() < new TagImporterFactory().getPriority());
    }
}
