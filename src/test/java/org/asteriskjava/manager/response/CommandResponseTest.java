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
 * Unit tests for CommandResponse.
 */
public class CommandResponseTest
{
    @Test
    public void testDefaultConstructor()
    {
        CommandResponse response = new CommandResponse();
        assertNull(response.getOutput());
    }

    @Test
    public void testSetOutput()
    {
        CommandResponse response = new CommandResponse();
        response.setOutput("Command output line 1\nLine 2\nLine 3");
        assertEquals("Command output line 1\nLine 2\nLine 3", response.getOutput());
    }

    @Test
    public void testSetOutputWithEmptyString()
    {
        CommandResponse response = new CommandResponse();
        response.setOutput("");
        assertEquals("", response.getOutput());
    }

    @Test
    public void testSetOutputWithNull()
    {
        CommandResponse response = new CommandResponse();
        response.setOutput(null);
        assertNull(response.getOutput());
    }
}
