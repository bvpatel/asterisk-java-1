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
 * Unit tests for HangupAction.
 */
public class HangupActionTest
{
    @Test
    public void testDefaultConstructor()
    {
        HangupAction action = new HangupAction();
        assertEquals("Hangup", action.getAction());
        assertNull(action.getChannel());
        assertNull(action.getCause());
    }

    @Test
    public void testChannelConstructor()
    {
        HangupAction action = new HangupAction("SIP/1234-00000001");
        assertEquals("Hangup", action.getAction());
        assertEquals("SIP/1234-00000001", action.getChannel());
        assertNull(action.getCause());
    }

    @Test
    public void testChannelAndCauseConstructor()
    {
        HangupAction action = new HangupAction("SIP/1234-00000001", 16);
        assertEquals("Hangup", action.getAction());
        assertEquals("SIP/1234-00000001", action.getChannel());
        assertEquals(Integer.valueOf(16), action.getCause());
    }

    @Test
    public void testSettersAndGetters()
    {
        HangupAction action = new HangupAction();
        
        action.setChannel("IAX2/user-123");
        assertEquals("IAX2/user-123", action.getChannel());
        
        action.setCause(21);
        assertEquals(Integer.valueOf(21), action.getCause());
    }

    @Test
    public void testSetActionId()
    {
        HangupAction action = new HangupAction();
        action.setActionId("hangup-001");
        assertEquals("hangup-001", action.getActionId());
    }

    @Test
    public void testToString()
    {
        HangupAction action = new HangupAction("SIP/test", 16);
        String str = action.toString();
        assertEquals("org.asteriskjava.manager.action.HangupAction[action='Hangup',channel='SIP/test',cause='16'," + 
                     "systemHashcode=" + System.identityHashCode(action) + "]", str);
    }
}
