# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Repository Overview
This appears to be an experimental workspace with minimal current contents. The primary file present is `models.env` which contains environment variable configurations for various AI models used with Claude Code.

## Common Development Commands
Since this is an experimental workspace with no established build system yet, common commands would typically include:

- **Environment setup**: Source the models.env file to configure AI model preferences
  ```bash
  source models.env
  ```

- **Model configuration**: The models.env file exports variables for:
  - ANTHROPIC_DEFAULT_OPUS_MODEL
  - ANTHROPIC_DEFAULT_SONNET_MODEL
  - ANTHROPIC_DEFAULT_HAIKU_MODEL
  - CLAUDE_CODE_SUBAGENT_MODEL

## Code Structure
Currently, this repository contains:
- `models.env`: Environment variable configuration for AI model selection

When actual code is added to this workspace, future instances of Claude Code should:
1. First examine the models.env file to understand the configured AI models
2. Establish standard project structure based on the type of project being developed
3. Create appropriate build, test, and linting scripts as needed

## Getting Started
To begin development in this workspace:
1. Review models.env to understand current AI model configuration
2. Establish project structure appropriate for your intended technology stack
3. Create standard development scripts (build, test, lint) as your project evolves