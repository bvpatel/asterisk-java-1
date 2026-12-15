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

import org.junit.Test;

/**
 * Unit tests for PingResponse.
 */
public class PingResponseTest
{
    @Test
    public void testDefaultConstructor()
    {
        PingResponse response = new PingResponse();
        assertNull(response.getPing());
    }

    @Test
    public void testSetPing()
    {
        PingResponse response = new PingResponse();
        response.setPing("Pong");
        assertEquals("Pong", response.getPing());
    }

    @Test
    public void testSetTimestamp()
    {
        PingResponse response = new PingResponse();
        response.setTimestamp("2024-01-15 10:30:45");
        assertEquals("2024-01-15 10:30:45", response.getTimestamp());
    }

    @Test
    public void testSetServer()
    {
        PingResponse response = new PingResponse();
        response.setServer("192.168.1.100");
        assertEquals("192.168.1.100", response.getServer());
    }
}
