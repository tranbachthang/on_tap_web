//package murach.data;
//
//import java.util.ArrayList;
//import java.util.List;
//import murach.business.User;
//        
//public class UserDB {
//    // Danh sách lưu trữ users (thay thế database tạm thời)
//    private static List<User> users = new ArrayList<>();
//    
//    // Method để insert user vào database
//    public static void insert(User user) {
//        if (user != null) {
//            users.add(user);
//            System.out.println("User added: " + user.toString());
//        }
//    }
//    
//    // Method để lấy tất cả users
//    public static List<User> selectAll() {
//        return new ArrayList<>(users);
//    }
//    
//    // Method để tìm user theo email
//    public static User selectByEmail(String email) {
//        for (User user : users) {
//            if (user.getEmail().equals(email)) {
//                return user;
//            }
//        }
//        return null;
//    }
//    
//    // Method để xóa user
//    public static boolean delete(String email) {
//        return users.removeIf(user -> user.getEmail().equals(email));
//    }
//}