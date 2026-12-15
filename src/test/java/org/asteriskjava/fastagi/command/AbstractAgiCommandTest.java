/*
 *  Copyright 2004-2006 Stefan Reuter
 *
 *  Licensed under the Apache License, Version 2.0 (the "License");
 *  you may not use this file except in compliance with the License.
 *  You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 *  Unless required by applicable law or agreed to in compliance with the License.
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
package org.asteriskjava.fastagi.command;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

/**
 * Unit tests for AbstractAgiCommand's utility methods.
 */
public class AbstractAgiCommandTest
{
    // Test subclass to access protected methods
    private static class TestAgiCommand extends AbstractAgiCommand
    {
        private static final long serialVersionUID = 1L;
        
        @Override
        public String buildCommand()
        {
            return "TEST";
        }
        
        public String testEscapeAndQuote(String s)
        {
            return escapeAndQuote(s);
        }
        
        public String testEscapeAndQuoteArray(String[] options)
        {
            return escapeAndQuote(options);
        }
    }

    private TestAgiCommand command = new TestAgiCommand();

    @Test
    public void testEscapeAndQuoteNull()
    {
        String result = command.testEscapeAndQuote(null);
        assertEquals("\"\"", result);
    }

    @Test
    public void testEscapeAndQuoteEmptyString()
    {
        String result = command.testEscapeAndQuote("");
        assertEquals("\"\"", result);
    }

    @Test
    public void testEscapeAndQuoteSimpleString()
    {
        String result = command.testEscapeAndQuote("hello");
        assertEquals("\"hello\"", result);
    }

    @Test
    public void testEscapeAndQuoteWithBackslash()
    {
        String result = command.testEscapeAndQuote("test\\path");
        assertEquals("\"test\\\\path\"", result);
    }

    @Test
    public void testEscapeAndQuoteWithQuote()
    {
        String result = command.testEscapeAndQuote("test\"value");
        assertEquals("\"test\\\"value\"", result);
    }

    @Test
    public void testEscapeAndQuoteWithNewline()
    {
        String result = command.testEscapeAndQuote("line1\nline2");
        assertEquals("\"line1line2\"", result);
    }

    @Test
    public void testEscapeAndQuoteWithMultipleSpecialChars()
    {
        String result = command.testEscapeAndQuote("test\\\"\nvalue");
        assertEquals("\"test\\\\\\\"value\"", result);
    }

    @Test
    public void testEscapeAndQuoteArrayNull()
    {
        String result = command.testEscapeAndQuoteArray(null);
        assertEquals("\"\"", result);
    }

    @Test
    public void testEscapeAndQuoteArrayEmpty()
    {
        String result = command.testEscapeAndQuoteArray(new String[0]);
        assertEquals("\"\"", result);
    }

    @Test
    public void testEscapeAndQuoteArraySingleElement()
    {
        String result = command.testEscapeAndQuoteArray(new String[]{"value"});
        assertEquals("\"value\"", result);
    }

    @Test
    public void testEscapeAndQuoteArrayMultipleElements()
    {
        String result = command.testEscapeAndQuoteArray(new String[]{"val1", "val2", "val3"});
        assertEquals("\"val1,val2,val3\"", result);
    }

    @Test
    public void testEscapeAndQuoteArrayWithSpecialChars()
    {
        String result = command.testEscapeAndQuoteArray(new String[]{"val\\1", "val\"2"});
        assertEquals("\"val\\\\1,val\\\"2\"", result);
    }
}
