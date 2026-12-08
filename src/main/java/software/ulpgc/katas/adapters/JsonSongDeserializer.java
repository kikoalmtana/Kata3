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
    public List<Song> deserialize(String json) {
        return deserialize(new Gson()
                .fromJson(json, JsonObject.class)
                .get("data")
                .getAsJsonArray());
    }

    private List<Song> deserialize(JsonArray array) {
        List<Song> songs = new ArrayList<>();

        for (JsonElement item : array) {
            songs.add(deserialize(item));
        }

        return songs;
    }

    private Song deserialize(JsonElement item) {
        return deserialize(new Gson().fromJson(item, SongDTO.class));
    }

    private Song deserialize(SongDTO song) {
        return new Song(song.track_position,
                song.title_short,
                song.duration / 60,
                song.duration % 60,
                song.artist.name);
    }
}
