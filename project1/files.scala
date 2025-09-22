//> using dep com.lihaoyi::os-lib:0.11.3   
// using is a directive for the compiler to use the os-lib library
// a dedicated syntax that can be embedded in any .scala file.

def filesByExtension(
  extension: String,
  dir: os.Path = os.pwd): Seq[os.Path] =
    os.walk(dir).filter { f =>
      f.last.endsWith(s".$extension") && os.isFile(f)
    }

// scala-cli compile . to compile the project where (.) means the current directory