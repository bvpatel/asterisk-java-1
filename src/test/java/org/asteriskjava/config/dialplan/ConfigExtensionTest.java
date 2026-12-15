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

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;

import org.junit.Test;

/**
 * Unit tests for ConfigExtension.
 */
public class ConfigExtensionTest
{
    @Test
    public void testConstructor()
    {
        String[] app = {"Dial", "SIP/1234"};
        ConfigExtension ext = new ConfigExtension("extensions.conf", 10, "s", "1", app);
        
        assertEquals("extensions.conf", ext.getFileName());
        assertEquals(10, ext.getLineNumber());
        assertEquals("s", ext.getName());
        assertEquals("1", ext.getPriority());
        assertArrayEquals(app, ext.getApplication());
    }

    @Test
    public void testToString()
    {
        String[] app = {"Answer", "Playback", "hello-world"};
        ConfigExtension ext = new ConfigExtension("extensions.conf", 5, "test", "n", app);
        
        String result = ext.toString();
        assertEquals("exten => test,n,[Answer, Playback, hello-world]", result);
    }

    @Test
    public void testToStringWithEmptyApplication()
    {
        String[] app = {};
        ConfigExtension ext = new ConfigExtension("extensions.conf", 1, "hint", "1", app);
        
        String result = ext.toString();
        assertEquals("exten => hint,1,[]", result);
    }

    @Test
    public void testToStringWithNullPriority()
    {
        String[] app = {"NoOp"};
        ConfigExtension ext = new ConfigExtension("extensions.conf", 1, "test", null, app);
        
        String result = ext.toString();
        assertEquals("exten => test,null,[NoOp]", result);
    }
}
