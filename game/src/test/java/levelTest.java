import item.Barrier;
import item.Key;
import item.Victory;
import main.LevelLoader;
import main.Screen;
import org.junit.Assert;
import org.junit.Test;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Added after the course: checks every level file and the level progression.
 * A new levelN.txt is picked up here automatically.
 */
public class levelTest {

    private static Set<String> reachable(LevelLoader.Level lv, int[] from, String walkable) {
        Set<String> seen = new HashSet<>();
        ArrayDeque<int[]> q = new ArrayDeque<>();
        q.add(from);
        seen.add(from[0] + "," + from[1]);
        while (!q.isEmpty()) {
            int[] c = q.poll();
            int[][] steps = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
            for (int[] s : steps) {
                int col = c[0] + s[0], row = c[1] + s[1];
                if (walkable.indexOf(lv.grid[row][col]) >= 0 && seen.add(col + "," + row)) {
                    q.add(new int[]{col, row});
                }
            }
        }
        return seen;
    }

    @Test
    public void thereAreExtraLevels() {
        Assert.assertTrue(LevelLoader.countFileLevels() >= 3);
    }

    @Test
    public void everyLevelCanBeFinished() {
        for (int n = 2; n < 2 + LevelLoader.countFileLevels(); n++) {
            LevelLoader.Level lv = LevelLoader.load(n);
            int[] start = lv.find('P').get(0);
            int[] exit = lv.find('V').get(0);
            String noBarrier = ".PKT*SV";
            Set<String> reach = reachable(lv, start, noBarrier);
            for (int[] k : lv.find('K')) {
                Assert.assertTrue("level " + n + ": key at " + Arrays.toString(k) + " unreachable", reach.contains(k[0] + "," + k[1]));
            }
            for (int[] b : lv.find('*')) {
                Assert.assertTrue("level " + n + ": bonus unreachable", reach.contains(b[0] + "," + b[1]));
            }
            if (!lv.find('B').isEmpty()) {
                Assert.assertFalse("level " + n + ": exit reachable without the barrier", reach.contains(exit[0] + "," + exit[1]));
            }
            Assert.assertTrue("level " + n + ": exit unreachable", reachable(lv, start, noBarrier + "B").contains(exit[0] + "," + exit[1]));
            Assert.assertFalse("level " + n + ": no name", lv.name.isEmpty());
        }
    }

    @Test
    public void badMapsAreRejected() {
        List<String> missingExit = new java.util.ArrayList<>(Arrays.asList("name x", "map"));
        for (int r = 0; r < 20; r++) {
            missingExit.add(r == 0 || r == 19 ? "####################" : (r == 1 ? "#P.................#" : "#..................#"));
        }
        try {
            LevelLoader.parse(missingExit, "test.txt");
            Assert.fail("a map without an exit should be rejected");
        } catch (IllegalArgumentException expected) {
            Assert.assertTrue(expected.getMessage().contains("V"));
        }
    }

    @Test
    public void loadLevelPlacesEverything() {
        Screen screen = new Screen();
        screen.setUpGame();
        screen.loadLevel(2);
        LevelLoader.Level lv = LevelLoader.load(2);
        int[] start = lv.find('P').get(0);
        Assert.assertEquals(start[0] * screen.tileSize, screen.player.x);
        Assert.assertEquals(start[1] * screen.tileSize, screen.player.y);
        Assert.assertEquals(lv.find('S').size(), screen.enemy.length);
        long keys = Arrays.stream(screen.items).filter(i -> i instanceof Key).count();
        long barriers = Arrays.stream(screen.items).filter(i -> i instanceof Barrier).count();
        long exits = Arrays.stream(screen.items).filter(i -> i instanceof Victory).count();
        Assert.assertEquals(lv.find('K').size(), keys);
        Assert.assertEquals(lv.find('B').size(), barriers);
        Assert.assertEquals(1, exits);
        Assert.assertEquals(1, screen.getTileType(0, 0)); // border wall
        Assert.assertEquals(2, screen.currentLevel);
        Assert.assertEquals(screen.playState, screen.gameState);
    }

    @Test
    public void progressionCarriesScoreAndRetryRestoresIt() {
        Screen screen = new Screen();
        screen.setUpGame();
        // reach the exit of level 1
        screen.player.setScore(250);
        screen.player.life = 2;
        screen.gameState = screen.victoryState;
        screen.update();
        Assert.assertEquals(screen.levelCompleteState, screen.gameState);

        screen.nextLevel();
        Assert.assertEquals(2, screen.currentLevel);
        Assert.assertEquals(250, screen.getPlayerScore()); // score carries over
        Assert.assertEquals(4, screen.player.life);        // healed one heart
        Assert.assertEquals(0, screen.getPlayerKeyCount()); // keys reset

        // die on level 2, then retry
        screen.player.setScore(400);
        screen.player.life = 0;
        screen.update();
        Assert.assertEquals(screen.gameOverState, screen.gameState);
        screen.retryLevel();
        Assert.assertEquals(2, screen.currentLevel);
        Assert.assertEquals(250, screen.getPlayerScore()); // back to the score the level started with
        Assert.assertEquals(screen.player.getmaxLife(), screen.player.life);
    }

    @Test
    public void lastLevelEndsTheGame() {
        Screen screen = new Screen();
        screen.setUpGame();
        screen.loadLevel(screen.totalLevels);
        screen.gameState = screen.victoryState;
        screen.update();
        Assert.assertEquals(screen.victoryState, screen.gameState);
    }
}
