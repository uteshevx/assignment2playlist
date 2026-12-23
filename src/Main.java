public class Main {
    public static void main(String[] args) {
        Artist a = new Artist("Aru Nova", "pop", 2018);
        Artist b = new Artist("Steppe", "indie", 2022);
        Song shared = new Song("Tagir", a, 185);
        Song dawn = new Song("Dawn", a, 160);
        Song road = new Song("Road to Oral", b, 200);
        Song night = new Song("Astana Lights", b, 214);
        System.out.println(a);
        System.out.println(b);
        System.out.println(new Artist(" ", null, 1800));
        System.out.println(new Song(null, null, -5));

        Playlist study = new Playlist("Study", 5);
        Playlist travel = new Playlist("Travel", 4);
        study.add(dawn);
        study.add(shared);
        study.add(night);
        travel.add(shared);
        travel.add(road);
        study.playAll();
        study.playAll();
        travel.playAll();
        shared.like();
        shared.like();
        road.like();

        System.out.println();
        study.printReport();
        travel.printReport();
        System.out.println("Same song object: " + (study.get(1) == travel.get(0)));
        System.out.println("Tagir plays: Study=" + study.get(1).getPlays()
                + ", Travel=" + travel.get(0).getPlays());
        System.out.println("Most played in Study: " + study.mostPlayed().getTitle());

        System.out.println();
        study.moveUp(1);
        System.out.println("After moveUp(1), first: " + study.get(0).getTitle());
        System.out.println("Removed: " + study.remove(1).getTitle());
        study.printReport();
        Song[] copy = study.getSongs();
        copy[0] = null;
        System.out.println("After copy[0] = null, Study still starts with "
                + study.get(0).getTitle());
    }
}
