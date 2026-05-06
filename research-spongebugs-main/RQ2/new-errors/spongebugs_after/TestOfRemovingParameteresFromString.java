package com.sorald;


import java.net.URI;
import java.net.URISyntaxException;

public class TestOfRemovingParameteresFromString {

    private static final String RESULT = "Result=";

  private final static int NUMBER_OF_ITERATIONS = 1000000;
  private final static String TEST_URL_SRTRING = "http://www.xyz/path1/path2/path3?param1=value1&param2=value2";

  private static String getUrlWithoutParameters(String url) throws URISyntaxException {
    URI uri = new URI(url);
    return new URI(uri.getScheme(), uri.getAuthority(), uri.getPath(), null, uri.getFragment()).toString();
  }

  public static void main(String[] args) throws URISyntaxException {
    long startTime = System.currentTimeMillis();
    for (int i = 0; i < NUMBER_OF_ITERATIONS; i++) {
      String result = TEST_URL_SRTRING.split("\\?")[0];
    }
    System.out.println(RESULT + (System.currentTimeMillis() - startTime));
    startTime = System.currentTimeMillis();
    for (int i = 0; i < NUMBER_OF_ITERATIONS; i++) {
      String result = TEST_URL_SRTRING.substring(0, TEST_URL_SRTRING.indexOf("?"));
    }
    System.out.println(RESULT + (System.currentTimeMillis() - startTime));
    startTime = System.currentTimeMillis();
    for (int i = 0; i < NUMBER_OF_ITERATIONS; i++) {
      String result = TEST_URL_SRTRING.substring(0, TEST_URL_SRTRING.indexOf('?'));
    }
    System.out.println(RESULT + (System.currentTimeMillis() - startTime));
    startTime = System.currentTimeMillis();
    for (int i = 0; i < NUMBER_OF_ITERATIONS; i++) {
      String result = TEST_URL_SRTRING.substring(0, TEST_URL_SRTRING.lastIndexOf('?'));
    }       
    System.out.println(RESULT + (System.currentTimeMillis() - startTime));
    startTime = System.currentTimeMillis();
    for (int i = 0; i < NUMBER_OF_ITERATIONS; i++) {
      String result = TEST_URL_SRTRING.replaceFirst("\\?.*$", "");
    }
    System.out.println(RESULT + (System.currentTimeMillis() - startTime));
    startTime = System.currentTimeMillis();
    for (int i = 0; i < NUMBER_OF_ITERATIONS; i++) {
      String result = getUrlWithoutParameters(TEST_URL_SRTRING);
    }
    System.out.println(RESULT + (System.currentTimeMillis() - startTime));

  }
}

