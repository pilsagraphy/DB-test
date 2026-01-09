package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ResourceBundle;
import java.util.logging.Logger;

public class DBUtil {
  
  // 로그 기록용
  private static final Logger log = Logger.getLogger(DBUtil.class.getName());
  // 데이터베이스 정보가 포함된 ResourceBundle 객체
  private static ResourceBundle bundle;
  
  static {
    // DB 연결 정보를 dbinfo.properties에서 읽어옴
    bundle = ResourceBundle.getBundle("util/dbinfo");
    
    try {
      Class.forName(bundle.getString("driver"));
    } catch (ClassNotFoundException e) {
      log.info("드라이버 로딩 실패");
      e.printStackTrace();
    }
  }
  
  // 데이터베이스 연결 객체를 return
  public static Connection getConnection() {
    try {
      // DB 로그인 정보를 dbinfo.properties에서 읽어옴
      return DriverManager.getConnection(
          bundle.getString("url"),
          bundle.getString("user"),
          bundle.getString("password"));
    } catch (SQLException e) {
      log.info("DB 연결 실패");
      e.printStackTrace();
      return null;
    }
  }
}
