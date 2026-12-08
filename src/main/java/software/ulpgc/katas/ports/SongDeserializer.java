package software.ulpgc.katas.ports;

import software.ulpgc.katas.model.Song;
import java.util.List;

public interface SongDeserializer {
    List<Song> deserialize(String value);
}
