package software.ulpgc.katas.model;

public record Song(int index, String name, int minutes, int seconds, String artist){

    @Override
    public String toString() {
        return "Canción nº " + index +
                " :" + name +
                " (" + artist + ") | Duración: "
                + minutes + ":" + String.format("%02d", seconds);
    }
}
