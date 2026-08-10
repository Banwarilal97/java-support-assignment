import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.List;

public class Task5 {

private static final Logger logger = LoggerFactory.getLogger(Task5.class);

public ValidationResult validate(Document doc) {
    try {
        if (doc == null) {
            throw new RuntimeException("Document is null");
        }

        String content = doc.extractContent();

        if (content.isEmpty()) {
            throw new RuntimeException("Empty content");
        }

        return runValidationRules(content);

    } catch (Exception e) {
        // FIX: Use SLF4J instead of e.printStackTrace().
        logger.error("Validation error", e);

        // FIX: Do not return null from the catch block.
        throw e;
    }
}

public void validateBatch(List<Document> docs) {
    for (Document doc : docs) {
        try {
            ValidationResult r = validate(doc);

            // FIX: Check the result before calling isValid().
            if (r != null && r.isValid()) {
                saveResult(r);
            }

        } catch (Exception e) {
            // FIX: Do not silently swallow the exception; log it.
            logger.error("Error while validating document", e);
        }
    }
}


}