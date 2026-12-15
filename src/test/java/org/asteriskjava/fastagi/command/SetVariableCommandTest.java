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
 * Unit tests for SetVariableCommand.
 */
public class SetVariableCommandTest
{
    @Test
    public void testConstructor()
    {
        SetVariableCommand command = new SetVariableCommand("TEST_VAR", "test_value");
        assertEquals("SET VARIABLE TEST_VAR=test_value", command.buildCommand());
    }

    @Test
    public void testConstructorWithNullValue()
    {
        SetVariableCommand command = new SetVariableCommand("TEST_VAR", null);
        assertEquals("SET VARIABLE TEST_VAR=", command.buildCommand());
    }

    @Test
    public void testSetName()
    {
        SetVariableCommand command = new SetVariableCommand("old_var", "value");
        command.setName("new_var");
        assertEquals("SET VARIABLE new_var=value", command.buildCommand());
    }

    @Test
    public void testSetValue()
    {
        SetVariableCommand command = new SetVariableCommand("var", "old_value");
        command.setValue("new_value");
        assertEquals("SET VARIABLE var=new_value", command.buildCommand());
    }

    @Test
    public void testSetValueWithSpecialCharacters()
    {
        SetVariableCommand command = new SetVariableCommand("var", "value with spaces");
        assertEquals("SET VARIABLE var=value with spaces", command.buildCommand());
    }
}
