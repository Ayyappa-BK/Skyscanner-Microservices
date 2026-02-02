package com.skyscanner;

import io.dropwizard.core.Application;
import io.dropwizard.core.setup.Bootstrap;
import io.dropwizard.core.setup.Environment;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;
import java.io.IOException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class HoenScannerApplication extends Application<HoenScannerConfiguration> {
    private static final Logger LOGGER = LoggerFactory.getLogger(HoenScannerApplication.class);

    public static void main(final String[] args) throws Exception {
        new HoenScannerApplication().run(args);
    }

    @Override
    public String getName() {
        return "Hoen Scanner";
    }

    @Override
    public void initialize(final Bootstrap<HoenScannerConfiguration> bootstrap) {
        // Application initialization
    }

    @Override
    public void run(final HoenScannerConfiguration configuration,
            final Environment environment) throws IOException {
        LOGGER.info("Welcome to Hoen Scanner!");

        ObjectMapper mapper = new ObjectMapper();
        List<SearchResult> carResults = Arrays.asList(mapper.readValue(
                getClass().getClassLoader().getResource("rental_cars.json"),
                SearchResult[].class));

        List<SearchResult> hotelResults = Arrays.asList(mapper.readValue(
                getClass().getClassLoader().getResource("hotels.json"),
                SearchResult[].class));

        List<SearchResult> searchResults = new ArrayList<>();
        searchResults.addAll(carResults);
        searchResults.addAll(hotelResults);

        final SearchResource resource = new SearchResource(searchResults);
        environment.jersey().register(resource);
    }
}
