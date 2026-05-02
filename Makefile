# --- Configuration ---
SRC = src
TESTS = tests
CLASSES = classes
DOCS = docs

JUNIT_JAR = junit-console.jar

# ======================================
# Cibles
# ======================================

all: clean runtests doc jar

clean:
	rm -rf $(CLASSES) $(DOCS) livrable4a.jar livrable4b.jar
	@echo "Nettoyage effectué."

# Compilation : on compile src ET tests vers le dossier classes
compile:
	mkdir -p $(CLASSES)

	javac -d $(CLASSES) -cp ".:$(JUNIT_JAR)" $$(find $(SRC) -name "*.java") $$(find $(TESTS) -name "*.java")


	@echo "Compilation terminée (Sources + Tests)."

# Exécution des tests : 
runtests: compile
	@echo "--- Recherche et exécution automatique des tests ---"
	java -jar $(JUNIT_JAR) execute --class-path $(CLASSES) --scan-class-path

# Documentation : ajout de -sourcepath pour que javadoc trouve les packages
doc:
	mkdir -p $(DOCS)
	javadoc -d $(DOCS) -sourcepath $(SRC) -cp ".:$(JUNIT_JAR)" -subpackages ballon:board:cell:tower
	@echo "Documentation générée dans le dossier $(DOCS)."

# Création des JARs
jar: compile
	@echo "--- Création des livrables ---"
	# livrable4a : code métier uniquement (on exclut les tests du JAR)
	jar cvf livrable4a.jar -C $(CLASSES) .
	# livrable4b : copie ou version avec tests
	cp livrable4a.jar livrable4b.jar
	@echo "JARs créés : livrable4a.jar et livrable4b.jar"

.PHONY: all clean compile runtests doc jar