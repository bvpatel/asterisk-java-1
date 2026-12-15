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
package org.asteriskjava.manager.action;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.junit.Test;

/**
 * Unit tests for LogoffAction.
 */
public class LogoffActionTest
{
    @Test
    public void testDefaultConstructor()
    {
        LogoffAction action = new LogoffAction();
        assertEquals("Logoff", action.getAction());
        assertNull(action.getActionId());
    }

    @Test
    public void testGetAction()
    {
        LogoffAction action = new LogoffAction();
        assertEquals("Logoff", action.getAction());
    }

    @Test
    public void testSetActionId()
    {
        LogoffAction action = new LogoffAction();
        action.setActionId("logoff-456");
        assertEquals("logoff-456", action.getActionId());
    }

    @Test
    public void testToString()
    {
        LogoffAction action = new LogoffAction();
        String str = action.toString();
        assertEquals("org.asteriskjava.manager.action.LogoffAction[action='Logoff',systemHashcode=" + 
                     System.identityHashCode(action) + "]", str);
    }
}
