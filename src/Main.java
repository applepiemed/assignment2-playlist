public class Main {
    public static void main(String[] args) {
        System.out.println("=== Artists and songs ===");
        Artist aru = new Artist("Aru Nova", "pop", 2018);
        Artist steppe = new Artist("Steppe Echo", "rock", 2009);
        Song lights = new Song("City Lights", aru, 185);
        Song rain = new Song("Morning Rain", aru, 214); // same artist object as City Lights
        Song road = new Song("Long Road", steppe, 247);
        Song mine = new Song("YOUR NAME", steppe, 200); // TODO: write your own name here

        System.out.println(aru);
        System.out.println(steppe);
        System.out.println("Two songs share one artist object: "
                + (lights.getArtist() == rain.getArtist()));
        System.out.println(aru.getName() + " active in 2017: " + aru.isActiveIn(2017));
        System.out.println(aru.getName() + " active in 2020: " + aru.isActiveIn(2020));

        System.out.println();
        System.out.println("=== Invalid data ===");
        Artist badArtist = new Artist("  ", null, 1800);
        Song badSong = new Song(null, null, -5);
        System.out.println(badArtist);
        System.out.println(badSong);

        System.out.println();
        System.out.println("=== Two playlists, City Lights is in both ===");
        Playlist study = new Playlist("Study", 5);
        study.add(lights);
        study.add(rain);
        study.add(mine);
        Playlist trip = new Playlist("Road trip", 4);
        trip.add(road);
        trip.add(lights);
        System.out.println("Add City Lights to Study again: " + study.add(lights));

        study.playAll();
        study.playAll();
        trip.playAll();
        lights.like();
        lights.like();
        road.like();
        System.out.println("Second like for Long Road after one play: " + road.like());
        System.out.println("Like rate of City Lights: " + lights.likeRate());
        study.printReport();
        trip.printReport();

        System.out.println();
        System.out.println("=== The shared song ===");
        System.out.println("Same object: " + (study.get(0) == trip.get(1)));
        System.out.println("Plays seen from Study: " + study.get(0).getPlays());
        System.out.println("Plays seen from Road trip: " + trip.get(1).getPlays());

        System.out.println();
        System.out.println("=== mostPlayed, moveUp, remove ===");
        System.out.println("Most played in Study: " + study.mostPlayed());
        System.out.println("Move song 3 up: " + study.moveUp(2));
        System.out.println("Move song 1 up: " + study.moveUp(0));
        study.printReport();
        System.out.println("Removed: " + study.remove(1));
        System.out.println("Remove with a bad index: " + study.remove(10));
        study.printReport();

        System.out.println();
        System.out.println("=== getSongs() returns a copy ===");
        Song[] copy = study.getSongs();
        copy[0] = null;
        System.out.println("copy[0] after the change: " + copy[0]);
        System.out.println("Study still has: " + study.get(0));
    }
}
