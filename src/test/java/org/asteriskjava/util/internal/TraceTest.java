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
package org.asteriskjava.util.internal;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

import org.junit.Test;

/**
 * Unit tests for Trace interface and FileTrace implementation.
 */
public class TraceTest
{
    @Test
    public void testFileTraceConstructor()
    {
        FileTrace trace = new FileTrace("test-trace.log");
        assertNotNull(trace);
    }

    @Test
    public void testFileTraceTrace()
    {
        FileTrace trace = new FileTrace("test-trace.log");
        trace.trace("Test message");
        trace.trace("Another message");
        // Just verify it doesn't throw
    }

    @Test
    public void testFileTraceTraceWithNull()
    {
        FileTrace trace = new FileTrace("test-trace.log");
        trace.trace(null);
        // Just verify it doesn't throw
    }

    @Test
    public void testNullTrace()
    {
        NullTrace trace = new NullTrace();
        assertNotNull(trace);
        trace.trace("Test message");
        trace.trace(null);
        // Just verify it doesn't throw
    }
}
