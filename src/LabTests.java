public class LabTests {
    private static int passed;
    private static int failed;

    private static void check(boolean condition, String label) {
        if (condition) {
            passed++;
            System.out.println("PASS " + label);
        } else {
            failed++;
            System.out.println("FAIL " + label);
        }
    }

    public static void main(String[] args) {
        Artist a = new Artist("A", "pop", 1900);
        Song x = new Song("X", a, 185);
        Song y = new Song("X", a, 185);
        Song z = new Song("Z", a, 1);
        Playlist p = new Playlist("Test", 3);

        check(x.getArtist() == a && x.duration().equals("3:05"), "Normal: artist and duration");
        check(x.likeRate() == 0 && !x.like(), "Boundary: zero plays");
        x.play();
        x.play();
        check(x.like() && x.likeRate() == 0.5, "Normal: fractional rate");
        check(x.like() && !x.like() && x.getLikes() == 2, "Boundary: like limit");
        check(a.isActiveIn(1900) && !a.isActiveIn(1899), "Boundary: first year");
        check(new Artist("B", "pop", 2026).isActiveIn(2026), "Boundary: latest year");
        check(z.duration().equals("0:01") && new Song("Y", a, 3600).duration().equals("60:00"),
                "Boundary: song lengths");
        check(new Playlist(null, -1).getCapacity() == 1
                && new Playlist("", 101).getCapacity() == 100, "Boundary: capacity");
        check(p.mostPlayed() == null && p.getSongs().length == 0, "Boundary: empty list");
        Artist bad = new Artist(null, " ", 2027);
        check(bad.toString().equals("Unknown artist (other)") && !bad.isActiveIn(2027),
                "Invalid: artist");
        Song invalid = new Song(" ", null, 3601);
        check(invalid.getTitle().equals("Untitled") && invalid.duration().equals("-:--")
                && invalid.getArtist().getDebutYear() == 0, "Invalid: song");
        check(!p.add(null) && p.add(y) && !p.add(y), "Invalid: null and duplicate");
        check(p.add(x) && p.add(z) && p.totalSeconds() == 371, "Normal: distinct objects");
        check(!p.add(invalid) && p.getCount() == 3, "Invalid: full list");
        check(p.remove(-1) == null && p.get(3) == null && !p.moveUp(0)
                && !p.moveUp(3), "Invalid: indices");
        p.playAll();
        check(p.mostPlayed() == x && z.getPlays() == 1, "Normal: play all and find leader");
        y.play();
        y.play();
        check(p.mostPlayed() == y, "Boundary: first wins tie");
        check(p.moveUp(1) && p.get(0) == x && p.get(1) == y, "Normal: swap");
        check(p.remove(1) == y && p.get(1) == z && p.getCount() == 2, "Normal: close gap");
        Song[] copy = p.getSongs();
        check(copy.length == 2 && copy[0] == x, "Normal: copy size and identity");
        copy[0] = null;
        check(p.get(0) == x, "Normal: independent array");
        Playlist q = new Playlist("Other", 1);
        q.add(x);
        q.playAll();
        check(p.get(0).getPlays() == 4, "Normal: shared plays");
        System.out.println("Passed: " + passed + "  Failed: " + failed);
    }
}
