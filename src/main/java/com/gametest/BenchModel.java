package com.gametest;

import org.lwjgl.*;
import org.lwjgl.glfw.*;
import org.lwjgl.opengl.*;
import org.lwjgl.system.*;

import java.nio.*;

import static org.lwjgl.glfw.GLFW.*;
import static org.lwjgl.opengl.GL11.*;
import static org.lwjgl.system.MemoryUtil.*;

public class BenchModel {
	private long window;
	
	public void run() {
		init();
		loop();
	}
	
	private void init() {
		if (!glfwInit()) {
			throw new IllegalStateException("Unable to initialize GLFW");
		}
		
		glfwWindowHint(GLFW_RESIZABLE, GLFW_FALSE);
		window = glfwCreateWindow(800, 600, "Chair Example", NULL, NULL);
		
		if (window == NULL) {
			throw new RuntimeException("Failed to create GLFW window");
		}
		
		glfwMakeContextCurrent(window);
		glfwSwapInterval(1);
		glfwShowWindow(window);
		
		GL.createCapabilities();
		
		glEnable(GL_DEPTH_TEST);
		glEnable(GL_CULL_FACE);
		glCullFace(GL_BACK);
		
		glMatrixMode(GL_PROJECTION);
		glLoadIdentity();
		
		float fovY = 60.0f;
		float aspect = 800f / 600f;
		float zNear = 0.1f;
		float zFar = 100.0f;

		// convert fovY to radians and compute top/bottom extents
		float fH = (float) Math.tan(Math.toRadians(fovY) / 2) * zNear;
		float fW = fH * aspect;

		GL11.glMatrixMode(GL11.GL_PROJECTION);
		GL11.glLoadIdentity();
		GL11.glFrustum(-fW, fW, -fH, fH, zNear, zFar);
		GL11.glMatrixMode(GL11.GL_MODELVIEW);
	}
	
	private void loop() {
		
	}
}