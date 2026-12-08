package com.bayasystems.oft.svimporter;

import java.util.Objects;
import java.util.logging.Logger;

import org.itsallcode.openfasttrace.api.importer.*;
import org.itsallcode.openfasttrace.api.importer.input.InputFile;

import com.bayasystems.oft.svimporter.util.SVConstants;

public class SVImporterPlugin extends AbstractImporterFactory {

    // OFT's tag importer also claims .sv, .v and .inc since 4.2.2; the lowest priority value wins,
    // so this must stay below TagImporterFactory's 10000 or SV tags lose their covered-name ids.
    static final int PRIORITY = 1000;

    private static final Logger LOG = Logger
            .getLogger(SVImporterPlugin.class.getName());

    @Override
    public int getPriority() {
        return PRIORITY;
    }

    @Override
    public boolean supportsFile(InputFile file) {
        // Accept .sv and .v files
        final String filename = file.getPath();
        for (String pattern : SVConstants.supportedFilenamePatterns) {
            if (filename.toLowerCase().endsWith(pattern)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public Importer createImporter(InputFile file, ImportEventListener listener) {
        if (!supportsFile(file))
        {
            throw new ImporterException(
                    "File '" + file + "' not supported for import. Supported file name patterns: "
                            + SVConstants.supportedFilenamePatterns);
        }
        LOG.finest(() -> "Creating importer for file " + file);

        return new SVImporter(Objects.requireNonNull(file), Objects.requireNonNull(listener));
    }

}