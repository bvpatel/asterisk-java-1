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
 * Unit tests for LoginAction.
 */
public class LoginActionTest
{
    @Test
    public void testDefaultConstructor()
    {
        LoginAction action = new LoginAction();
        assertEquals("Login", action.getAction());
        assertNull(action.getUsername());
        assertNull(action.getSecret());
        assertNull(action.getAuthType());
        assertNull(action.getKey());
        assertNull(action.getEvents());
    }

    @Test
    public void testUsernameSecretConstructor()
    {
        LoginAction action = new LoginAction("testuser", "testpass");
        assertEquals("Login", action.getAction());
        assertEquals("testuser", action.getUsername());
        assertEquals("testpass", action.getSecret());
        assertNull(action.getAuthType());
        assertNull(action.getKey());
        assertNull(action.getEvents());
    }

    @Test
    public void testUsernameAuthTypeKeyConstructor()
    {
        LoginAction action = new LoginAction("testuser", "MD5", "abc123key");
        assertEquals("Login", action.getAction());
        assertEquals("testuser", action.getUsername());
        assertNull(action.getSecret());
        assertEquals("MD5", action.getAuthType());
        assertEquals("abc123key", action.getKey());
        assertNull(action.getEvents());
    }

    @Test
    public void testFullConstructor()
    {
        LoginAction action = new LoginAction("testuser", "MD5", "abc123key", "system,call");
        assertEquals("Login", action.getAction());
        assertEquals("testuser", action.getUsername());
        assertNull(action.getSecret());
        assertEquals("MD5", action.getAuthType());
        assertEquals("abc123key", action.getKey());
        assertEquals("system,call", action.getEvents());
    }

    @Test
    public void testSettersAndGetters()
    {
        LoginAction action = new LoginAction();
        
        action.setUsername("newuser");
        assertEquals("newuser", action.getUsername());
        
        action.setSecret("newpass");
        assertEquals("newpass", action.getSecret());
        
        action.setAuthType("SHA1");
        assertEquals("SHA1", action.getAuthType());
        
        action.setKey("newkey");
        assertEquals("newkey", action.getKey());
        
        action.setEvents("log");
        assertEquals("log", action.getEvents());
    }

    @Test
    public void testSetActionId()
    {
        LoginAction action = new LoginAction();
        action.setActionId("login-123");
        assertEquals("login-123", action.getActionId());
    }

    @Test
    public void testToString()
    {
        LoginAction action = new LoginAction("user", "pass");
        String str = action.toString();
        assertEquals("org.asteriskjava.manager.action.LoginAction[action='Login',username='user',secret='pass'," + 
                     "systemHashcode=" + System.identityHashCode(action) + "]", str);
    }
}
