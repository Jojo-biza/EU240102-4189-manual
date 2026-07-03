import java.io.*;
import java.util.ArrayList;
import java.util.List;

// 3. Custom Object implementing Serializable
class UserProfile implements Serializable {
    private static final long serialVersionUID = 1L;
    
    String username;
    // 2nd Tip: transient excludes sensitive fields from serialization streams
    transient String temporarySessionToken; 

    public UserProfile(String username, String temporarySessionToken) {
        this.username = username;
        this.temporarySessionToken = temporarySessionToken;
    }
}

class BinaryIOExercises {

    // 1. Serialize and Deserialize List of Objects
    public static void serializeList(String filepath, List<String> list) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filepath))) {
            oos.writeObject(list);
            System.out.println("List serialized successfully.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @SuppressWarnings("unchecked")
    public static List<String> deserializeList(String filepath) {
        // 4. Error Handling: Explicit handling of InvalidClassException and ClassNotFoundException
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filepath))) {
            return (List<String>) ois.readObject();
        } catch (InvalidClassException e) {
            System.out.println("Class version mismatch detected: " + e.getMessage());
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error reading binary stream: " + e.getMessage());
        }
        return new ArrayList<>();
    }

    // 2. Binary Counter: Sequential sequence of primitive integers
    public static void writeAndReadInts(String filepath) {
        // Writing primitives
        try (DataOutputStream dos = new DataOutputStream(new FileOutputStream(filepath))) {
            for (int i = 1; i <= 5; i++) {
                dos.writeInt(i);
            }
        } catch (IOException e) {
            System.out.println("Error writing primitives: " + e.getMessage());
        }

        // Reading primitives back safely
        try (DataInputStream dis = new DataInputStream(new FileInputStream(filepath))) {
            System.out.println("--- Reading Binary Integers ---");
            while (dis.available() > 0) {
                System.out.println(dis.readInt());
            }
        } catch (IOException e) {
            System.out.println("Error reading primitives: " + e.getMessage());
        }
    }
}