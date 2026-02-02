package org.example.infrastructure;

public class Location {
    // parametri obligatorii
    private final String country;

    // parametri optionali
    private final String city;
    private final String address;
    private final Double latitude;
    private final Double longitude;

    private Location(LocationBuilder locationBuilder) {
        this.country = locationBuilder.country;
        this.city = locationBuilder.city;
        this.address = locationBuilder.address;
        this.latitude = locationBuilder.latitude;
        this.longitude = locationBuilder.longitude;
    }

    public static class LocationBuilder {
        private final String country;
        private String city;
        private String address;
        private Double latitude;
        private Double longitude;

        public LocationBuilder(String country) {
            this.country = country;
        }

        public LocationBuilder setCity(String city) {
            this.city = city;
            return this;
        }

        public LocationBuilder setAddress(String address) {
            this.address = address;
            return this;
        }

        public LocationBuilder setLatitude(Double latitude) {
            this.latitude = latitude;
            return this;
        }
        public LocationBuilder setLongitude(Double longitude) {
            this.longitude = longitude;
            return this;
        }

        public Location build() {
            return new Location(this);
        }
    }
}
