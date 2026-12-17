package gym.koneksi;

/**
 * Menyimpan informasi user & role yang sedang login pada sesi aktif.
 */
public class SessionUser {
    private static String nama = "Admin";
    private static String role = "Admin";

    public static void set(String namaUser, String userRole) {
        nama = (namaUser != null && !namaUser.isEmpty()) ? namaUser : "Admin";
        role = (userRole != null && !userRole.isEmpty()) ? userRole : "Admin";
    }

    public static String getNama() { return nama; }
    public static String getRole() { return role; }
    public static boolean isAdmin() { return "Admin".equalsIgnoreCase(role); }
}
