# TermuPy

TermuPy is a Python code editor for Android that uses Termux to run Python projects. It is adapted from [RainbowC0/TermuC](https://github.com/RainbowC0/TermuC) and keeps its Android editor, file browser, completion panel, and Termux command integration.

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

TermuPy is based on TermuC by RainbowC0 and retains the upstream license and notices in `LICENSE.md`. The embedded CodeEditor library retains its original copyright and Apache 2.0 notices.
