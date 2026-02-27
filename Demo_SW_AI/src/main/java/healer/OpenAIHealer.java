package healer;

import org.json.JSONArray;
import org.json.JSONObject;
import org.openqa.selenium.By;

import com.qa.util.XPathUtils;

import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

import java.util.concurrent.TimeUnit;

public class OpenAIHealer {

	private static final String OPENROUTER_URL = "https://openrouter.ai/api/v1/chat/completions";
	private final OkHttpClient client;
	private final String apiKey;

	public OpenAIHealer(String apiKey) {
		this.apiKey = apiKey;
		this.client = new OkHttpClient.Builder().connectTimeout(60, TimeUnit.SECONDS).readTimeout(60, TimeUnit.SECONDS)
				.build();
	}

	public By heal(String brokenXpath, String pageSource) {
		try {
			String dom = pageSource.substring(0, Math.min(pageSource.length(), 12000));

			JSONObject body = new JSONObject();
			body.put("model", "meta-llama/llama-3.3-70b-instruct:free");
			body.put("temperature", 0);

			JSONArray messages = new JSONArray();
			messages.put(new JSONObject().put("role", "system").put("content",
					"You are a senior Selenium automation expert. Return ONLY a valid XPath. No explanation."));
			messages.put(new JSONObject().put("role", "user").put("content", buildPrompt(brokenXpath, dom)));
			body.put("messages", messages);

			Request request = new Request.Builder().url(OPENROUTER_URL).addHeader("Authorization", "Bearer " + apiKey)
					.addHeader("Content-Type", "application/json")
					// Optional but recommended by OpenRouter:
					// .addHeader("HTTP-Referer", "https://your-app.example")
					// .addHeader("X-Title", "Self-Healing Selenium")
					.post(RequestBody.create(body.toString(), MediaType.parse("application/json"))).build();

			try (Response response = client.newCall(request).execute()) {
				if (!response.isSuccessful()) {
					throw new RuntimeException("OpenRouter error: " + response.code() + " " + response.message());
				}
				String responseBody = response.body() != null ? response.body().string() : "";
				JSONObject root = new JSONObject(responseBody);
				String raw = root.getJSONArray("choices").getJSONObject(0).getJSONObject("message")
						.getString("content");

				String xpath = XPathUtils.sanitizeXPath(raw);
				System.out.println("🤖 Healed XPath: " + xpath);
				return By.xpath(xpath);
			}
		} catch (Exception e) {
			throw new RuntimeException("AI healing failed", e);
		}
	}

	private String buildPrompt(String brokenXpath, String dom) {
		return new StringBuilder().append("Broken XPath:\n").append(brokenXpath)
				.append("\n\nHTML Page Source (trimmed):\n").append(dom).append("\n\nTask:\n")
				.append("- Identify the intended element.\n").append("- Generate the most stable XPath.\n")
				.append("- Return ONLY the XPath (no backticks, no commentary).\n").toString();
	}
}