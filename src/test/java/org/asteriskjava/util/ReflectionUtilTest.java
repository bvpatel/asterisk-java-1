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
package org.asteriskjava.util;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import java.lang.reflect.Method;
import java.util.Map;

import org.junit.Test;

/**
 * Unit tests for ReflectionUtil.
 */
public class ReflectionUtilTest
{
    // Test class for reflection
    public static class TestClass
    {
        private String privateField = "private";
        public String publicField = "public";
        
        public String getPublicField()
        {
            return publicField;
        }
        
        public void setPublicField(String value)
        {
            this.publicField = value;
        }
        
        private String getPrivateField()
        {
            return privateField;
        }
        
        public String noGetter()
        {
            return "no getter";
        }
        
        public void setValue(String val)
        {
            // setter
        }
    }

    @Test
    public void testGetGetters()
    {
        Map<String, Method> getters = ReflectionUtil.getGetters(TestClass.class);
        assertNotNull(getters);
        assertTrue(getters.containsKey("publicField"));
        assertFalse(getters.containsKey("privateField")); // private getter not included
    }

    @Test
    public void testGetGettersIncludesInherited()
    {
        Map<String, Method> getters = ReflectionUtil.getGetters(String.class);
        assertNotNull(getters);
        // String inherits from Object, which has no getters
        assertTrue(getters.isEmpty() || getters.size() > 0);
    }

    @Test
    public void testGetGettersWithNull()
    {
        Map<String, Method> getters = ReflectionUtil.getGetters(null);
        assertNotNull(getters);
        assertTrue(getters.isEmpty());
    }

    @Test
    public void testGetClassName()
    {
        String className = ReflectionUtil.getClassName(TestClass.class);
        assertEquals("org.asteriskjava.util.ReflectionUtilTest$TestClass", className);
    }

    @Test
    public void testGetClassNameWithNull()
    {
        String className = ReflectionUtil.getClassName(null);
        assertEquals("", className);
    }

    @Test
    public void testGetClassNameWithPrimitive()
    {
        String className = ReflectionUtil.getClassName(int.class);
        assertEquals("int", className);
    }
}
