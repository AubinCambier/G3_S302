import os
from pathlib import Path
import shutil

def create_token_context(src_dir: str):
    """
    Prend un repertoire src_dir et cree un dossier frere 'token_context'
    qui contient la meme arborescence mais uniquement les fichiers .java,
    renommes en .txt avec le meme contenu.
    """
    src_path = Path(src_dir).resolve()
    if not src_path.is_dir():
        raise ValueError(f"{src_path} n'est pas un repertoire valide")

    # Dossier frere: parent / token_context
    dest_root = src_path.parent / "token_context"
    dest_root.mkdir(exist_ok=True)

    # Parcours de tous les .java
    for java_file in src_path.rglob("*.java"):
        # Chemin relatif par rapport au repertoire source
        rel_path = java_file.relative_to(src_path)

        # Nouveau chemin dans token_context, mais extension .txt
        dest_file = dest_root / rel_path
        dest_file = dest_file.with_suffix(".txt")

        # Creation des dossiers parents si besoin
        dest_file.parent.mkdir(parents=True, exist_ok=True)

        # Copie du contenu texte
        with java_file.open("r", encoding="utf-8") as f_src:
            content = f_src.read()

        with dest_file.open("w", encoding="utf-8") as f_dest:
            f_dest.write(content)

        print(f"Copie: {java_file} -> {dest_file}")

if __name__ == "__main__":
    # Exemple: remplace "./mon_projet" par ton chemin
    create_token_context("../labyrinthe")
