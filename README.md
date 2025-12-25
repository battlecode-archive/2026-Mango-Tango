**PROJECT STRUCTURE**
1. Bot code is mostly in jinja code inside templates/
2. generator/ contains python code that generates Java code.
3. java/ contains the battlecode scaffold and generated code.
4. tester/ contains python code that tests the bot against previous versions.

**COMPILING**
1. apt install python3-jinja2
2. pip install uv
3. make all
4. make test


```make test BASELINE=examplefuncsplayer```
