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
 * Unit tests for OriginateAction.
 */
public class OriginateActionTest
{
    @Test
    public void testDefaultConstructor()
    {
        OriginateAction action = new OriginateAction();
        assertEquals("Originate", action.getAction());
        assertNull(action.getChannel());
        assertNull(action.getContext());
        assertNull(action.getExten());
        assertNull(action.getPriority());
        assertNull(action.getApplication());
        assertNull(action.getData());
        assertNull(action.getTimeout());
        assertNull(action.getCallerId());
        assertNull(action.getVariable());
        assertNull(action.getAccount());
        assertNull(action.getAsync());
        assertNull(action.getCodecs());
    }

    @Test
    public void testChannelConstructor()
    {
        OriginateAction action = new OriginateAction("SIP/1234");
        assertEquals("Originate", action.getAction());
        assertEquals("SIP/1234", action.getChannel());
    }

    @Test
    public void testChannelContextExtenPriorityConstructor()
    {
        OriginateAction action = new OriginateAction("SIP/1234", "default", "123", 1);
        assertEquals("Originate", action.getAction());
        assertEquals("SIP/1234", action.getChannel());
        assertEquals("default", action.getContext());
        assertEquals("123", action.getExten());
        assertEquals(Integer.valueOf(1), action.getPriority());
    }

    @Test
    public void testChannelApplicationDataConstructor()
    {
        OriginateAction action = new OriginateAction("SIP/1234", "Dial", "SIP/5678");
        assertEquals("Originate", action.getAction());
        assertEquals("SIP/1234", action.getChannel());
        assertEquals("Dial", action.getApplication());
        assertEquals("SIP/5678", action.getData());
    }

    @Test
    public void testSettersAndGetters()
    {
        OriginateAction action = new OriginateAction();
        
        action.setChannel("IAX2/user");
        assertEquals("IAX2/user", action.getChannel());
        
        action.setContext("internal");
        assertEquals("internal", action.getContext());
        
        action.setExten("456");
        assertEquals("456", action.getExten());
        
        action.setPriority(Integer.valueOf(2));
        assertEquals(Integer.valueOf(2), action.getPriority());
        
        action.setApplication("Answer");
        assertEquals("Answer", action.getApplication());
        
        action.setData("test-data");
        assertEquals("test-data", action.getData());
        
        action.setTimeout(Long.valueOf(30000));
        assertEquals(Long.valueOf(30000), action.getTimeout());
        
        action.setCallerId("Test Caller <1234>");
        assertEquals("Test Caller <1234>", action.getCallerId());
        
        action.setVariable("var1=value1,var2=value2");
        assertEquals("var1=value1,var2=value2", action.getVariable());
        
        action.setAccount("test-account");
        assertEquals("test-account", action.getAccount());
        
        action.setAsync(Boolean.TRUE);
        assertEquals(Boolean.TRUE, action.getAsync());
        
        action.setCodecs("ulaw,alaw");
        assertEquals("ulaw,alaw", action.getCodecs());
    }

    @Test
    public void testSetActionId()
    {
        OriginateAction action = new OriginateAction();
        action.setActionId("originate-001");
        assertEquals("originate-001", action.getActionId());
    }

    @Test
    public void testToString()
    {
        OriginateAction action = new OriginateAction("SIP/test", "default", "123", 1);
        String str = action.toString();
        assertEquals("org.asteriskjava.manager.action.OriginateAction[action='Originate',channel='SIP/test',context='default',exten='123',priority='1'," + 
                     "systemHashcode=" + System.identityHashCode(action) + "]", str);
    }
}
