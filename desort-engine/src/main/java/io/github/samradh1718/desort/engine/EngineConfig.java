package io.github.samradh1718.desort.engine;
import java.nio.file.Path;

public final class EngineConfig{
    private final Path dataDirectory;

    public EngineConfig(Path dataDirectory){

        if(dataDirectory == null || dataDirectory.toString().isBlank()){

            throw new IllegalArgumentException(
                "data directory cannot be null or blank"
            );
        }

        this.dataDirectory=dataDirectory;
    }

    public Path getDataDirectory(){
        return dataDirectory;
    }

    public static EngineConfig defaults(){
        return new EngineConfig(Path.of("data"));
    }
}