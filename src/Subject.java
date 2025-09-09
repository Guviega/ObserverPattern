public interface Subject <T> {

    public void register(Observer o);
    public void unregister(Observer o);
    public void notificate();
    public int getUpdate();
}
