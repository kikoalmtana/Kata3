package software.ulpgc.katas.adapters.dtos;

public class SongDTO {
    public String title_short;
    public int duration;
    public String track_position;
    public Artist artist;

    public  class Artist {
        public String name;
    }
}
