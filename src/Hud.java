public class Hud {

    private int playerHealth;
    private int maxHealth;
    private int currentTime;
    private int frameCount;
    private int fps;


    public Hud (Player player, int fps) {
        playerHealth = player.getHealth();
        maxHealth = player.getMaxHealth();
        currentTime = 0;
        this.fps = fps;

    }

    public void update(Player player) {

        //clock via frame count;
        frameCount++;
        currentTime = frameCount / fps;

        //get current health
        playerHealth = player.getHealth();

    }

    public void draw() {

        // draw clock in top right
        String time = Integer.toString(currentTime);
        StdDraw.text(90,45,time);

        // draw empty harts in top left

        for (int i = 1; i <= maxHealth; i++) {
            StdDraw.picture( -Start.xScale + (i * 10), Start.yScale - 8, "data/assets/emptyWhiteHeart.png", 15, 15, 0);
        }

        // fill in harts to match current health



        for (int i = 1; i <= playerHealth; i++) {
            StdDraw.picture( -Start.xScale + (i * 10), Start.yScale - 8, "data/assets/fullRedHeart.png", 15, 15, 0);
        }


    }

    public int getFrameCount() {
        return frameCount;
    }
}
