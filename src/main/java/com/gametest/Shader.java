package com.gametest;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL20;

public class Shader {
	private int programId;
	
	public Shader(String vertexPath, String fragmentPath) {
		try {
			String vertexCode = Files.readString(Paths.get(vertexPath));
			String fragmentCode = Files.readString(Paths.get(fragmentPath));
			
			int vertex = GL20.glCreateShader(GL20.GL_VERTEX_SHADER);
			GL20.glShaderSource(vertex, vertexCode);
			GL20.glCompileShader(vertex);
			int success = GL20.glGetShaderi(vertex, GL20.GL_COMPILE_STATUS);		
			if(success == GL11.GL_FALSE)
			{
      	String infoLog = GL20.glGetShaderInfoLog(vertex);
      	System.err.println("ERROR::SHADER::VERTEX::COMPILATION_FAILED\n" + infoLog);
			};
			
			int fragment = GL20.glCreateShader(GL20.GL_FRAGMENT_SHADER);
			GL20.glShaderSource(fragment, fragmentCode);
			GL20.glCompileShader(fragment);
			success = GL20.glGetShaderi(fragment, GL20.GL_COMPILE_STATUS);		
			if(success == GL11.GL_FALSE)
			{
      	String infoLog = GL20.glGetShaderInfoLog(fragment);
      	System.err.println("ERROR::SHADER::FRAGMENT::COMPILATION_FAILED\n" + infoLog);
			};
			
			this.programId = GL20.glCreateProgram();
			GL20.glAttachShader(this.programId, vertex);
			GL20.glAttachShader(this.programId, fragment);
			GL20.glLinkProgram(this.programId);
			success = GL20.glGetProgrami(this.programId, GL20.GL_LINK_STATUS);
			if(success == GL11.GL_FALSE)
			{
      	String infoLog = GL20.glGetProgramInfoLog(this.programId);
      	System.err.println("ERROR::PROGRAM::COMPILATION_FAILED\n" + infoLog);
			};
			
			GL20.glDeleteShader(vertex);
			GL20.glDeleteShader(fragment);
			
		} catch (IOException e) {
			System.err.println("Failed to read shader files");
		}
	}
	
	public void use() {
		GL20.glUseProgram(this.programId);
	}
	
	public void setBool(String name, boolean value) {
		int numericBool = value ? 1 : 0;
		GL20.glUniform1i(GL20.glGetUniformLocation(this.programId, name), numericBool);
	}
	
	public void setInt(String name, int value) {
		GL20.glUniform1i(GL20.glGetUniformLocation(this.programId, name), value);
	}
	
	public void setFloat(String name, float value) {
		GL20.glUniform1f(GL20.glGetUniformLocation(this.programId, name), value);
	}
}