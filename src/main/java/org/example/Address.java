package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Stores a street address and validates its Canadian postal code.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class Address {
    private int streetNo;
    private String street;
    private String city;
    private Province province;
    private String postalCode;
    public enum Province {
        AB,
        BC,
        MB,
        NB,
        NL,
        NS,
        ON,
        PE,
        QC,
        SK
    }

    /**
     * Creates an address when the postal code is valid
     * @param streetNo the street number
     * @param street the street name
     * @param city the city
     * @param province the province
     * @param postalCode the postal code in letter-digit format
     */
    public Address(int streetNo, String street, String city, Province province, String postalCode) {
        if (isPostalCodeValid(postalCode)) {
            this.streetNo = streetNo;
            this.street = street;
            this.city = city;
            this.province = province;
            this.postalCode = postalCode.toUpperCase();
        } else {
            this.streetNo = 0;
            this.street = null;
            this.city = null;
            this.province = null;
            this.postalCode = null;
        }
    }

    /**
     * Checks whether a postal code has six characters in letter-digit format.
     * @param postalCode the postal code to check
     * @return true if the postal code matches the required format, return false if it isn't.
     */
    public static boolean isPostalCodeValid(String postalCode) {
        if (postalCode == null || postalCode.length() != 6) {
            return false;
        }

        for (int i = 0; i < postalCode.length(); i++) {
            char character = postalCode.charAt(i);
            boolean isLetter = (character >= 'A' && character <= 'Z')
                    || (character >= 'a' && character <= 'z');
            boolean isDigit = character >= '0' && character <= '9';

            if (i % 2 == 0 && !isLetter) {
                return false;
            }

            if (i % 2 == 1 && !isDigit) {
                return false;
            }
        }

        return true;
    }

    /**
     * Sets the postal code in uppercase when it has the required format.
     * Invalid values leave the current postal code unchanged.
     * @param postalCode the postal code to set
     */
    public void setPostalCode(String postalCode) {
        if (isPostalCodeValid(postalCode)) {
            this.postalCode = postalCode.toUpperCase();
        }
    }
}
