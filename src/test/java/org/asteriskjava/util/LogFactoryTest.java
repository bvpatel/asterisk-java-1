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
package org.asteriskjava.util;

import static org.junit.Assert.assertNotNull;

import org.junit.Test;

/**
 * Unit tests for LogFactory.
 */
public class LogFactoryTest
{
    @Test
    public void testGetLog()
    {
        Log log = LogFactory.getLog(LogFactoryTest.class);
        assertNotNull(log);
    }

    @Test
    public void testGetLogWithNull()
    {
        Log log = LogFactory.getLog(null);
        assertNotNull(log);
    }

    @Test
    public void testGetLogMultipleTimes()
    {
        Log log1 = LogFactory.getLog(LogFactoryTest.class);
        Log log2 = LogFactory.getLog(LogFactoryTest.class);
        assertNotNull(log1);
        assertNotNull(log2);
        // Both should be valid log instances
    }

    @Test
    public void testGetLogDifferentClasses()
    {
        Log log1 = LogFactory.getLog(LogFactoryTest.class);
        Log log2 = LogFactory.getLog(String.class);
        assertNotNull(log1);
        assertNotNull(log2);
    }
}
