import ch.aplu.robotsim.*;

public class Square {
  public Square() {
    TurtleRobot robot = new TurtleRobot();
    int i = 0;
    while (i < 4) {
      robot.forward(50);
      robot.left(90);
      i++;
    }
    robot.exit();
  }

  public static void main(String[] args) {
    new Square();
  }
}