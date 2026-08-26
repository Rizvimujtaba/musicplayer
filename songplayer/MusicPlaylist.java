import java.util.Scanner;

// Node class for doubly linked list
class Song {
    String title;
    Song next;
    Song prev;

    public Song(String title) {
        this.title = title;
        this.next = null;
        this.prev = null;
    }
}

// Playlist class using doubly linked list
class Playlist {
    private Song head;
    private Song tail;
    private Song current;

    public Playlist() {
        head = null;
        tail = null;
        current = null;
    }

    // Add song to the end of playlist
    public void addSong(String title) {
        Song newSong = new Song(title);
        if (head == null) {
            head = tail = current = newSong;
        } else {
            tail.next = newSong;
            newSong.prev = tail;
            tail = newSong;
        }
        System.out.println("Added: " + title);
    }

    // Delete a song by title
    public void deleteSong(String title) {
        if (head == null) {
            System.out.println("Playlist is empty!");
            return;
        }

        Song temp = head;
        while (temp != null) {
            if (temp.title.equals(title)) {
                // If deleting the only song
                if (temp == head && temp == tail) {
                    head = tail = current = null;
                }
                // If deleting head
                else if (temp == head) {
                    head = head.next;
                    head.prev = null;
                    if (current == temp) current = head;
                }
                // If deleting tail
                else if (temp == tail) {
                    tail = tail.prev;
                    tail.next = null;
                    if (current == temp) current = tail;
                }
                // If deleting middle node
                else {
                    temp.prev.next = temp.next;
                    temp.next.prev = temp.prev;
                    if (current == temp) current = temp.next;
                }
                System.out.println("Deleted: " + title);
                return;
            }
            temp = temp.next;
        }
        System.out.println("Song not found: " + title);
    }

    // Search for a song
    public void searchSong(String title) {
        Song temp = head;
        int position = 1;
        while (temp != null) {
            if (temp.title.equals(title)) {
                System.out.println("Found '" + title + "' at position " + position);
                return;
            }
            temp = temp.next;
            position++;
        }
        System.out.println("Song not found: " + title);
    }

    // Play next song
    public void nextSong() {
        if (current == null) {
            System.out.println("Playlist is empty!");
        } else if (current.next == null) {
            System.out.println("Already at the last song: " + current.title);
        } else {
            current = current.next;
            System.out.println("Now playing: " + current.title);
        }
    }

    // Play previous song
    public void previousSong() {
        if (current == null) {
            System.out.println("Playlist is empty!");
        } else if (current.prev == null) {
            System.out.println("Already at the first song: " + current.title);
        } else {
            current = current.prev;
            System.out.println("Now playing: " + current.title);
        }
    }

    // Forward traversal (from current position)
    public void forwardTraversal() {
        if (head == null) {
            System.out.println("Playlist is empty!");
            return;
        }
        System.out.println("\n--- Forward Traversal ---");
        Song temp = current != null ? current : head;
        while (temp != null) {
            System.out.print(temp.title);
            if (temp.next != null) System.out.print(" -> ");
            temp = temp.next;
        }
        System.out.println();
    }

    // Backward traversal (from current position)
    public void backwardTraversal() {
        if (head == null) {
            System.out.println("Playlist is empty!");
            return;
        }
        System.out.println("\n--- Backward Traversal ---");
        Song temp = current != null ? current : tail;
        while (temp != null) {
            System.out.print(temp.title);
            if (temp.prev != null) System.out.print(" -> ");
            temp = temp.prev;
        }
        System.out.println();
    }

    // Display entire playlist
    public void displayPlaylist() {
        if (head == null) {
            System.out.println("Playlist is empty!");
            return;
        }
        System.out.println("\n--- Playlist ---");
        Song temp = head;
        int index = 1;
        while (temp != null) {
            System.out.println(index + ". " + temp.title + (temp == current ? " [CURRENT]" : ""));
            temp = temp.next;
            index++;
        }
    }
}

// Main class
public class MusicPlaylist {
    public static void main(String[] args) {
        Playlist playlist = new Playlist();
        Scanner scanner = new Scanner(System.in);
        int choice;
        
        do {
            System.out.println("\n=== MUSIC PLAYLIST MENU ===");
            System.out.println("1. Add Song");
            System.out.println("2. Delete Song");
            System.out.println("3. Search Song");
            System.out.println("4. Next Song");
            System.out.println("5. Previous Song");
            System.out.println("6. Forward Traversal");
            System.out.println("7. Backward Traversal");
            System.out.println("8. Display Playlist");
            System.out.println("9. Exit");
            System.out.print("Enter your choice: ");
            
            choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            
            switch (choice) {
                case 1:
                    System.out.print("Enter song title: ");
                    String title = scanner.nextLine();
                    playlist.addSong(title);
                    break;
                    
                case 2:
                    System.out.print("Enter song title to delete: ");
                    title = scanner.nextLine();
                    playlist.deleteSong(title);
                    break;
                    
                case 3:
                    System.out.print("Enter song title to search: ");
                    title = scanner.nextLine();
                    playlist.searchSong(title);
                    break;
                    
                case 4:
                    playlist.nextSong();
                    break;
                    
                case 5:
                    playlist.previousSong();
                    break;
                    
                case 6:
                    playlist.forwardTraversal();
                    break;
                    
                case 7:
                    playlist.backwardTraversal();
                    break;
                    
                case 8:
                    playlist.displayPlaylist();
                    break;
                    
                case 9:
                    System.out.println("Exiting... Goodbye!");
                    break;
                    
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        } while (choice != 9);
        
        scanner.close();
    }
}