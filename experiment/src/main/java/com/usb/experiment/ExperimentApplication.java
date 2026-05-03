package com.usb.experiment;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;

import javax.net.ssl.*;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.security.cert.X509Certificate;

@SpringBootApplication
public class ExperimentApplication {

	public static void main(String[] args) {
		// Bypass SSL revocation checks
		System.setProperty("com.sun.net.ssl.checkRevocation", "false");
		SpringApplication.run(ExperimentApplication.class, args);
	}

	@Bean
	public RestTemplate restTemplate() {
		return new RestTemplate(new SimpleClientHttpRequestFactory() {
			@Override
			protected void prepareConnection(HttpURLConnection connection, String httpMethod) throws IOException {
				if (connection instanceof HttpsURLConnection httpsConnection) {
					try {
						SSLContext sc = SSLContext.getInstance("TLS");
						sc.init(null, new TrustManager[]{new X509TrustManager() {
							public X509Certificate[] getAcceptedIssuers() { return null; }
							public void checkClientTrusted(X509Certificate[] c, String a) {}
							public void checkServerTrusted(X509Certificate[] c, String a) {}
						}}, new java.security.SecureRandom());

						httpsConnection.setSSLSocketFactory(sc.getSocketFactory());
						httpsConnection.setHostnameVerifier((h, s) -> true);
					} catch (Exception e) {
						e.printStackTrace();
					}
				}
				super.prepareConnection(connection, httpMethod);
			}
		});
	}
}