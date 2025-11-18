import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

interface Task {

    // Executes the action characteristic of the task
    void execute();
}

interface Container {
    /**
     * Removes a Task from the Container.
     *
     * @return the removed Task, if the Container is not empty;
     *         null, otherwise
     */
    Task pop();

    /**
     * Inserts a Task in the Container.
     *
     * @param task the inserted Task
     */
    void push(Task task);

    /**
     * Returns the number of elements from the Container.
     *
     * @return The number of elements in this container.
     */
    int size();

    /**
     * Verifies if the Container is empty or not.
     *
     * @return true,  if the Container is empty
     *         false, otherwise
     */
    boolean isEmpty();

    /**
     * Transfers all the elements that exist in a Container in this Container.
     *
     * @param container the Container from which we should transfer elements.
     *                  After the transfer, container.size() == 0
     */
    void transferFrom(Container container);

    /**
     * Return all the tasks stored in the Container.
     *
     * @return The list of the tasks stored in the Container.
     */
    ArrayList<Task> getTasks();
}

// TODO [1.2]: Complete class OutTask
class OutTask implements Task {
    // field to store the message
    private final String message;

    // constructor
    public OutTask(String message) {
        this.message = message;
    }

    // Implement the execute() method
    @Override
    public void execute() {
        System.out.println(message);
    }
}

// TODO [1.2]: Create class RandomOutTask
//  Create a global Random instance which uses 12345 as seed
//      HINT: use final static to store this
//  Generate a random number in constructor and show its value
//      HINT: use a final field
class RandomOutTask implements Task {
    private static final Random RNG = new Random(12345);
    private final int value;

    public RandomOutTask() {
        this.value = RNG.nextInt();
    }

    @Override
    public void execute() {
        System.out.println("RandomOutTask: " + value);
    }
}

// TODO [1.3]: Create class CounterOutTask
//  Add a global counter and show its value after each incrementation
class CounterOutTask implements Task {
    private static int counter = 0;

    public CounterOutTask() {
        // no-op
    }

    @Override
    public void execute() {
        counter++;
        System.out.println("CounterOutTask: " + counter);
    }
}

// TODO [2]: Implement Stack and Queue
//  (transferFrom should move all the elements from
//  source container into the current one)

class Stack implements Container {
    private final ArrayList<Task> tasks = new ArrayList<>();

    @Override
    public Task pop() {
        if (tasks.isEmpty()) return null;
        return tasks.remove(tasks.size() - 1);
    }

    @Override
    public void push(Task task) {
        tasks.add(task);
    }

    @Override
    public int size() {
        return tasks.size();
    }

    @Override
    public boolean isEmpty() {
        return tasks.isEmpty();
    }

    @Override
    public void transferFrom(Container container) {
        // Move all elements from container into this stack
        // using container.pop() until empty.
        while (!container.isEmpty()) {
            Task t = container.pop();
            if (t != null) {
                this.push(t);
            }
        }
    }

    @Override
    public ArrayList<Task> getTasks() {
        return tasks;
    }
}

class Queue implements Container {
    private final ArrayList<Task> tasks = new ArrayList<>();

    @Override
    public Task pop() {
        if (tasks.isEmpty()) return null;
        return tasks.remove(0);
    }

    @Override
    public void push(Task task) {
        tasks.add(task);
    }

    @Override
    public int size() {
        return tasks.size();
    }

    @Override
    public boolean isEmpty() {
        return tasks.isEmpty();
    }

    @Override
    public void transferFrom(Container container) {
        while (!container.isEmpty()) {
            Task t = container.pop();
            if (t != null) {
                this.push(t);
            }
        }
    }

    @Override
    public ArrayList<Task> getTasks() {
        return tasks;
    }
}

// TODO [3]: Create the following interfaces: Minus, Plus, Mult, Div
//  and the Operation class which implements them

interface Minus {
    void minus(float value);
}

interface Plus {
    void plus(float value);
}

interface Mult {
    void mult(float value);
}

interface Div {
    void div(float value);
}

class Operation implements Minus, Plus, Mult, Div {
    private float number;

    public Operation(float initial) {
        this.number = initial;
    }

    public float getNumber() {
        return number;
    }

    @Override
    public void minus(float value) {
        number -= value;
    }

    @Override
    public void plus(float value) {
        number += value;
    }

    @Override
    public void mult(float value) {
        number *= value;
    }

    @Override
    public void div(float value) {
        if (value == 0.f) {
            System.out.println("Division by 0 is not possible");
            return;
        }
        number /= value;
    }
}


// TODO [4.1]: Create Song as a concrete class and
//  Album as an abstract class

class Song {
    private String name;
    private int id;
    private String composer;

    public Song(String name, int id, String composer) {
        this.name = name;
        this.id = id;
        this.composer = composer;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public String getComposer() {
        return composer;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setComposer(String composer) {
        this.composer = composer;
    }

    @Override
    public String toString() {
        return "Song{name=" + name + ", id=" + id + ", composer=" + composer + "}";
    }
}

abstract class Album {
    protected final List<Song> songs = new ArrayList<>();

    public abstract void addSong(Song song);

    public void removeSong(Song song) {
        songs.remove(song);
    }

    @Override
    public String toString() {
        return "Album{songs=" + songs.toString() + "}";
    }
}

// TODO [4.2]: Create DangerousAlbum, ThrillerAlbum and BadAlbum

class DangerousAlbum extends Album {

    @Override
    public void addSong(Song song) {
        if (isPrime(song.getId())) {
            songs.add(song);
        }
    }

    private boolean isPrime(int n) {
        if (n <= 1) return false;
        if (n <= 3) return true;
        if (n % 2 == 0) return false;
        int r = (int) Math.sqrt(n);
        for (int i = 3; i <= r; i += 2) {
            if (n % i == 0) return false;
        }
        return true;
    }
}

class ThrillerAlbum extends Album {

    @Override
    public void addSong(Song song) {
        if ("Michael Jackson".equals(song.getComposer()) && (song.getId() % 2 == 0)) {
            songs.add(song);
        }
    }
}

class BadAlbum extends Album {

    @Override
    public void addSong(Song song) {
        if (song.getName() != null && song.getName().length() == 3 && isPalindrome(song.getId())) {
            songs.add(song);
        }
    }

    private boolean isPalindrome(int n) {
        String s = Integer.toString(n);
        StringBuilder sb = new StringBuilder(s);
        return s.equals(sb.reverse().toString());
    }
}


public class Main {
    private static List<Task> taskList = new ArrayList<>();;

    private static void loadTasks() {
        // TODO: uncomment the lines below

        if (taskList.isEmpty()) {
            taskList.add(new OutTask("First message task"));
            taskList.add(new RandomOutTask());
            taskList.add(new CounterOutTask());
            taskList.add(new OutTask("Second message task"));
            taskList.add(new CounterOutTask());
            taskList.add(new RandomOutTask());
        }

        // The tasks are kept commented-out as in the original template.
        // You can uncomment the lines above to run the tests from main.
    }

    private static void test1() {
        for (Task task : taskList) {
            task.execute();
        }
    }

    private static void test2() {
        // TODO: uncomment the lines below

         System.out.println("----> Queue");
         Queue q = new Queue();
         for(Task task : taskList) {
             q.push(task);
         }
         q.pop();
         q.pop();
         for (Task task : q.getTasks()) {
             task.execute();
         }

         System.out.println("----> Stack");
         Stack s = new Stack();
         for(Task task : taskList) {
             s.push(task);
         }
         s.pop();
         s.pop();
         for (Task task : s.getTasks()) {
             task.execute();
         }

         System.out.println("----> Testing transferFrom");
         q.transferFrom(s);

         for (Task task : q.getTasks()) {
             task.execute();
         }

         // This should print true
         System.out.println(s.isEmpty());
    }

    static private void test3() {
        // TODO: uncomment the lines below

         Operation op = new Operation(13.5f);
         op.div(0.f);
         op.div(1.f);
         System.out.println(op.getNumber());  // 13.5
         op.mult(2.f);
         System.out.println(op.getNumber());  // 27
         op.minus(3.f);
         System.out.println(op.getNumber());  // 24
         op.plus(7.f);
         System.out.println(op.getNumber());  // 31
    }


    private static void test4() {
        // TODO: uncomment the lines below

         Song song1 = new Song("Bad", 101, "Michael Jackson");
         Song song2 = new Song("Dangerous", 19, "Michael Jackson");
         Song song3 = new Song("Heal the world", 53, "Composer");
         Song song4 = new Song("Thriller", 82, "Michael Jackson" );
         Song song5 = new Song("Beat it", 83, "Michel Jackson");
         Song song6 = new Song("Smooth Criminal", 77, "Composer");

         DangerousAlbum dangerous = new DangerousAlbum();
         dangerous.addSong(song2);
         dangerous.addSong(song3);
         dangerous.addSong(song6);
         System.out.println(dangerous);

         ThrillerAlbum thriller = new ThrillerAlbum();
         thriller.addSong(song4);
         thriller.addSong(song6);
         thriller.addSong(song5);
         System.out.println(thriller);

         BadAlbum bad = new BadAlbum();
         bad.addSong(song1);
         bad.addSong(song6);
         System.out.println(bad);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int task = scanner.nextInt();

        loadTasks();

        if (task == 1) {
            test1();
        } else if (task == 2) {
            test2();
        } else if (task == 3) {
            test3();
        } else {
            test4();
        }
    }
}
