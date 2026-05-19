package model;

import utils.DataConnectionConfigure;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserDao {

    //findAll
    public List<User> findAll(){
        String sql = "SELECT * FROM users";
        List<User> users = new ArrayList<>();
        try(Connection connection = DataConnectionConfigure.getConnection()){
            Statement statement = connection.createStatement();
            boolean isExecuted = statement.execute(sql);
            ResultSet resultSet = statement.getResultSet();
            while (resultSet.next()){;
                int id = resultSet.getInt("id");
                String uuid = resultSet.getString("uuid");
                String userName = resultSet.getString("user_name");
                String email  =resultSet.getString("email");
                String password = resultSet.getString("password");
                String profile  = resultSet.getString("profile");
                User user = new User(id,uuid,userName,email,password,profile);
                users.add(user);
            }
        }catch (Exception exception){
            System.out.println("Connection failed");
        }
        return users;
    }

    //remove
    public int remove(User user){
        String sql = "DELETE FROM users WHERE uuid=?";
        try(Connection connection = DataConnectionConfigure.getConnection()){
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, user.getUuid());

            int rowAffected = ps.executeUpdate();

            if(rowAffected <= 0){
                throw new RuntimeException("Failed to delete user with uuid: " + user.getUuid());
            }

        }catch (Exception exception){
            System.out.println("Error deleting user: " + exception.getMessage());
        }
        return 1;
    }

    //searchName
    public List<User> searchByName(String name){
        String sql = "SELECT * FROM users WHERE user_name ILIKE ?";
        List<User> users = new ArrayList<>();

        try(Connection connection = DataConnectionConfigure.getConnection()){
            PreparedStatement ps = connection.prepareStatement(sql);

            ps.setString(1, "%" + name + "%");

            ResultSet rs = ps.executeQuery();

            while (rs.next()){
                int id = rs.getInt("id");
                String uuid = rs.getString("uuid");
                String userName = rs.getString("user_name");
                String email  = rs.getString("email");
                String password = rs.getString("password");
                String profile  = rs.getString("profile");

                User user = new User(id, uuid, userName, email, password, profile);
                users.add(user);
            }

        }catch (Exception exception){
            System.out.println("Error searching user by name: " + exception.getMessage());
        }

        return users;
    }

    //update
    public User update(User uu){
        String sql  = """
                UPDATE users 
                SET user_name = ?, email = ?, password = ?, profile = ?
                WHERE uuid = ?
                """;

        try(Connection connection = DataConnectionConfigure.getConnection()){
            PreparedStatement ps = connection.prepareStatement(sql);

            ps.setString(1, uu.getName());
            ps.setString(2, uu.getEmail());
            ps.setString(3, uu.getPassword());
            ps.setString(4, uu.getProfile());
            ps.setString(5, uu.getUuid());

            int rowAffected = ps.executeUpdate();

            if(rowAffected <= 0){
                throw new RuntimeException("User not found with uuid: " + uu.getUuid());
            }
            return uu;


        }catch (Exception exception){
            System.out.println("Error during update user: " + exception.getMessage());
        }
        return null;
    }

    //insert
    public User save(User user){
        String sql = """
                INSERT  INTO users(uuid, user_name, email, password, profile)
                VALUES (?,?,?,?,?)
                """;
        try(Connection connection = DataConnectionConfigure.getConnection()){
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1,user.getUuid());
            preparedStatement.setString(2,user.getName());
            preparedStatement.setString(3,user.getEmail());
            preparedStatement.setString(4,user.getPassword());
            preparedStatement.setString(5,user.getProfile());
            int rowAffected = preparedStatement.executeUpdate();
            if(rowAffected<=0){
                throw new RuntimeException("Failed to insert new data into table users");
            }
            return user;
        }catch (Exception exception){
            System.out.println("Error during insert new user");
        }
        return null;
    }
}
