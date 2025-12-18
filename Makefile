###
# Based on Om Nom's Makefile
# https://github.com/CyrilSharma/Battlecode2025/blob/main/MakeFile
###

TEMPLATE_DIR := templates
HELPERS_DIR := helpers
OUTPUT_DIR := java/src/current

# Python script for processing
JINJA_SCRIPT := generator/jinja.py

# Python script for testing
TEST_SCRIPT := tester/tester.py

# Find all .java.j2 files in the template directory
TEMPLATES := $(wildcard $(TEMPLATE_DIR)/*.java.j2)

# Define corresponding output .java files in the output directory
OUTPUTS := $(patsubst $(TEMPLATE_DIR)/%.java.j2, $(OUTPUT_DIR)/%.java, $(TEMPLATES))


# DEPS includes the Python script and all helper files
DEPS := $(JINJA_SCRIPT)

# Location for battlecode sources
BATTLECODE_SOURCES_DIR := sources/

# The current battlecode version
BATTLECODE_VERSION := engine.3.1.2

# Default mode (debug)
MODE := False

# Default target
all: $(OUTPUTS)

# Prod target (False for debug, True for production)
prod: MODE := False
prod: $(OUTPUTS)

# Rule to generate .java files
$(OUTPUT_DIR)/%.java: $(TEMPLATE_DIR)/%.java.j2 $(DEPS)
	mkdir -p $(OUTPUT_DIR)
	rm -f $@
	uv run $(JINJA_SCRIPT) --input $< --output $@ --prod $(MODE)
	chmod 444 $@

MAP_FILE ?= maps.txt

# local or modal
TEST_MODE ?= local


# Run modal resources
test: all
	uv run python $(TEST_SCRIPT) --mode $(TEST_MODE) --team1=current --team2=$(BASELINE) --mapfile=$(MAP_FILE)

compile: all
	cd java && ./gradlew run -PteamA=current -PteamB=examplefuncsplayer

pullMatches:
	uv run modal volume get battlecode-vol / tester/matches --force

clone: all
	sh clone.sh $(BASELINE)

zip: all
	cd java && ./gradlew zipForSubmit

# Update battlecode sources
update:
	cd java && ./gradlew update
	
clean:
	rm -rf $(OUTPUT_DIR)