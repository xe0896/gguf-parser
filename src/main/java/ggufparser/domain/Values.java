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
}
