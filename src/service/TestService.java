package service;

import dto.T1Dto;
import mapper.TestMapepr;

import java.util.ArrayList;

public class TestService {
  
  // 매퍼 의존성 주입
  private final TestMapepr mapper = TestMapepr.getInstance();
  
  // 싱글톤 패턴 사용
  private static TestService instance;
  private TestService() {}
  public static TestService getInstance() {
    if (instance == null) instance = new TestService();
    return instance;
  }
  
  public ArrayList<T1Dto> findAllStudent() {
    return mapper.findAllStudent();
  }
  
}
