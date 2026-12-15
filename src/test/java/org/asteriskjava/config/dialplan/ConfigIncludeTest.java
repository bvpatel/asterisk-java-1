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
package org.asteriskjava.config.dialplan;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

/**
 * Unit tests for ConfigInclude.
 */
public class ConfigIncludeTest
{
    @Test
    public void testConstructor()
    {
        ConfigInclude include = new ConfigInclude("extensions.conf", 20, "internal");
        
        assertEquals("extensions.conf", include.getFileName());
        assertEquals(20, include.getLineNumber());
        assertEquals("internal", include.getName());
    }

    @Test
    public void testToString()
    {
        ConfigInclude include = new ConfigInclude("extensions.conf", 5, "local");
        
        String result = include.toString();
        assertEquals("include => local", result);
    }

    @Test
    public void testToStringWithEmptyCategory()
    {
        ConfigInclude include = new ConfigInclude("extensions.conf", 1, "");
        
        String result = include.toString();
        assertEquals("include => ", result);
    }
}
