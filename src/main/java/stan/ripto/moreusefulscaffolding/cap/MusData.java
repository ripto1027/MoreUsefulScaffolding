package stan.ripto.moreusefulscaffolding.cap;

public class MusData implements IMusData {
    private boolean down = false;

    @Override
    public void setDown(boolean value) {
        this.down = value;
    }

    @Override
    public boolean getDown() {
        return this.down;
    }
}
