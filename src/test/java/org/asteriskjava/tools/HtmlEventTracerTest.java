/*
 *  Copyright 2004-2006 Stefan Reuter
 *
 *  Licensed under the Apache License, Version 2.0 (the "License");
 *  you may not use this file except in compliance with the License.
 *  You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 *  Unless required by applicable law or agreed to in writing, software
 *  distributed under the License is distributed on an "AS IS" BASIS,
 *  WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *  See the License for the specific language governing permissions and
 *  limitations under the License.
 *
 */
package org.asteriskjava.tools;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import java.io.File;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

/**
 * Unit tests for HtmlEventTracer.
 */
public class HtmlEventTracerTest
{
    private String testFilename = "test-trace.html";
    private HtmlEventTracer tracer;

    @Before
    public void setUp()
    {
        tracer = new HtmlEventTracer();
        // Override the default filename for testing
        tracer.filename = testFilename;
    }

    @After
    public void tearDown()
    {
        // Clean up the test file
        File file = new File(testFilename);
        if (file.exists())
        {
            file.delete();
        }
    }

    @Test
    public void testConstructor()
    {
        assertNotNull(tracer);
        assertNotNull(tracer.getEvents());
        assertNotNull(tracer.getUniqueIds());
    }

    @Test
    public void testConstructorCreatesFile()
    {
        File file = new File(testFilename);
        assertTrue("HTML file should be created", file.exists());
    }

    @Test
    public void testGetEvents()
    {
        assertNotNull(tracer.getEvents());
        assertTrue(tracer.getEvents().isEmpty());
    }

    @Test
    public void testGetUniqueIds()
    {
        assertNotNull(tracer.getUniqueIds());
        assertTrue(tracer.getUniqueIds().isEmpty());
    }

    @Test
    public void testSetFilename()
    {
        String customFilename = "custom-trace.html";
        tracer.filename = customFilename;
        // The file should be created with the new name
        File file = new File(customFilename);
        assertTrue("Custom HTML file should be created", file.exists());
        
        // Clean up
        if (file.exists())
        {
            file.delete();
        }
    }
}
