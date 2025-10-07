public class Playlist {
    Song head;

    void addPlaylist(String title) {
        Song newNode = new Song(title);

        if (head == null) {
            head = newNode;
        } else {
            Song temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newNode;
        }
    }

    void displayPlaylist() {
        Song temp = head;
        while (temp != null) {
            System.out.print(temp.title);
            if (temp.next != null) {
                System.out.print(" -> ");
            }
            temp = temp.next;
        }
        System.out.println();
    }
}
