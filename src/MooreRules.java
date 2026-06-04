public class MooreRules {
    private int[] birth;
    private int[] survive;

    public MooreRules(int[] birth, int[] survive) {
        this.birth = birth;
        this.survive = survive;
    }

    public boolean shouldBeBorn(int neighbors) {
        for(int b : this.birth) {
            if (neighbors == b) {
                return true;
            }
        }

        return false;
    }

    public boolean shouldSurvive(int neighbors) {
        for(int s : this.survive) {
            if (neighbors == s) {
                return true;
            }
        }

        return false;
    }
}