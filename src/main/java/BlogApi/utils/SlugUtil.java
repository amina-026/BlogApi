package BlogApi.utils;

import java.text.Normalizer;
import java.util.Locale;

public class SlugUtil {

    public static String toSlug(String text) {

        if (text == null || text.isBlank()) {
            return "";
        }

        // Kiçik hərflərə çeviririk
        String slug = text.toLowerCase(Locale.ROOT);

        // Azərbaycan hərflərini uyğunlaşdırırıq
        slug = slug
                .replace("ə", "e")
                .replace("ı", "i")
                .replace("ö", "o")
                .replace("ü", "u")
                .replace("ğ", "g")
                .replace("ş", "s")
                .replace("ç", "c");

        // Diakritik işarələri silirik
        slug = Normalizer.normalize(slug, Normalizer.Form.NFD);
        slug = slug.replaceAll("\\p{M}", "");

        // Hərf və rəqəmlərdən başqa simvolları tireyə çeviririk
        slug = slug.replaceAll("[^a-z0-9]+", "-");

        // Başdakı və sondakı tireləri silirik
        slug = slug.replaceAll("^-|-$", "");

        return slug;
    }
}