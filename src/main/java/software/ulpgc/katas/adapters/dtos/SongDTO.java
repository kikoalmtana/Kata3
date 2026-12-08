package software.ulpgc.katas.adapters.dtos;

public class SongDTO {
    public int track_position;
    public String title_short;
    public int duration;
    public Artist artist;

    public class Artist {
        public String name;
    }
}
