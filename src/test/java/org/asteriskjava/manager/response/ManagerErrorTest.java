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
 * Unit tests for ManagerError.
 */
public class ManagerErrorTest
{
    @Test
    public void testDefaultConstructor()
    {
        ManagerError error = new ManagerError();
        assertNull(error.getMessage());
        assertNull(error.getActionId());
    }

    @Test
    public void testSetMessage()
    {
        ManagerError error = new ManagerError();
        error.setMessage("Authentication failed");
        assertEquals("Authentication failed", error.getMessage());
    }

    @Test
    public void testSetActionId()
    {
        ManagerError error = new ManagerError();
        error.setActionId("test-action-id");
        assertEquals("test-action-id", error.getActionId());
    }

    @Test
    public void testToString()
    {
        ManagerError error = new ManagerError();
        error.setMessage("Test error");
        error.setActionId("action-123");
        
        String str = error.toString();
        assertEquals("ManagerError[message='Test error',actionId='action-123']", str);
    }
}
