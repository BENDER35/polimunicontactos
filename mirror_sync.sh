#!/bin/bash
# Script de mirror sincronización bidireccional entre GitHub y GitLab
# Este script sincroniza los cambios entre ambos repositorios

set -e

REPO_DIR="/home/bender/Descargas/paginas_amarillas_polimuni"
GITHUB_REMOTE="origin"
GITLAB_REMOTE="gitlab"

cd "$REPO_DIR" || exit 1

echo "=== Sincronizando mirror bidireccional ==="

# Obtener el nombre de la rama actual
CURRENT_BRANCH=$(git branch --show-current)
echo "Rama actual: $CURRENT_BRANCH"

# Función para empujar a un remote específico
push_to_remote() {
    local remote=$1
    echo "Empujando a $remote..."
    git push "$remote" "$CURRENT_BRANCH" 2>&1 | tail -5
}

# Sincronizar GitHub -> GitLab
if git remote | grep -q "$GITLAB_REMOTE"; then
    push_to_remote "$GITLAB_REMOTE"
    echo "✓ Gitlab sincronizado"
else
    echo "✗ Remote gitlab no configurado"
fi

# Sincronizar GitLab -> GitHub
if git remote | grep -q "$GITHUB_REMOTE"; then
    push_to_remote "$GITHUB_REMOTE"
    echo "✓ Github sincronizado"
else
    echo "✗ Remote github no configurado"
fi

echo "=== Sincronización completada ==="