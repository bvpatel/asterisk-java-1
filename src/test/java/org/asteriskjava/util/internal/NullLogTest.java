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
package org.asteriskjava.util.internal;

import static org.junit.Assert.assertNotNull;

import org.junit.Test;

/**
 * Unit tests for NullLog.
 */
public class NullLogTest
{
    @Test
    public void testConstructor()
    {
        NullLog log = new NullLog();
        assertNotNull(log);
    }

    @Test
    public void testDebugDoesNotThrow()
    {
        NullLog log = new NullLog();
        log.debug("Test debug message");
        log.debug(null);
    }

    @Test
    public void testInfoDoesNotThrow()
    {
        NullLog log = new NullLog();
        log.info("Test info message");
        log.info(null);
    }

    @Test
    public void testWarnDoesNotThrow()
    {
        NullLog log = new NullLog();
        log.warn("Test warn message");
        log.warn(null);
        log.warn("Test warn with exception", new RuntimeException("test"));
        log.warn(null, new RuntimeException("test"));
    }

    @Test
    public void testErrorDoesNotThrow()
    {
        NullLog log = new NullLog();
        log.error("Test error message");
        log.error(null);
        log.error("Test error with exception", new RuntimeException("test"));
        log.error(null, new RuntimeException("test"));
    }
}
