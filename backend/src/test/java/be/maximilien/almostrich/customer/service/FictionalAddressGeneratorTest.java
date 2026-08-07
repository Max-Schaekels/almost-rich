package be.maximilien.almostrich.customer.service;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class FictionalAddressGeneratorTest {

    private final FictionalAddressGenerator generator = new FictionalAddressGenerator();

    @Test
    void shouldGenerateFictionalAddress() {
        FictionalAddressGenerator.GeneratedAddress address = generator.generate("BE");

        assertThat(address).isNotNull();
        assertThat(address.postalCode()).isNotBlank();
        assertThat(address.city()).isNotBlank();
        assertThat(address.addressLine()).isNotBlank();
    }

    @Test
    void shouldIncludeCountryCodeInPostalCode() {
        FictionalAddressGenerator.GeneratedAddress address = generator.generate("FR");

        assertThat(address.postalCode()).startsWith("AR-FR-");
    }

    @Test
    void shouldGeneratePostalCodeWithExpectedFormat() {
        FictionalAddressGenerator.GeneratedAddress address =  generator.generate("JP");

        assertThat(address.postalCode()).matches("^AR-JP-\\d{4}$");
    }

    @Test
    void shouldGenerateAddressLineWithStreetNumber() {
        FictionalAddressGenerator.GeneratedAddress address = generator.generate("BE");

        assertThat(address.addressLine()).matches("^\\d{1,3}, .+");
    }
}