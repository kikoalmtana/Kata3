package software.ulpgc.katas.adapters;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import software.ulpgc.katas.adapters.dtos.SongDTO;
import software.ulpgc.katas.model.Song;
import software.ulpgc.katas.ports.SongDeserializer;

import java.util.ArrayList;
import java.util.List;

public class JsonSongDeserializer implements SongDeserializer {
    @Override
    public List<Song> deserialize(String value) {
        return deserialize(new Gson()
                .fromJson(value, JsonObject.class)
                .get("data").getAsJsonArray());
    }

    private List<Song> deserialize(JsonArray array) {
        List<Song> songs = new ArrayList<>();
        for (JsonElement jsonElement : array) {
            songs.add(deserialize(jsonElement));
        }
        return songs;
    }

    private Song deserialize(JsonElement jsonElement) {
        return deserialize(new Gson().fromJson(jsonElement, SongDTO.class));
    }

    private Song deserialize(SongDTO song) {
        return new Song(song.track_position,
                song.title_short,
                song.duration / 60,
                song.duration % 60,
                song.artist.name);
    }
}
