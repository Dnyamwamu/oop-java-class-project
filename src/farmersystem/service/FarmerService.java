package farmersystem.service;

import farmersystem.db.DBUtil;
import farmersystem.model.Farmer;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * FarmerService: add, list, find, update, delete
 */
public class FarmerService {

    public FarmerService() {
        DBUtil.initDatabase();
    }

    public boolean addFarmer(Farmer f) {
        String sql = "INSERT INTO farmers(" +
                "name,national_id,phone,farming_types,acreage,gender,value_chain,education,household_size,experience_years,dob,photo_path,registered_by,date_registered) " +
                "VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, f.getName());
            ps.setString(2, f.getNationalId());
            ps.setString(3, f.getPhone());
            ps.setString(4, f.getFarmingTypes());
            ps.setDouble(5, f.getAcreage());
            ps.setString(6, f.getGender());
            ps.setString(7, f.getValueChain());
            ps.setString(8, f.getEducation());
            ps.setInt(9, f.getHouseholdSize());
            ps.setInt(10, f.getExperienceYears());
            ps.setString(11, f.getDob());
            ps.setString(12, f.getPhotoPath());
            ps.setString(13, f.getRegisteredBy());
            ps.setString(14, f.getDateRegistered());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            // possible duplicate national_id
            return false;
        }
    }

    public List<Farmer> listAll() {
        List<Farmer> list = new ArrayList<>();
        String sql = "SELECT * FROM farmers ORDER BY id DESC";
        try (Connection conn = DBUtil.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Farmer f = mapRow(rs);
                list.add(f);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<Farmer> listByUser(String username) {
        List<Farmer> list = new ArrayList<>();
        String sql = "SELECT * FROM farmers WHERE registered_by = ? ORDER BY id DESC";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(mapRow(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public Farmer findByNationalId(String nationalId) {
        String sql = "SELECT * FROM farmers WHERE national_id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nationalId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapRow(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean updateFarmer(Farmer f) {
        String sql = "UPDATE farmers SET name=?, phone=?, farming_types=?, acreage=?, gender=?, value_chain=?, education=?, household_size=?, experience_years=?, dob=?, photo_path=? WHERE national_id=?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, f.getName());
            ps.setString(2, f.getPhone());
            ps.setString(3, f.getFarmingTypes());
            ps.setDouble(4, f.getAcreage());
            ps.setString(5, f.getGender());
            ps.setString(6, f.getValueChain());
            ps.setString(7, f.getEducation());
            ps.setInt(8, f.getHouseholdSize());
            ps.setInt(9, f.getExperienceYears());
            ps.setString(10, f.getDob());
            ps.setString(11, f.getPhotoPath());
            ps.setString(12, f.getNationalId());
            int updated = ps.executeUpdate();
            return updated > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean deleteFarmer(String nationalId) {
        String sql = "DELETE FROM farmers WHERE national_id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nationalId);
            int affected = ps.executeUpdate();
            return affected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    private Farmer mapRow(ResultSet rs) throws SQLException {
        Farmer f = new Farmer();
        f.setId(rs.getInt("id"));
        f.setName(rs.getString("name"));
        f.setNationalId(rs.getString("national_id"));
        f.setPhone(rs.getString("phone"));
        f.setFarmingTypes(rs.getString("farming_types"));
        f.setAcreage(rs.getDouble("acreage"));
        f.setGender(rs.getString("gender"));
        f.setValueChain(rs.getString("value_chain"));
        f.setEducation(rs.getString("education"));
        f.setHouseholdSize(rs.getInt("household_size"));
        f.setExperienceYears(rs.getInt("experience_years"));
        f.setDob(rs.getString("dob"));
        f.setPhotoPath(rs.getString("photo_path"));
        f.setRegisteredBy(rs.getString("registered_by"));
        f.setDateRegistered(rs.getString("date_registered"));
        return f;
    }
}