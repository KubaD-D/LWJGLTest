package com.gametest;

import java.nio.FloatBuffer;
import java.nio.IntBuffer;

import org.lwjgl.BufferUtils;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.opengl.GL;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;

public class Main {

	public static void main(String[] args) {
        // Initialize GLFW
        if (!GLFW.glfwInit()) {
        	throw new IllegalStateException("Unable to initialize GLFW");
        }

        // Create a window
        long window = GLFW.glfwCreateWindow(800, 600, "LWJGL Test", 0, 0);
        if (window == 0) {
        	throw new RuntimeException("Failed to create GLFW window");
        }

        // Make the OpenGL context current
        GLFW.glfwMakeContextCurrent(window);
        GL.createCapabilities();

        // Show the window
        GLFW.glfwShowWindow(window);
        
        GLFW.glfwSetFramebufferSizeCallback(window, (win, width, height) -> {
        	GL11.glViewport(0, 0, width, height);
        });
        
        GLFW.glfwSetKeyCallback(window, (win, key, scancode, action, mods) -> {
        	if (key == GLFW.GLFW_KEY_ESCAPE && action == GLFW.GLFW_RELEASE) {
        		GLFW.glfwSetWindowShouldClose(window, true);
        	}
        });
//        
//        int[] indices = {  // note that we start from 0!
//            0, 1, 3,   // first triangle
//            1, 2, 3    // second triangle
//        }; 
        
        float[] vertices = {
            // positions         // colors
             0.5f, -0.5f, 0.0f,  1.0f, 0.0f, 0.0f,   // bottom right
            -0.5f, -0.5f, 0.0f,  0.0f, 1.0f, 0.0f,   // bottom left
             0.0f,  0.5f, 0.0f,  0.0f, 0.0f, 1.0f    // top 
        };    
        
        FloatBuffer vertexBuffer = BufferUtils.createFloatBuffer(vertices.length);
        vertexBuffer.put(vertices).flip();
        
        int VBO = GL15.glGenBuffers();
        int VAO = GL30.glGenVertexArrays();
//        int EBO = GL30.glGenBuffers();
        
        GL30.glBindVertexArray(VAO);
        
        GL15.glBindBuffer(GL15.GL_ARRAY_BUFFER, VBO);
        GL15.glBufferData(GL15.GL_ARRAY_BUFFER, vertexBuffer, GL15.GL_STATIC_DRAW);
        
//        GL15.glBindBuffer(GL15.GL_ELEMENT_ARRAY_BUFFER, EBO);
//        GL15.glBufferData(GL15.GL_ELEMENT_ARRAY_BUFFER, indicesBuffer, GL15.GL_STATIC_DRAW);
        
        GL20.glVertexAttribPointer(0, 3, GL20.GL_FLOAT, false, 6 * Float.BYTES, 0);
        GL20.glEnableVertexAttribArray(0);
        
        GL20.glVertexAttribPointer(1, 3, GL20.GL_FLOAT, false, 6 * Float.BYTES, 3 * Float.BYTES);
        GL20.glEnableVertexAttribArray(1);
        
        GL15.glBindBuffer(GL15.GL_ARRAY_BUFFER, 0);
        GL30.glBindVertexArray(0);
        
        Shader shader = new Shader("src/main/resources/shaders/shader.vs", "src/main/resources/shaders/shader.fs");
        
        // Main loop
        while (!GLFW.glfwWindowShouldClose(window)) {
            GL11.glClearColor(0.2f, 0.3f, 0.4f, 1.0f);
            GL11.glClear(GL11.GL_COLOR_BUFFER_BIT);
            
//            float timeValue = (float)GLFW.glfwGetTime();
//            float greenValue = ((float)Math.sin(timeValue) / 2.0f) + 0.5f;

//            int vertexColorLocation = GL20.glGetUniformLocation(shaderProgram, "ourColor");
            
            shader.use();
//            GL20.glUseProgram(shaderProgram);
            
//            GL20.glUniform4f(vertexColorLocation, 0.0f, greenValue, 0.0f, 1.0f);
            
            GL30.glBindVertexArray(VAO);
//            GL30.glBindBuffer(GL15.GL_ELEMENT_ARRAY_BUFFER, EBO);
//            GL11.glPolygonMode(GL11.GL_FRONT, GL11.GL_LINE);
//            GL11.glPolygonMode(GL11.GL_BACK, GL11.GL_LINE);
//            GL11.glDrawElements(GL11.GL_TRIANGLES, 6, GL11.GL_UNSIGNED_INT, 0);
            GL11.glDrawArrays(GL11.GL_TRIANGLES, 0, 3);

            GLFW.glfwSwapBuffers(window);
            GLFW.glfwPollEvents();
        }

        // Cleanup
        GLFW.glfwDestroyWindow(window);
        GLFW.glfwTerminate();
    	
//    	var benchModel = new BenchModel();
//    	benchModel.run();
    }
}