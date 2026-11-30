package onl.tesseract.creative.util.entityConverter;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import java.time.Duration;

@Converter(autoApply = true)
public class DurationConverter implements AttributeConverter<Duration, Long> {

    @Override
    public Long convertToDatabaseColumn(Duration duration) {
        System.out.print(duration.toSeconds());
        return duration.toSeconds();
    }

    @Override
    public Duration convertToEntityAttribute(Long l) {
        return Duration.ofSeconds(l);
    }
}
