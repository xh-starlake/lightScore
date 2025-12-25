package org.nick.lightscore.Utils;

import org.bukkit.configuration.file.FileConfiguration;
import org.nick.lightscore.LightScore;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import org.nick.lightscore.LightScore;
public class DBUtils {
    static Connection conn=null;
    public static Connection CreateConnection(FileConfiguration config)  {
        String host=config.getString("mysql.host");
        String passwd=config.getString("mysql.auth-data.password");
        String username=config.getString("mysql.auth-data.username");
        String database=config.getString("mysql.auth-data.database");
        String port=config.getString("mysql.auth-data.port");
        String url="jdbc:mysql://"+host+":"+port+"/"+database+"?useUnicode=true&characterEncoding=utf8&serverTimezone=GMT%2B8&useSSL=false";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn =DriverManager.getConnection(url,username,passwd);
            LightScore.instance.getLogger().info("LightScore 成功加载数据库！链接ip为:"+host+"的数据库:"+database+"成功！");
            return conn;
        } catch (ClassNotFoundException e) {
            LightScore.instance.getLogger().info("LightScore 加载数据库失败！链接ip为:"+host+"的数据库:"+database+"失败！");
            e.printStackTrace();
            return conn;
        } catch (SQLException e) {
            LightScore.instance.getLogger().info("LightScore 加载数据库失败！链接ip为:"+host+"的数据库:"+database+"失败！");
            e.printStackTrace();
            return conn;
        }
    }
    public static void CloseConnection(){
        try {
            conn.close();
            LightScore.instance.getLogger().info("LightScore 已断开链接！");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}
