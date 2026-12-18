/**
 * ﻿Copyright 2013-2026 Valery Silaev (http://vsilaev.com)
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.apache.commons.javaflow.core;

abstract public class ThreadContinuationContextBase implements ScopedContinuationExecutor {
    private StackRecorder stackRecorder;
    
    protected ThreadContinuationContextBase() {
        
    }
    
    public void runWith(StackRecorder modifiedValue, Runnable code) {
        StackRecorder previousValue = stackRecorder;
        try {
            stackRecorder = modifiedValue;
            code.run();
        } finally {
            stackRecorder = previousValue;
        }
    }
    
    public StackRecorder currentStackRecorder() {
        return stackRecorder;
    }
    
    static ScopedContinuationExecutor currentContinuationExecutor() {
        Thread thread = Thread.currentThread();
        Object meta = thread.getUncaughtExceptionHandler();
        if (meta instanceof ThreadContinuationContextBase) {
            ThreadContinuationContextBase ctx = (ThreadContinuationContextBase)meta;
            return ctx;
        } else {
            return null;
        }
    }
}
