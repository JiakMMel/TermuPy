# TermuPy

TermuPy is a Python code editor for Android that uses Termux to run Python projects. It includes an Android code editor, file browser, completion panel, and Termux command integration.

## Features

- Python syntax highlighting for `.py` and `.pyw` files
- Python language server support through `python-lsp-server` (`pylsp`)
- Completion, diagnostics, formatting, go to definition, rename, and code actions provided by the language server
- Run Python files and project templates through Termux
- Project and file browser with Python file icons

## Requirements

- Android
- Termux installed from a supported source
- Python and `python-lsp-server` installed in Termux

Use the app's **Initialize Termux** action to grant the required Termux permissions and install Python plus `python-lsp-server`. If you install Termux from a different source than the app, Android may reject the command permission until both apps use a compatible signing source.

## License and credits

This project retains the original upstream copyright notices and applicable license terms in `LICENSE.md`. The embedded CodeEditor library retains its original copyright and Apache 2.0 notices.
