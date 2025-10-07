import java.util.LinkedList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Playlist list = new Playlist();

        list.addPlaylist("Everything u are");
        list.addPlaylist("Mr. Loverman");
        list.addPlaylist("Hey, girl you wanna be my world");
        list.addPlaylist("December");

        list.displayPlaylist();
    }
}