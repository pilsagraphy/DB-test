import controller.TestController;

public class AppMain {
  
  private static final TestController controller = TestController.getInstance();
  
  public static void main(String[] args) {
    controller.findAllStudent();
  }
  
}
