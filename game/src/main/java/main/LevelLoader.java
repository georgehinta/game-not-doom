package main;

import enemy.Enemy_Spider;
import item.Barrier;
import item.BonusItem;
import item.Item;
import item.Key;
import item.Trap;
import item.Victory;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/**
 * Added after the course: loads levels 2 and up from text files in
 * src/main/resources/levels/ (level2.txt, level3.txt, ...).
 * Level 1 is still the original map set up by TileManager and ItemSetter.
 *
 * File format:
 *   name The Moat          (shown on screen)
 *   spider_speed 1         (optional, default 1)
 *   map                    (then exactly 20 rows of 20 characters)
 *
 * Map characters:
 *   #  wall      ~  water     .  grass
 *   P  player start (one)     V  exit (one)
 *   K  key       B  barrier (opens with 3 keys)
 *   T  trap      *  bonus item (worth 3 keys)    S  spider
 * Every letter sits on grass. Lines starting with // are comments.
 */
public class LevelLoader {

    public static final int SIZE = 20;

    /** A parsed level, before it is put on the screen. */
    public static class Level {
        public String name = "";
        public int spiderSpeed = 1;
        public char[][] grid = new char[SIZE][SIZE]; // grid[row][col]

        /** Tile number for the TileManager: 0 grass, 1 wall, 2 water. */
        public int tileAt(int col, int row) {
            char c = grid[row][col];
            if (c == '#') return 1;
            if (c == '~') return 2;
            return 0;
        }

        public List<int[]> find(char c) {
            List<int[]> out = new ArrayList<>();
            for (int row = 0; row < SIZE; row++) {
                for (int col = 0; col < SIZE; col++) {
                    if (grid[row][col] == c) out.add(new int[]{col, row});
                }
            }
            return out;
        }
    }

    /** Path of the resource file for level n. */
    public static String resourcePath(int n) {
        return "/levels/level" + n + ".txt";
    }

    /** Number of file-based levels, counting up from level2.txt until one is missing. */
    public static int countFileLevels() {
        int n = 2;
        while (LevelLoader.class.getResource(resourcePath(n)) != null) {
            n++;
        }
        return n - 2;
    }

    public static Level load(int n) {
        InputStream is = LevelLoader.class.getResourceAsStream(resourcePath(n));
        if (is == null) {
            throw new IllegalArgumentException("No level file " + resourcePath(n));
        }
        try (BufferedReader br = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))) {
            List<String> lines = new ArrayList<>();
            String line;
            while ((line = br.readLine()) != null) {
                lines.add(line);
            }
            return parse(lines, "level" + n + ".txt");
        } catch (IOException e) {
            throw new IllegalArgumentException("Could not read " + resourcePath(n), e);
        }
    }

    public static Level parse(List<String> lines, String fileName) {
        Level lv = new Level();
        int i = 0;
        // header
        for (; i < lines.size(); i++) {
            String raw = lines.get(i).trim();
            if (raw.isEmpty() || raw.startsWith("//")) continue;
            if (raw.equals("map")) { i++; break; }
            String[] parts = raw.split("\\s+", 2);
            String value = parts.length > 1 ? parts[1].trim() : "";
            switch (parts[0]) {
                case "name": lv.name = value; break;
                case "spider_speed": lv.spiderSpeed = Integer.parseInt(value); break;
                default: throw new IllegalArgumentException(fileName + ": unknown setting '" + parts[0] + "'");
            }
        }
        // map rows
        int row = 0;
        for (; i < lines.size() && row < SIZE; i++) {
            String raw = lines.get(i);
            if (raw.trim().isEmpty() || raw.trim().startsWith("//")) continue;
            raw = raw.trim();
            if (raw.length() != SIZE) {
                throw new IllegalArgumentException(fileName + ": map row " + row + " has " + raw.length() + " characters, needs " + SIZE);
            }
            for (int col = 0; col < SIZE; col++) {
                char c = raw.charAt(col);
                if ("#~.PVKBT*S".indexOf(c) < 0) {
                    throw new IllegalArgumentException(fileName + ": unknown map character '" + c + "' at col " + col + ", row " + row);
                }
                lv.grid[row][col] = c;
            }
            row++;
        }
        if (row != SIZE) {
            throw new IllegalArgumentException(fileName + ": map has " + row + " rows, needs " + SIZE);
        }
        // border must be wall, or the spider pathfinding walks off the map
        for (int k = 0; k < SIZE; k++) {
            if (lv.grid[0][k] != '#' || lv.grid[SIZE - 1][k] != '#' || lv.grid[k][0] != '#' || lv.grid[k][SIZE - 1] != '#') {
                throw new IllegalArgumentException(fileName + ": the outer border must be all walls (#)");
            }
        }
        if (lv.find('P').size() != 1) throw new IllegalArgumentException(fileName + ": needs exactly one P (player start)");
        if (lv.find('V').size() != 1) throw new IllegalArgumentException(fileName + ": needs exactly one V (exit)");
        int keysAvailable = lv.find('K').size() + 3 * lv.find('*').size();
        int keysNeeded = 3 * lv.find('B').size();
        if (keysAvailable < keysNeeded) {
            throw new IllegalArgumentException(fileName + ": " + lv.find('B').size() + " barrier(s) need " + keysNeeded + " keys, only " + keysAvailable + " on the map");
        }
        return lv;
    }

    /** Puts a parsed level on the screen: tiles, items, spiders and the player start. */
    public static void apply(Screen gp, Level lv) {
        for (int col = 0; col < SIZE; col++) {
            for (int row = 0; row < SIZE; row++) {
                gp.tileM.mapTileNum[col][row] = lv.tileAt(col, row);
            }
        }

        List<Item> items = new ArrayList<>();
        addItems(items, lv.find('K'), Key.class, gp);
        addItems(items, lv.find('B'), Barrier.class, gp);
        addItems(items, lv.find('V'), Victory.class, gp);
        addItems(items, lv.find('T'), Trap.class, gp);
        addItems(items, lv.find('*'), BonusItem.class, gp);
        gp.items = items.toArray(new Item[0]);

        List<int[]> spiders = lv.find('S');
        gp.enemy = new Enemy_Spider[spiders.size()];
        for (int k = 0; k < spiders.size(); k++) {
            Enemy_Spider s = new Enemy_Spider(gp);
            s.x = spiders.get(k)[0] * gp.tileSize;
            s.y = spiders.get(k)[1] * gp.tileSize;
            s.speed = lv.spiderSpeed;
            gp.enemy[k] = s;
        }

        int[] start = lv.find('P').get(0);
        gp.player.placeAt(start[0], start[1]);
    }

    private static void addItems(List<Item> items, List<int[]> spots, Class<? extends Item> type, Screen gp) {
        for (int[] spot : spots) {
            Item item;
            try {
                item = type.getDeclaredConstructor().newInstance();
            } catch (ReflectiveOperationException e) {
                throw new IllegalStateException("Could not create " + type.getSimpleName(), e);
            }
            item.x = spot[0] * gp.tileSize;
            item.y = spot[1] * gp.tileSize;
            items.add(item);
        }
    }
}
