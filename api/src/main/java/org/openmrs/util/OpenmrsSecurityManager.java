/**
 * This Source Code Form is subject to the terms of the Mozilla Public License,
 * v. 2.0. If a copy of the MPL was not distributed with this file, You can
 * obtain one at http://mozilla.org/MPL/2.0/. OpenMRS is also distributed under
 * the terms of the Healthcare Disclaimer located at http://openmrs.org/license.
 *
 * Copyright (C) OpenMRS Inc. OpenMRS is a registered trademark and the OpenMRS
 * graphic logo is a trademark of OpenMRS Inc.
 */
package org.openmrs.util;

import java.util.List;
import java.util.stream.Collectors;

import org.openmrs.api.APIException;

/**
 * Helper class created to get caller class information using StackWalker API.
 * Replaces deprecated SecurityManager usage for Java 21 compatibility.
 */
public class OpenmrsSecurityManager {
	
	/**
	 * Returns the class on the current execution stack at the given depth. 0 is the most recently
	 * called class.
	 *
	 * @param callStackDepth
	 * @return the most recently called class.
	 * @throws APIException if given a callStackDepth less than zero
	 * <strong>Should</strong> get the most recently called method
	 * <strong>Should</strong> throw an error if given a subzero call stack level
	 */
	public Class<?> getCallerClass(int callStackDepth) {
		if (callStackDepth < 0) {
			throw new RuntimeException("call.stack.depth.error");
		}
		
		return StackWalker.getInstance(StackWalker.Option.RETAIN_CLASS_REFERENCE)
			.walk(stream -> {
				List<StackWalker.StackFrame> frames = stream.collect(Collectors.toList());
				
				int targetIndex = callStackDepth + 2; // Skip SecurityManager and test class
				
				if (targetIndex >= frames.size()) {
					throw new RuntimeException("call.stack.depth.error");
				}
				
				return frames.get(targetIndex).getDeclaringClass();
			});
	}
	
}
