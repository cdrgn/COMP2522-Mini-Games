package ca.bcit.comp2522.wordgame;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a country with a name, a capital city, and a set of facts.
 * A Country object encapsulates the essential details of a country,
 * including its name, the name of its capital city, and several facts
 * that provide additional context or information.
 * This class also provides functionality to read and parse country data
 * from text files stored in a designated directory.
 *
 * The expected format of the country data files is as follows:
 * - The first non-empty line should contain the country name and its capital city separated by a colon.
 * - The following lines, up to a maximum of three, contain facts about the country.
 *
 * This class ensures that the country name and capital city are valid and
 * that the facts array contains at least one fact.
 * @author Clinton
 * @version 2025
 */
public class Country
{
    private static final int MAX_FACTS = 3;
    private static final int MIN_FACTS = 1;
    private static final int MIN_INCREMENT = 1;
    private static final int START_INDEX = 0;

    private final String name;
    private final String capitalCityName;
    private final String[] facts;

    /**
     * Constructs a Country object with the specified name, capital city name, and facts.
     * The constructor validates the provided name, capital city name,
     * and facts array to ensure they meet the required criteria.
     *
     * @param name the name of the country
     * @param capitalCityName the name of the country's capital city
     * @param facts an array of facts about the country
     */
    public Country(final String name,
                   final String capitalCityName,
                   final String[] facts)
    {
        validateName(name);
        validateName(capitalCityName);
        validateFacts(facts);

        this.name = name;
        this.capitalCityName = capitalCityName;
        this.facts = facts;
    }

    /**
     * Getter for the name of the country.
     * @return the country name.
     */
    public String getName()
    {
        return name;
    }

    /**
     * Getter for the capital city name of the country.
     * @return the capital city name.
     */
    public String getCapitalCityName()
    {
        return capitalCityName;
    }

    /**
     * Getter for the array of facts associated with the country.
     * @return the array of facts.
     */
    public String[] getFacts()
    {
        return facts;
    }

    /**
     * Parses country data from text files located in the "src/res/Countries" directory.
     * All text files with a ".txt" extension in that directory are read and the country
     * information is aggregated into a list of countries.
     * @return a list of Country objects parsed from the files.
     */
    public static List<Country> parseCountries()
    {
        final List<Country> countries;
        final Path countriesDir;

        countries = new ArrayList<>();
        countriesDir = Paths.get("src", "res", "Countries");

        try (final DirectoryStream<Path> stream =
                     Files.newDirectoryStream(countriesDir, "*.txt"))
        {
            for (final Path countryFilePath : stream)
            {
                countries.addAll(parseCountry(countryFilePath));
            }
        }
        catch (final IOException e)
        {
            e.printStackTrace();
        }

        return countries;
    }

    /*
     * Parses the country data from a single text file.
     * The file is expected to have lines where the first non-empty line contains the
     * country name and capital city separated by a colon, followed by lines of facts.
     * The method returns a list of Country objects parsed from the file.
     * @param path the path to the country file.
     * @return a list of Country objects parsed from the file.
     */
    private static List<Country> parseCountry(final Path path)
    {
        final List<Country> countries;

        countries = new ArrayList<>();

        try (final BufferedReader reader =
                     Files.newBufferedReader(path))
        {
            String line;

            while ((line = reader.readLine()) != null)
            {
                if (line.isEmpty())
                {
                    continue;
                }

                final int delimiterIndex;
                final String currentName;
                final String currentCapitalCityName;
                final String[] currentFacts;

                delimiterIndex = line.indexOf(':');
                currentName = line.substring(START_INDEX, delimiterIndex);
                currentCapitalCityName =
                        line.substring(delimiterIndex + MIN_INCREMENT);
                currentFacts = new String[MAX_FACTS];

                for (int i = 0; i < MAX_FACTS; i++)
                {
                    final String fact;
                    fact = reader.readLine();
                    if (fact != null)
                    {
                        currentFacts[i] = fact;
                    }
                }

                countries.add(new Country(currentName,
                                          currentCapitalCityName,
                                          currentFacts));
            }
        }
        catch (final IOException e)
        {
            e.printStackTrace();
        }

        return countries;
    }

    /*
     * Validates that the provided name is not null or blank.
     * If the name is invalid, an exception is thrown.
     * @param name is the name to validate.
     */
    private static void validateName(final String name)
    {
        if (name == null || name.isBlank())
        {
            throw new IllegalArgumentException(
                    "Name is not valid: " + name);
        }
    }

    /*
     * Validates that the facts array is not null and contains at least one fact.
     * If the facts array is invalid, an exception is thrown.
     * @param facts is the array of facts to validate.
     */
    private static void validateFacts(final String[] facts)
    {
        if (facts == null ||
            facts.length < MIN_FACTS)
        {
            throw new IllegalArgumentException(
                    "List of facts cannot be null or empty");
        }
    }
}


