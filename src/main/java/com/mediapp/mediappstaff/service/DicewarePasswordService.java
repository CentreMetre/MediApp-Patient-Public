package com.mediapp.mediappstaff.service;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.security.SecureRandom;
import java.util.*;

import com.mediapp.mediappstaff.config.security.SecurityConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

/**
 * Diceware passphrase generator and password hashing service for the patient's first time password.
 */
@Service
public class DicewarePasswordService implements PasswordService
{
    private static final Logger logger = LoggerFactory.getLogger(DicewarePasswordService.class);

    private final SecureRandom RANDOM = new SecureRandom();
    private final String FILE_LOCATION = "src/main/resources/wordlist.txt";
    private final String ONLINE_WORDLIST_URL = "https://www.eff.org/files/2016/07/18/eff_large_wordlist.txt";

    private final PasswordEncoder passwordEncoder;

    public DicewarePasswordService(PasswordEncoder passwordEncoder)
    {
        this.passwordEncoder = passwordEncoder;
    }

    /**
     * Generates a passphrase using the diceware method.
     * @return The generated plaintext passphrase.
     */
    @Override
    public String generatePassword()
    {
        List<String> wordList = loadWordList();
        Map<String, String> wordMap = formatWordListToMap(wordList);

        int diceCount = 5; // Number of dice rolls per word, e.g. the amount of numbers in the number part of wordlist.txt
        int wordCount = 5; // The amount of words to have in the passphrase.
        // Calculate possible combinations with: amount of words in word list ^ words in password.
        // 7776^5 = 28430288029929700000 (there are 7776 words in the word list). This equals 65 bits of entropy. Min is 60 https://www.okta.com/identity-101/password-entropy/
        StringBuilder passphrase = new StringBuilder();

        for (int i = 0; i < wordCount; i++)
        {
            String wordIndex = rollDice(diceCount);
            String word = wordMap.get(wordIndex);
            if (word == null)
            {
                // Check if the word is null, just in case, then skip the appending and retry by doing i--;
                logger.warn("Word not found for index: " + wordIndex);
                i--;
                continue;
            }
            word = word.substring(0, 1).toUpperCase() + word.substring(1).toLowerCase();
            passphrase.append(word);
        }

        return passphrase.toString();
    }

    /**
     * Hashes and salts the password using the password encoder defined in SecurityConfig.
     * @see SecurityConfig
     * @return A hashed and salted password.
     */
    @Override
    public String hashAndSaltPassword(String plaintextPassword)
    {
        return passwordEncoder.encode(plaintextPassword);
    }

    /**
     * Formats the word list to a map so that the words can be looked up more easily by the password generator dice method.
     * @return The map with the numbers as keys and the words as values
     */
    private Map<String, String> formatWordListToMap(List<String> lines)
    {
        Map<String, String> wordMap = new HashMap<>();

        for (String line : lines)
        {
            // Split the line into parts so it can be put into the hash map
            String[] parts = line.trim().split("\\s+");
            // Put the parts in a hashmap so that the words can be looked up
            wordMap.put(parts[0], parts[1]);
        }

        return wordMap;
    }

    private String rollDice(int diceCount)
    {
        int diceSides = 6; // Number of sides on the dice
        StringBuilder totalDiceRoll = new StringBuilder();
        for (int d = 0; d < diceCount; d++)
        {
            int diceRoll = RANDOM.nextInt(1, diceSides + 1);
            totalDiceRoll.append(diceRoll);
        }

        return totalDiceRoll.toString();
    }

    private List<String> loadWordList()
    {
        List<String> wordList = new ArrayList<>();

        try
        {
            wordList = Files.readAllLines(Paths.get(FILE_LOCATION));
            logger.info("Word list successfully loaded from file: " + FILE_LOCATION);
        }
        catch (IOException e)
        {
            logger.warn("Could not read word list file: " + FILE_LOCATION + ". Please rectify ASAP.", e);
            try
            {
                wordList = fetchOnlineWordList();
                logger.info("Word list successfully loaded from online source: " + ONLINE_WORDLIST_URL);
            }
            catch (IOException eo)
            {
                logger.error("Could not fetch online word list. Please rectify ASAP. Expect password service to be broken.", eo);
            }
        }

        if (wordList.isEmpty())
        {
            throw new IllegalStateException("Could not load word list for password generation. Please contact a technician: check the file location and online source.");
        }

        return wordList;
    }

    private List<String> fetchOnlineWordList() throws IOException
    {
        List<String> lines = new ArrayList<>();
        URL url = new URL(ONLINE_WORDLIST_URL);
        try (BufferedReader in = new BufferedReader(new InputStreamReader(url.openStream())))
        {
            String inputLine;
            while ((inputLine = in.readLine()) != null)
            {
                lines.add(inputLine);
            }
        }
        return lines;
    }
}
