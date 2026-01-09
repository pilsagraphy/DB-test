package mapper;

import dto.T1Dto;
import util.DBUtil;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Objects;
import java.util.logging.Logger;

public class TestMapepr {
  
  // 싱글톤 패턴 사용
  private static TestMapepr instance;
  private TestMapepr() {}
  public static TestMapepr getInstance() {
    if (instance == null) instance = new TestMapepr();
    return instance;
  }
  
  // 로그 기록용
  private static final Logger log = Logger.getLogger(TestMapepr.class.getName());
  // DB 연결을 위한 객체
  private Connection conn;  // 통로 (java와 DB를 연결하는)
  private PreparedStatement ps;  // 통행세
  // (자바가 통로를 통해서 DB를 갔다가, 다시 통로를 통해서 자바로 돌아오는데)
  // (애초에 통로로 갈때 DB한테 뭘 원하는지 가지고 가야 결과가 나오겠죠?)
  // (그 뭘 원하는지를 정리한게 SQL문입니다. -> 이게 ps입니다)
  private ResultSet rs;  // 결과값
  
  // DB 연결 종료 후 자원 회수 메소드
  private void disConnect() {
    if (rs != null) try {rs.close();} catch (SQLException ignored) {}
    if (ps != null) try {ps.close();} catch (SQLException ignored) {}
    if (conn != null) try {conn.close();} catch (SQLException ignored) {}
  }
  
  // 2000년 이후 고용된 종업원들의 역대 최대 급여
  public ArrayList<T1Dto> findAllStudent() {
    ArrayList<T1Dto> resultList = new ArrayList<>();
    String sql = "SELECT * FROM T1;";
    
    try {
      // DB 연결 (이건 첫번째 레슨. 통로를 만든다)
      conn = DBUtil.getConnection();
      // SQL 문 실행 (통행세 가지고 통로를 지나가야함)
      ps = Objects.requireNonNull(conn).prepareStatement(sql);
      // TODO : 다음 코드를 반드시 공부할 것 : ps.setDate(1, Date.valueOf(startDate));
      // 실행 결과 수집
      rs = ps.executeQuery();
      
      while (rs.next()) {
        // 행별로 객체 매핑 후 List에 저장
        T1Dto student = new T1Dto();
        student.setTID(rs.getString("T_ID"));
        student.setTName(rs.getString("T_NAME"));
        student.setTPHONE(rs.getString("T_HO"));
        student.setTPHONE(rs.getString("T_PHONE"));
        resultList.add(student);
      }
    } catch (SQLException e) {
      log.info("SQL 실행 실패");
      throw new RuntimeException(e);
    } finally {
      disConnect();
    }
    
    // 조회 결과 리턴
    return resultList;
  }
  
}
