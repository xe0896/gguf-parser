package ggufparser.domain;

import java.io.DataInputStream;
import java.io.IOException;

import ggufparser.gguf.GGUF;
import ggufparser.gguf.GGUF.metadataValueType;
import ggufparser.stream.StreamHandler;

class Values {
   abstract class Value {
      public final GGUF.metadataValueType type;

      Value(metadataValueType type) {
         this.type = type;
      }

      public static Value parse(DataInputStream in) throws IOException {
         int id = StreamHandler.readInt(in);
         return switch(id) {
            case 0 -> new uint8(in, id);
            case 1 -> new int8(in, id);
            case 2 -> new uint16(in, id);
            case 3 -> new int16(in, id);
            case 4 -> new uint32(in, id);
            case 5 -> new int32(in, id);
            case 6 -> new float32(in, id);
            case 7 -> new bool(in. id);
            case 8 -> new string(in, id);
            case 9 -> new array(in, id);
            case 10 -> new uint64(in, id);
            case 11 -> new int64(in, id);
            case 12 -> new float(in, id);
            default -> throw new IllegalArgumentException(String.format("Received incorrect id: %d", id));
         };
      }
   }

   class uint8 extends Value {
      public final int value;

      uint8(DataInputStream in, int id) throws IOException {
         super(GGUF.fromId(id));
         this.value = StreamHandler.readUnsignedByte(in);
      }
   }

   class int8 extends Value {
      public final byte value;

      int8(DataInputStream in, int id) throws IOException {
         super(GGUF.fromId(id));
         this.value = StreamHandler.readByte(in);
      }
   }

   class uint16 extends Value {
      public final int value;

      uint16(DataInputStream in, int id) throws IOException {
         super(GGUF.fromId(id));
         this.value = StreamHandler.readUnsignedShort(in);
      }
   }

   class int16 extends Value {
      public final int value;

      int16(DataInputStream in, int id) throws IOException {
         super(GGUF.fromId(id));
         this.value = StreamHandler.readShort(in);
      }
   }

   class uint32 extends Value {
      public final long value;

      uint32(DataInputStream in, int id) throws IOException {
         super(GGUF.fromId(id));
         this.value = StreamHandler.readUnsignedInt(in);
      }
   }

   class int32 extends Value {
      public final int value;

      int32(DataInputStream in, int id) throws IOException {
         super(GGUF.fromId(id));
         this.value = StreamHandler.readInt(in);
      }
   }

   class float32 extends Value {
      public final float value;

      float32(DataInputStream in, int id) throws IOException {
         super(GGUF.fromId(id));
         this.value = StreamHandler.read32Float(in);
      }
   }

   class bool extends Value {
      public final boolean value;

      bool(DataInputStream in, int id) throws IOException {
         super(GGUF.fromId(id));
         byte b = StreamHandler.readByte(in);
         if (b == 0) {
            this.value = false;
         } else if (b == 1) {
            this.value = true;
         } else {
            throw new IllegalArgumentException("Expected true or false (1 or 0)");
         }
      }
   }

   class string extends Value {
      public final String value;

      string(DataInputStream in, int id) throws IOException {
         super(GGUF.fromId(id));
         this.value = StreamHandler.readString(in);
      }
   }

   class array extends Value {
      public final boolean value;

      array(DataInputStream in, int id) throws IOException {
         super(GGUF.fromId(id));
         int elemType = StreamHandler.readInt(in);
         long len = StreamHandler.readLong(in);

         for (int i = 0; i < len; i++) {

         }
      }
   }

   class uint64 extends Value {
      public final long value;

      uint64(DataInputStream in, int id) throws IOException {
         super(GGUF.fromId(id));
         // When reading we do Long.toUnsignedString
         this.value = StreamHandler.readLong(in);
      }
   }

   class int64 extends Value {
      public final long value;

      int64(DataInputStream in, int id) throws IOException {
         super(GGUF.fromId(id));
         this.value = StreamHandler.readLong(in);
      }
   }

   class float64 extends Value {
      public final double value;

      float64(DataInputStream in, int id) throws IOException {
         super(GGUF.fromId(id));
         this.value = StreamHandler.read64Float(in);
      }
   }
}
