package hooks;

import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import com.microsoft.playwright.*;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Hooks {

	Playwright playwright;
	Browser browser;
	BrowserContext context;
	private Page page;

	@Before
	public void setUp() {
		// initialize Playwright and launch a browser for tests
		playwright = Playwright.create();
		// use headless mode by default; change to false for visible browser during debugging
		browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(true));
		context = browser.newContext();
		page = context.newPage();
	}

	@After
	public void tearDown(Scenario scenario) throws Exception {
		// take a screenshot for every scenario (pass or fail)
		if (page != null) {
			// prepare screenshots directory
			Path screenshotsDir = Paths.get("target", "screenshots");
			if (!Files.exists(screenshotsDir)) {
				Files.createDirectories(screenshotsDir);
			}

			// sanitize scenario name
			String rawName = scenario.getName();
			String sanitized = rawName.replaceAll("[^a-zA-Z0-9-_. ]", "").replaceAll("\\s+", "_");

			String status = scenario.isFailed() ? "FAILED" : "PASSED";
			String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
			String fileName = String.format("%s_%s_%s.png", sanitized, timestamp, status);
			Path out = screenshotsDir.resolve(fileName);

			// write screenshot to file
			page.screenshot(new Page.ScreenshotOptions().setPath(out));
		}

		// close resources in reverse order of creation
		if (page != null) page.close();
		if (context != null) context.close();
		if (browser != null) browser.close();
		if (playwright != null) playwright.close();
	}

	public Page getPage() {
		return page;
	}
}
