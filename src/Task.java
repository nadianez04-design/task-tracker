public class Task {
    private int id;
    private String title;
    private boolean isDone;

    public Task(int id, String title){
        this.id = id;
        this.title = title;
        this.isDone = false;
    }

    public int getId() {return id;}
    public String getTitle() {return title;}
    public boolean isDone() {return isDone;}
    public void setDone(boolean done) {isDone = done;}

    @Override
    public String toString() {
        String status = isDone ? "x" : " ";
        return  status + " " + id + ". " + title;
    }
}
