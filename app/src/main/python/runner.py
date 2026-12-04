import contextlib
import io
import traceback

def run_code(source):
    output = io.StringIO()
    scope = {"__name__": "__main__"}
    try:
        with contextlib.redirect_stdout(output), contextlib.redirect_stderr(output):
            exec(compile(source, "<brainverse>", "exec"), scope, scope)
    except Exception:
        traceback.print_exc(file=output)
    result = output.getvalue()
    return result if result.strip() else "Program finished with no output."
