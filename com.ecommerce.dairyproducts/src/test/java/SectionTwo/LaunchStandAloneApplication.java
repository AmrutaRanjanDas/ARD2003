package SectionTwo;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

public class LaunchStandAloneApplication {

	public static void main(String[] args) throws AWTException, InterruptedException {
		String application = "chrome";
		Robot  r = new Robot();
		char[] app = application.toCharArray();
		r.keyPress(KeyEvent.VK_WINDOWS);
		r.keyRelease(KeyEvent.VK_WINDOWS);
		Thread.sleep(2000);
		for (char c:app) {
			int keyCode = KeyEvent.getExtendedKeyCodeForChar(c);
			r.keyPress(keyCode);
			r.keyRelease(keyCode);
			Thread.sleep(2000);
		}
		r.keyPress(KeyEvent.VK_ENTER);
		r.keyRelease(KeyEvent.VK_ENTER);
	}

}
