package de.tum.ise;

import org.junit.jupiter.api.*;

import java.net.MalformedURLException;
import java.net.URL;

import static org.junit.jupiter.api.Assertions.*;

class OnlineCourseTest {

    @Test
    void testSetOnlineCourseUrlWithValidUrl() throws MalformedURLException {
        OnlineCourse course = new OnlineCourse("Online Course");
        String urlString = "https://www.tum.de";
        course.setUrl(urlString);

        URL expectedUrl = new URL(urlString);
        assertEquals(expectedUrl, course.getUrl());
    }

    @Test
    void testSetOnlineCourseUrlWithInvalidUrl() {
        OnlineCourse course = new OnlineCourse("Online Course");
        String invalidUrl = "invalid-url";

        assertThrows(MalformedURLException.class, () -> {
            course.setUrl(invalidUrl);
        });
    }
}