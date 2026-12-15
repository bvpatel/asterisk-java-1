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
package org.asteriskjava.manager.event;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.junit.Test;

/**
 * Unit tests for HangupEvent.
 */
public class HangupEventTest
{
    @Test
    public void testConstructor()
    {
        HangupEvent event = new HangupEvent("test");
        assertNull(event.getCause());
        assertNull(event.getCauseTxt());
    }

    @Test
    public void testSetCause()
    {
        HangupEvent event = new HangupEvent("test");
        event.setCause(Integer.valueOf(16));
        assertEquals(Integer.valueOf(16), event.getCause());
    }

    @Test
    public void testSetCauseTxt()
    {
        HangupEvent event = new HangupEvent("test");
        event.setCauseTxt("Normal Clearing");
        assertEquals("Normal Clearing", event.getCauseTxt());
    }

    @Test
    public void testInheritedProperties()
    {
        HangupEvent event = new HangupEvent("test");
        event.setChannel("SIP/1234-00000001");
        event.setUniqueId("test-unique-id");
        event.setCallerIdNum("1234567890");
        event.setCallerIdName("Test User");
        
        assertEquals("SIP/1234-00000001", event.getChannel());
        assertEquals("test-unique-id", event.getUniqueId());
        assertEquals("1234567890", event.getCallerIdNum());
        assertEquals("Test User", event.getCallerIdName());
    }
}
