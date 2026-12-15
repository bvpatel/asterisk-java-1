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
package org.asteriskjava.fastagi.command;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

/**
 * Unit tests for HangupCommand.
 */
public class HangupCommandTest
{
    @Test
    public void testDefaultConstructor()
    {
        HangupCommand command = new HangupCommand();
        assertEquals("HANGUP", command.buildCommand());
    }

    @Test
    public void testConstructorWithCause()
    {
        HangupCommand command = new HangupCommand(16);
        assertEquals("HANGUP 16", command.buildCommand());
    }

    @Test
    public void testSetCause()
    {
        HangupCommand command = new HangupCommand();
        command.setCause(21);
        assertEquals("HANGUP 21", command.buildCommand());
    }
}
