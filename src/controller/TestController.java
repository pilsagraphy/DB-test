package controller;

import dto.T1Dto;
import service.TestService;

import java.util.ArrayList;

public class TestController {
  
  // 의존성 주입
  private final TestService service = TestService.getInstance();
  
  // 싱글톤 패턴 사용
  private static TestController instance;
  private TestController() {}
  public static TestController getInstance() {
    if (instance == null) instance = new TestController();
    return instance;
  }
  
  public void findAllStudent() {
    ArrayList<T1Dto> resultList = service.findAllStudent();
    
    // 헤더 출력
    String formatString = "%15s%15s%15s%15s";
    System.out.printf(
        (formatString) + "%n",
        "ID","NAME","PHONE","HO"
    );
    // 바디 출력
    for (T1Dto student : resultList) {
      System.out.println(student);
    }
  }
  
}
