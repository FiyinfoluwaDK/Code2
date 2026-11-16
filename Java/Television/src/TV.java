public class TV {

    private int currentChannel = 1;


    public void nextChannel() {
        if (currentChannel == 13) {
            currentChannel = 1;
        } else {
            currentChannel++;
        }
    }

    public void previousChannel() {
        if (currentChannel == 1) {
            currentChannel = 13;
        } else {
            currentChannel--;
        }
    }

    public boolean inputChannel(int channel) {
        if (channel >= 1 && channel <= 13) {
            currentChannel = channel;
            return true;
        }

        return false;
    }

    public int randomChannel() {
        currentChannel = (int) (Math.random() * 13) + 1;
        return currentChannel;
    }

    public int getCurrentChannel() {
        return currentChannel;
    }
}