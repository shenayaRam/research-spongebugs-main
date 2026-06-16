package com.sorald;
public class C85394{
public enum CountryCode {
  AD("Andorra", "AND", "Europe", "South West Europe"),
  AE("United Arab Emirates", "ARE", "Asia", "South West Asia"),
  AF("Afghanistan", "AFG", "Asia", "South Asia");
  // and so one till Z

  // attributes defined
  private final String label;
  private final String isoCode3;
  private final String continent;
  private final String region;

  // countructor defined
  private CountryCode(String label, String isoCode3, String continent, String region) {
    this.label = label;
    this.isoCode3 = isoCode3;
    this.continent = continent;
    this.region = region;
  } // END CountryCode
  // ADDED THIS 
  public String getLabel() {
    return this.label;
  }// END ADDED THIS :)
} // END enum CountryCode

}
