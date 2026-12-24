package ggufparser.stream;

import java.io.DataInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class StreamHandler {
   // On disk (GGUF file) is stored in little-endian, something like 38 00 00 00 00..
   // seen in little-endian would be huge, big endian would swap to make it .. 00 00 00 00 38
   // make it the actual value we want
   public static long readLong(DataInputStream in) throws IOException {
      return Long.reverseBytes(in.readLong());
   }

   public static float read32Float(DataInputStream in) throws IOException {
      return Float.intBitsToFloat(readInt(in));
   }

   public static double read64Float(DataInputStream in) throws IOException {
      return Double.longBitsToDouble(readLong(in));
   }

   public static int readUnsignedByte(DataInputStream in) throws IOException {
      return in.readUnsignedByte();
   }

   public static byte readByte(DataInputStream in) throws IOException {
      return in.readByte();
   }

   public static long readUnsignedInt(DataInputStream in) throws IOException {
      return Integer.toUnsignedLong(Integer.reverseBytes(in.readInt()));
   }

   // gguf is little endian so we do .reverseBytes
   public static int readInt(DataInputStream in) throws IOException {
      return Integer.reverseBytes(in.readInt());
   }

   public static int readUnsignedShort(DataInputStream in) throws IOException {
      return Short.toUnsignedInt(Short.reverseBytes(in.readShort()));
   }

   public static int readShort(DataInputStream in) throws IOException {
      return Short.reverseBytes(in.readShort());
   }

   public static String readString(DataInputStream in) throws IOException {
      long stringLength = readLong(in);
      String string = new String(in.readNBytes((int) stringLength), StandardCharsets.UTF_8);
      return string;
   }
}
