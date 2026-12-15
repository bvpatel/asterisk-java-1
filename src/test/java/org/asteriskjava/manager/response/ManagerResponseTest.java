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
package org.asteriskjava.manager.response;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.junit.Test;

/**
 * Unit tests for ManagerResponse.
 */
public class ManagerResponseTest
{
    @Test
    public void testDefaultConstructor()
    {
        ManagerResponse response = new ManagerResponse();
        assertNull(response.getDateReceived());
        assertNull(response.getActionId());
        assertNull(response.getServer());
        assertNull(response.getResponse());
        assertNull(response.getEventList());
        assertNull(response.getMessage());
        assertNull(response.getUniqueId());
        assertNull(response.getAttributes());
    }

    @Test
    public void testSetDateReceived()
    {
        ManagerResponse response = new ManagerResponse();
        Date now = new Date();
        response.setDateReceived(now);
        assertEquals(now, response.getDateReceived());
    }

    @Test
    public void testSetActionId()
    {
        ManagerResponse response = new ManagerResponse();
        response.setActionId("action-123");
        assertEquals("action-123", response.getActionId());
    }

    @Test
    public void testSetServer()
    {
        ManagerResponse response = new ManagerResponse();
        response.setServer("192.168.1.100");
        assertEquals("192.168.1.100", response.getServer());
    }

    @Test
    public void testSetResponse()
    {
        ManagerResponse response = new ManagerResponse();
        response.setResponse("Success");
        assertEquals("Success", response.getResponse());
    }

    @Test
    public void testSetEventList()
    {
        ManagerResponse response = new ManagerResponse();
        response.setEventList("start\nstop");
        assertEquals("start\nstop", response.getEventList());
    }

    @Test
    public void testSetMessage()
    {
        ManagerResponse response = new ManagerResponse();
        response.setMessage("Test message");
        assertEquals("Test message", response.getMessage());
    }

    @Test
    public void testSetUniqueId()
    {
        ManagerResponse response = new ManagerResponse();
        response.setUniqueId("unique-123");
        assertEquals("unique-123", response.getUniqueId());
    }

    @Test
    public void testSetAttributes()
    {
        ManagerResponse response = new ManagerResponse();
        Map<String, Object> attrs = new HashMap<String, Object>();
        attrs.put("key1", "value1");
        attrs.put("key2", Integer.valueOf(42));
        response.setAttributes(attrs);
        assertEquals(attrs, response.getAttributes());
    }

    @Test
    public void testGetAttribute()
    {
        ManagerResponse response = new ManagerResponse();
        Map<String, Object> attrs = new HashMap<String, Object>();
        attrs.put("test", "value");
        response.setAttributes(attrs);
        assertEquals("value", response.getAttribute("test"));
    }

    @Test
    public void testGetAttributeWithNull()
    {
        ManagerResponse response = new ManagerResponse();
        assertNull(response.getAttribute("nonexistent"));
    }

    @Test
    public void testGetAttributeWithNullAttributes()
    {
        ManagerResponse response = new ManagerResponse();
        assertNull(response.getAttribute("test"));
    }
}
