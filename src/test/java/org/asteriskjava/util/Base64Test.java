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

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.junit.Test;

/**
 * Unit tests for Base64 utility class.
 */
public class Base64Test
{
    @Test
    public void testEncodeNull()
    {
        String result = Base64.encode(null);
        assertNull(result);
    }

    @Test
    public void testEncodeEmptyString()
    {
        String result = Base64.encode("");
        assertEquals("", result);
    }

    @Test
    public void testEncodeSimpleString()
    {
        String result = Base64.encode("test");
        assertEquals("dGVzdA==", result);
    }

    @Test
    public void testEncodeWithSpecialCharacters()
    {
        String result = Base64.encode("hello world!");
        assertEquals("aGVsbG8gd29ybGQh", result);
    }

    @Test
    public void testDecodeNull()
    {
        String result = Base64.decode(null);
        assertNull(result);
    }

    @Test
    public void testDecodeEmptyString()
    {
        String result = Base64.decode("");
        assertEquals("", result);
    }

    @Test
    public void testDecodeSimpleString()
    {
        String result = Base64.decode("dGVzdA==");
        assertEquals("test", result);
    }

    @Test
    public void testDecodeWithSpecialCharacters()
    {
        String result = Base64.decode("aGVsbG8gd29ybGQh");
        assertEquals("hello world!", result);
    }

    @Test
    public void testRoundTrip()
    {
        String original = "Test string with various chars: !@#$%^&*()_+-=[]{}|;':\",./<>?";
        String encoded = Base64.encode(original);
        String decoded = Base64.decode(encoded);
        assertEquals(original, decoded);
    }
}
