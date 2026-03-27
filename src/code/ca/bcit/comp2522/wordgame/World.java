package ca.bcit.comp2522.wordgame;

import java.util.HashMap;
import java.util.List;

/**
 * Represents a world that contains a collection of countries.
 * This class is responsible for loading country data from external sources,
 * validating that the data is correctly parsed, and storing the countries in a map
 * where the key is the country name. The World class provides access to the collection
 * of countries which can then be used by other components of the application such as the game logic.
 *
 * The country data is loaded using the Country.parseCountries method, and a validation is performed
 * to ensure that the list of countries is neither null nor empty before being stored.
 * @author Clinton
 * @version 2025
 */
public class World
{
    private final HashMap<String, Country> countries;

    /**
     * Constructs a new World instance and loads all available country data.
     * This constructor retrieves a list of Country objects by calling the parseCountries method.
     * It then validates that the list is valid (i.e., not null or empty) and initializes a HashMap
     * to store the countries. Each valid Country object is added to the map with its name as the key.
     */
    public World()
    {
        final List<Country> countriesList;

        countriesList = Country.parseCountries();
        validateCountries(countriesList);
        countries = new HashMap<>();

        for (final Country country : countriesList)
        {
            if (country != null)
            {
                countries.put(country.getName(), country);
            }
        }
    }

    /**
     * Returns the mapping of country names to their corresponding Country objects.
     * This map provides direct access to the country data which can be used by various
     * parts of the application for lookup and validation.
     * @return a HashMap where the key is the country name and the value is the Country object
     */
    public HashMap<String, Country> getCountries()
    {
        return countries;
    }

    /**
     * Validates the given list of countries is not null or empty.
     * This method ensures that the world has been properly populated with country data.
     * @param countries is the list of countries to check.
     */
    public static void validateCountries(final List<Country> countries)
    {
        if (countries == null || countries.isEmpty())
        {
            throw new IllegalArgumentException(
                    "List of countries cannot be null or empty");
        }
    }
}
