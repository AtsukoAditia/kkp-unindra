package gym.koneksi;

import java.net.URLDecoder;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Menjalankan operasi CRUD & login langsung ke database lokal via JDBC
 * dengan format respons JSON yang sama dengan ApiClient.
 */
public class LocalDbRouter {

    private static class TableSpec {
        final String table;
        final String pk;
        final String[] columns;
        final String orderBy;

        TableSpec(String table, String pk, String orderBy, String... columns) {
            this.table = table;
            this.pk = pk;
            this.orderBy = orderBy;
            this.columns = columns;
        }
    }

    private static final Map<String, TableSpec> TABLES = new LinkedHashMap<>();
    static {
        TABLES.put("member", new TableSpec("member", "id_member", "id_member",
                "id_member", "nama", "jenis_kelamin", "tempat_lahir", "tanggal_lahir", "alamat", "no_hp", "email", "tanggal_daftar"));
        TABLES.put("trainer", new TableSpec("personal_trainer", "id_trainer", "id_trainer",
                "id_trainer", "nama", "spesialisasi", "no_hp", "email", "status"));
        TABLES.put("paket", new TableSpec("paket_membership", "id_paket", "id_paket",
                "id_paket", "nama_paket", "durasi_bulan", "harga", "fasilitas"));
        TABLES.put("kelas", new TableSpec("kelas", "id_kelas", "id_kelas",
                "id_kelas", "nama_kelas", "deskripsi", "kapasitas"));
        TABLES.put("pendaftaran", new TableSpec("pendaftaran_membership", "id_pendaftaran", "id_pendaftaran",
                "id_pendaftaran", "id_member", "id_paket", "tanggal_daftar", "tanggal_expired", "status"));
        TABLES.put("jadwal", new TableSpec("jadwal_kelas", "id_jadwal", "id_jadwal",
                "id_jadwal", "id_member", "id_kelas", "id_trainer", "hari", "jam", "tanggal"));
        TABLES.put("billing", new TableSpec("billing", "id_billing", "id_billing",
                "id_billing", "id_member", "id_paket", "id_trainer", "tanggal_bayar", "jumlah_bayar", "metode_bayar", "status_bayar"));
        TABLES.put("karyawan", new TableSpec("karyawan", "id_karyawan", "id_karyawan",
                "id_karyawan", "nama", "jabatan", "no_hp", "email", "status"));
        TABLES.put("presensi_karyawan", new TableSpec("presensi_karyawan", "id_presensi", "tanggal DESC, id_presensi",
                "id_presensi", "id_karyawan", "tanggal", "jam_masuk", "jam_keluar", "status_kehadiran", "keterangan"));
        TABLES.put("presensi_pelanggan", new TableSpec("presensi_pelanggan", "id_presensi", "tanggal DESC, id_presensi",
                "id_presensi", "id_member", "id_kelas", "tanggal", "jam_checkin", "jam_checkout", "status_kehadiran", "keterangan"));
        TABLES.put("admin", new TableSpec("admin", "id_admin", "id_admin",
                "id_admin", "nama", "username", "password", "role"));
        TABLES.put("progres", new TableSpec("progres_member", "id_progres", "tanggal DESC, id_progres",
                "id_progres", "id_member", "tanggal", "berat_badan", "tinggi_badan", "bmi", "lemak_tubuh", "catatan"));
        TABLES.put("sesi_pt", new TableSpec("sesi_pt", "id_sesi", "tanggal DESC, id_sesi",
                "id_sesi", "id_member", "id_trainer", "tanggal", "jam", "jumlah_sesi", "sisa_sesi", "status", "catatan"));
        TABLES.put("produk", new TableSpec("produk", "id_produk", "id_produk",
                "id_produk", "nama_produk", "kategori", "harga", "stok"));
        TABLES.put("penjualan", new TableSpec("penjualan_produk", "id_penjualan", "tanggal DESC, id_penjualan",
                "id_penjualan", "id_member", "id_produk", "tanggal", "qty", "total_harga", "metode_bayar"));
        TABLES.put("pengeluaran", new TableSpec("pengeluaran", "id_pengeluaran", "tanggal DESC, id_pengeluaran",
                "id_pengeluaran", "tanggal", "kategori", "deskripsi", "jumlah"));
        TABLES.put("alat", new TableSpec("alat_gym", "id_alat", "id_alat",
                "id_alat", "nama_alat", "kategori", "kondisi", "tanggal_beli", "catatan"));
        TABLES.put("maintenance", new TableSpec("maintenance_alat", "id_maintenance", "tanggal DESC, id_maintenance",
                "id_maintenance", "id_alat", "tanggal", "tindakan", "biaya", "teknisi", "status"));
    }

    public static ApiClient.ApiResponse handle(String method, String path, String body) {
        String clean = path.startsWith("/") ? path.substring(1) : path;
        String[] parts = clean.split("/", 2);
        String resource = parts[0];
        String id = parts.length > 1 ? decode(parts[1]) : null;

        if ("ping".equals(resource) && "GET".equals(method)) {
            return new ApiClient.ApiResponse(200, "{\"status\":\"ok\",\"mode\":\"local\"}");
        }

        if ("login".equals(resource) && "POST".equals(method)) {
            return handleLogin(body);
        }

        TableSpec spec = TABLES.get(resource);
        if (spec == null) {
            return new ApiClient.ApiResponse(404, "{\"error\":\"not_found\"}");
        }

        try (Connection conn = KoneksiDatabase.getKoneksi()) {
            if (conn == null) {
                return new ApiClient.ApiResponse(500, "{\"error\":\"db_connection_failed\"}");
            }
            switch (method) {
                case "GET":
                    return id == null ? handleList(conn, spec) : handleDetail(conn, spec, id);
                case "POST":
                    return handleInsert(conn, spec, ApiClient.parseObject(body));
                case "PUT":
                    if (id == null) return new ApiClient.ApiResponse(400, "{\"error\":\"missing_id\"}");
                    return handleUpdate(conn, spec, id, ApiClient.parseObject(body));
                case "DELETE":
                    if (id == null) return new ApiClient.ApiResponse(400, "{\"error\":\"missing_id\"}");
                    return handleDelete(conn, spec, id);
                default:
                    return new ApiClient.ApiResponse(405, "{\"error\":\"method_not_allowed\"}");
            }
        } catch (SQLException e) {
            return new ApiClient.ApiResponse(500, "{\"error\":\"" + escapeJson(e.getMessage()) + "\"}");
        }
    }

    private static ApiClient.ApiResponse handleLogin(String body) {
        Map<String, String> req = ApiClient.parseObject(body);
        String username = req.getOrDefault("username", "");
        String password = req.getOrDefault("password", "");
        if (username.isEmpty() || password.isEmpty()) {
            return new ApiClient.ApiResponse(400, "{\"error\":\"username_password_required\"}");
        }
        try (Connection conn = KoneksiDatabase.getKoneksi()) {
            if (conn == null) return new ApiClient.ApiResponse(500, "{\"error\":\"db_connection_failed\"}");
            try (PreparedStatement ps = conn.prepareStatement(
                    "SELECT id_admin, nama, username, role FROM admin WHERE username = ? AND password = ? LIMIT 1")) {
                ps.setString(1, username);
                ps.setString(2, password);
                try (ResultSet rs = ps.executeQuery()) {
                    if (!rs.next()) {
                        return new ApiClient.ApiResponse(401, "{\"error\":\"invalid_credentials\"}");
                    }
                    Map<String, Object> admin = new LinkedHashMap<>();
                    admin.put("id_admin", rs.getString("id_admin"));
                    admin.put("nama", rs.getString("nama"));
                    admin.put("username", rs.getString("username"));
                    admin.put("role", rs.getString("role"));
                    return new ApiClient.ApiResponse(200, "{\"success\":true,\"admin\":" + ApiClient.buildJson(admin) + "}");
                }
            }
        } catch (SQLException e) {
            return new ApiClient.ApiResponse(500, "{\"error\":\"" + escapeJson(e.getMessage()) + "\"}");
        }
    }

    private static ApiClient.ApiResponse handleList(Connection conn, TableSpec spec) throws SQLException {
        String sql = "SELECT " + String.join(", ", spec.columns) + " FROM " + spec.table + " ORDER BY " + spec.orderBy;
        List<String> items = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                items.add(ApiClient.buildJson(rowToMap(rs)));
            }
        }
        return new ApiClient.ApiResponse(200, "{\"data\":[" + String.join(",", items) + "]}");
    }

    private static ApiClient.ApiResponse handleDetail(Connection conn, TableSpec spec, String id) throws SQLException {
        String sql = "SELECT " + String.join(", ", spec.columns) + " FROM " + spec.table + " WHERE " + spec.pk + " = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) return new ApiClient.ApiResponse(404, "{\"error\":\"not_found\"}");
                return new ApiClient.ApiResponse(200, ApiClient.buildJson(rowToMap(rs)));
            }
        }
    }

    private static ApiClient.ApiResponse handleInsert(Connection conn, TableSpec spec, Map<String, String> data) throws SQLException {
        StringBuilder placeholders = new StringBuilder();
        for (int i = 0; i < spec.columns.length; i++) {
            if (i > 0) placeholders.append(", ");
            placeholders.append("?");
        }
        String sql = "INSERT INTO " + spec.table + " (" + String.join(", ", spec.columns) + ") VALUES (" + placeholders + ")";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            for (int i = 0; i < spec.columns.length; i++) {
                setParam(ps, i + 1, spec.columns[i], data.get(spec.columns[i]));
            }
            ps.executeUpdate();
        }
        if ("penjualan_produk".equals(spec.table)) {
            int qty = 0;
            try { qty = Integer.parseInt(data.getOrDefault("qty", "0").trim()); } catch (NumberFormatException ignored) {}
            if (qty > 0) {
                try (PreparedStatement ps = conn.prepareStatement("UPDATE produk SET stok = GREATEST(0, stok - ?) WHERE id_produk = ?")) {
                    ps.setInt(1, qty);
                    ps.setString(2, data.get("id_produk"));
                    ps.executeUpdate();
                }
            }
        }
        return new ApiClient.ApiResponse(201, "{\"success\":true}");
    }

    private static ApiClient.ApiResponse handleUpdate(Connection conn, TableSpec spec, String id, Map<String, String> data) throws SQLException {
        List<String> sets = new ArrayList<>();
        List<String> cols = new ArrayList<>();
        for (String c : spec.columns) {
            if (!c.equals(spec.pk)) {
                sets.add(c + " = ?");
                cols.add(c);
            }
        }
        String sql = "UPDATE " + spec.table + " SET " + String.join(", ", sets) + " WHERE " + spec.pk + " = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            for (int i = 0; i < cols.size(); i++) {
                setParam(ps, i + 1, cols.get(i), data.get(cols.get(i)));
            }
            ps.setString(cols.size() + 1, id);
            ps.executeUpdate();
        }
        return new ApiClient.ApiResponse(200, "{\"success\":true}");
    }

    private static ApiClient.ApiResponse handleDelete(Connection conn, TableSpec spec, String id) throws SQLException {
        String sql = "DELETE FROM " + spec.table + " WHERE " + spec.pk + " = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, id);
            ps.executeUpdate();
        }
        return new ApiClient.ApiResponse(200, "{\"success\":true}");
    }

    private static void setParam(PreparedStatement ps, int idx, String col, String val) throws SQLException {
        if (val == null || val.isEmpty()) {
            if ("id_trainer".equals(col) || "id_kelas".equals(col) || "keterangan".equals(col)
                    || "id_member".equals(col) || "catatan".equals(col)) {
                ps.setNull(idx, Types.VARCHAR);
                return;
            }
        }
        if ("durasi_bulan".equals(col) || "harga".equals(col) || "kapasitas".equals(col) || "jumlah_bayar".equals(col)
                || "jumlah_sesi".equals(col) || "sisa_sesi".equals(col) || "stok".equals(col)
                || "qty".equals(col) || "total_harga".equals(col) || "jumlah".equals(col) || "biaya".equals(col)) {
            int num = 0;
            try { num = Integer.parseInt(val == null ? "0" : val.trim()); } catch (NumberFormatException ignored) {}
            ps.setInt(idx, num);
        } else if ("berat_badan".equals(col) || "tinggi_badan".equals(col) || "bmi".equals(col) || "lemak_tubuh".equals(col)) {
            double num = 0.0;
            try { num = Double.parseDouble(val == null ? "0" : val.trim()); } catch (NumberFormatException ignored) {}
            ps.setDouble(idx, num);
        } else {
            ps.setString(idx, val == null ? "" : val);
        }
    }

    private static Map<String, Object> rowToMap(ResultSet rs) throws SQLException {
        Map<String, Object> m = new LinkedHashMap<>();
        ResultSetMetaData meta = rs.getMetaData();
        for (int i = 1; i <= meta.getColumnCount(); i++) {
            m.put(meta.getColumnLabel(i), rs.getString(i));
        }
        return m;
    }

    private static String decode(String s) {
        try { return URLDecoder.decode(s, "UTF-8"); }
        catch (Exception e) { return s; }
    }

    private static String escapeJson(String s) {
        if (s == null) return "";
        return s.replace("\\", "\\\\").replace("\"", "\\\"");
    }
}
