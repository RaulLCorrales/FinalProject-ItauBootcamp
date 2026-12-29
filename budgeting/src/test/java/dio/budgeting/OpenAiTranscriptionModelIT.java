package dio.budgeting;


import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.ai.openai.OpenAiAudioTranscriptionModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.io.ClassPathResource;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@EnabledIfEnvironmentVariable(named = "OPENAI_API_KEY", matches = ".+")

public class OpenAiTranscriptionModelIT {
    @Autowired
    OpenAiAudioTranscriptionModel openAiAudioTranscriptionModel;

    @ParameterizedTest
    @CsvSource({
            "audio_1.mp3, 150 reais",
            "audio_2.mp3, 20 reais",
            "audio_3.mp3, 70 reais",
            "audio_4.mp3, 50 reais",
            "audio_5.mp3, 100 reais",
            "audio_6.mp3, 200 reais",
    })
    public void should_containExpectedKeywords_when_audioFilesAreProcessed
            (String fileName, String expectedKeyword){

        var recording = new ClassPathResource("audio/" + fileName);

        var response = openAiAudioTranscriptionModel.call(recording);

        assertThat(response).isNotEmpty();
        assertThat(response).contains(expectedKeyword);
        System.out.println(response);
    }
}
