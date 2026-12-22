package ggufparser.gguf;

import java.util.HashMap;
import java.util.Map;

public class GGUF {
   public static final Map<Integer, metadataValueType> valueMap = new HashMap<>();

   public GGUF() {
      valueMap.put(0, metadataValueType.GGUF_METADATA_VALUE_TYPE_UINT8);
      valueMap.put(1, metadataValueType.GGUF_METADATA_VALUE_TYPE_INT8);
      valueMap.put(2, metadataValueType.GGUF_METADATA_VALUE_TYPE_UINT16);
      valueMap.put(3, metadataValueType.GGUF_METADATA_VALUE_TYPE_INT16);
      valueMap.put(4, metadataValueType.GGUF_METADATA_VALUE_TYPE_UINT32);
      valueMap.put(5, metadataValueType.GGUF_METADATA_VALUE_TYPE_INT32);
      valueMap.put(6, metadataValueType.GGUF_METADATA_VALUE_TYPE_FLOAT32);
      valueMap.put(7, metadataValueType.GGUF_METADATA_VALUE_TYPE_BOOL);
      valueMap.put(8, metadataValueType.GGUF_METADATA_VALUE_TYPE_STRING);
      valueMap.put(9, metadataValueType.GGUF_METADATA_VALUE_TYPE_ARRAY);
      valueMap.put(10, metadataValueType.GGUF_METADATA_VALUE_TYPE_UINT64);
      valueMap.put(11, metadataValueType.GGUF_METADATA_VALUE_TYPE_INT64);
      valueMap.put(12, metadataValueType.GGUF_METADATA_VALUE_TYPE_FLOAT64);
   }

   public static metadataValueType fromId(int id) {
      return valueMap.get(id);
   }

   public enum metadataValueType {
      // The value is a 8-bit unsigned integer.
      GGUF_METADATA_VALUE_TYPE_UINT8,
      // The value is a 8-bit signed integer.
      GGUF_METADATA_VALUE_TYPE_INT8,
      // The value is a 16-bit unsigned little-endian integer.
      GGUF_METADATA_VALUE_TYPE_UINT16,
      // The value is a 16-bit signed little-endian integer.
      GGUF_METADATA_VALUE_TYPE_INT16,
      // The value is a 32-bit unsigned little-endian integer.
      GGUF_METADATA_VALUE_TYPE_UINT32,
      // The value is a 32-bit signed little-endian integer.
      GGUF_METADATA_VALUE_TYPE_INT32,
      // The value is a 32-bit IEEE754 floating point number.
      GGUF_METADATA_VALUE_TYPE_FLOAT32,
      // The value is a boolean.
      // 1-byte value where 0 is false and 1 is true.
      // Anything else is invalid, and should be treated as either the model being invalid or the reader being buggy.
      GGUF_METADATA_VALUE_TYPE_BOOL,
      // The value is a UTF-8 non-null-terminated string, with length prepended.
      GGUF_METADATA_VALUE_TYPE_STRING,
      // The value is an array of other values, with the length and type prepended.
      // Arrays can be nested, and the length of the array is the number of elements in the array, not the number of bytes.
      GGUF_METADATA_VALUE_TYPE_ARRAY,
      // The value is a 64-bit unsigned little-endian integer.
      GGUF_METADATA_VALUE_TYPE_UINT64,
      // The value is a 64-bit signed little-endian integer.
      GGUF_METADATA_VALUE_TYPE_INT64,
      // The value is a 64-bit IEEE754 floating point number.
      GGUF_METADATA_VALUE_TYPE_FLOAT64
   }

}
