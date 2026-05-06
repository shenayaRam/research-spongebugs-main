package com.sorald;
public class UserTokens {
  public final String accessToken;
  public final String refreshToken;

  public UserTokens(String accessToken, String refreshToken) {
    this.accessToken = accessToken;
    this.refreshToken = refreshToken;
  }
}

