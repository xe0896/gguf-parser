package ggufparser;

import java.io.DataInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

import ggufparser.gguf.GGUF;
import ggufparser.stream.StreamHandler;

public class Parser {
   private static final String MODEL_NAME = "llama2.c-stories15M-Q2_K.gguf";
   private static final Path RESOURCES = Path.of("src", "main", "resources");
   private static final int GGUF_MAGIC = 1179993927;
   private static final Map<Integer, GGUF.metadataValueType> valueMap = new HashMap<>();

   record Header(int magic, int version, long tensorCount, long metadataKvCount) {
      static Header parseHeader(DataInputStream in) throws IOException {
         int magic = StreamHandler.readInt(in); // 4 bytes
         if (magic != GGUF_MAGIC)
            throw new IllegalArgumentException("Unknown file format provided");

         int version = StreamHandler.readInt(in); // 4 bytes
         long tensorCount = StreamHandler.readLong(in); // 8 bytes
         long metadataKvCount = StreamHandler.readLong(in); // 8 bytes

         return new Header(magic, version, tensorCount, metadataKvCount);
      }
   }

   public static void main(String[] args) throws IOException {

      try (DataInputStream in = new DataInputStream(new FileInputStream(RESOURCES.resolve(MODEL_NAME).toFile()))) {
         Header header = Header.parseHeader(in);

         System.out.println(header);

         // GGUF JSON format is always a String key first, but before a 8 byte len of this string is prefixed of it
         // Values are embedded 0..12

         for (int i = 0; i < header.metadataKvCount(); i++) {
            // Amount of keys is denoted by metadataKvCount so iterate up to that

            String key = StreamHandler.readString(in);
            int id = StreamHandler.readInt(in);

            switch (id) {
               case 0:
            }
         }
      }
   }
}
