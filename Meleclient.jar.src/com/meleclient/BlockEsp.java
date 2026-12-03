/*     */ package com.meleclient;
/*     */ 
/*     */ import java.util.ArrayList;
/*     */ import java.util.Arrays;
/*     */ import java.util.Comparator;
/*     */ import java.util.HashMap;
/*     */ import java.util.HashSet;
/*     */ import java.util.LinkedHashSet;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.PriorityQueue;
/*     */ import java.util.Properties;
/*     */ import java.util.Set;
/*     */ import java.util.stream.Collectors;
/*     */ import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents;
/*     */ import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
/*     */ import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
/*     */ import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
/*     */ import net.minecraft.class_2248;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_2806;
/*     */ import net.minecraft.class_2818;
/*     */ import net.minecraft.class_2826;
/*     */ import net.minecraft.class_2960;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_638;
/*     */ import net.minecraft.class_7923;
/*     */ 
/*     */ public final class BlockEsp {
/*     */   private static final int SEARCH_CHUNK_RADIUS = 20;
/*     */   private static final int SEARCH_RADIUS_BLOCKS = 320;
/*     */   private static final int MAX_RENDERED_BLOCKS = 4096;
/*     */   private static final int MAX_CACHED_MATCHES_PER_CHUNK = 4096;
/*     */   private static final int CHUNKS_PER_TICK = 8;
/*  38 */   private static final int[] COLORS = new int[] { -10166, -11675152, -45158, -9051227, -40350, -8741889, -23731, -1 };
/*     */ 
/*     */ 
/*     */   
/*  42 */   private static final String[] COLOR_NAMES = new String[] { "Amarelo", "Ciano", "Rosa", "Verde", "Vermelho", "Azul", "Laranja", "Branco" };
/*     */ 
/*     */ 
/*     */   
/*  46 */   private static volatile Set<class_2248> selectedBlocks = Set.of();
/*  47 */   private static volatile List<class_2338> foundPositions = List.of();
/*     */   
/*     */   private static volatile int colorIndex;
/*     */   private static boolean renderListDirty;
/*  51 */   private static final Map<Long, long[]> positionsByChunk = (Map)new HashMap<>();
/*  52 */   private static final Set<Long> scannedChunks = new HashSet<>();
/*     */   private static Object cachedLevel;
/*     */   private static boolean scanRequested = true;
/*  55 */   private static List<ChunkTarget> scanQueue = List.of();
/*     */   
/*     */   private static int scanCursor;
/*     */   
/*     */   private static int scanCenterChunkX;
/*     */   private static int scanCenterChunkZ;
/*     */   private static int scanCenterX;
/*     */   private static int scanCenterY;
/*     */   private static int scanCenterZ;
/*     */   private static int scanMinY;
/*     */   private static int scanMaxY;
/*     */   
/*     */   public static void initialize() {
/*  68 */     WorldRenderEvents.END_MAIN.register(BlockEsp::render);
/*  69 */     ClientTickEvents.END_CLIENT_TICK.register(BlockEsp::tick);
/*  70 */     ClientChunkEvents.CHUNK_UNLOAD.register((world, chunk) -> {
/*     */           if (world != cachedLevel) {
/*     */             return;
/*     */           }
/*     */           
/*     */           long key = chunkKey(Math.floorDiv(chunk.method_12004().method_8326(), 16), Math.floorDiv(chunk.method_12004().method_8328(), 16));
/*     */           
/*     */           positionsByChunk.remove(Long.valueOf(key));
/*     */           scannedChunks.remove(Long.valueOf(key));
/*     */           foundPositions = foundPositions.stream().filter(()).toList();
/*     */         });
/*  81 */     ClientChunkEvents.CHUNK_LOAD.register((world, chunk) -> {
/*     */           if (world != cachedLevel || !Features.BLOCK_ESP.enabled || selectedBlocks.isEmpty())
/*     */             return; 
/*     */           queueChunkScanIfNeeded(chunk);
/*     */         });
/*     */   }
/*  87 */   public static int selectedCount() { return selectedBlocks.size(); }
/*  88 */   public static boolean isSelected(class_2248 block) { return selectedBlocks.contains(block); }
/*  89 */   public static List<class_2248> allBlocks() { return class_7923.field_41175.method_10220().toList(); }
/*  90 */   public static int colorCount() { return COLORS.length; }
/*  91 */   public static int color(int index) { return COLORS[Math.floorMod(index, COLORS.length)]; }
/*  92 */   public static int selectedColor() { return color(colorIndex); }
/*  93 */   public static int colorIndex() { return colorIndex; } public static String colorName() {
/*  94 */     return COLOR_NAMES[Math.floorMod(colorIndex, COLOR_NAMES.length)];
/*     */   }
/*     */   public static void setColorIndex(int index) {
/*  97 */     colorIndex = Math.floorMod(index, COLORS.length);
/*  98 */     Config.save();
/*     */   }
/*     */   
/*     */   public static void toggleSelected(class_2248 block) {
/* 102 */     Set<class_2248> updated = new LinkedHashSet<>(selectedBlocks);
/* 103 */     if (!updated.add(block)) updated.remove(block); 
/* 104 */     selectedBlocks = Set.copyOf(updated);
/* 105 */     clearCache();
/* 106 */     requestScan();
/* 107 */     Config.save();
/*     */   }
/*     */   
/*     */   public static void clearSelection() {
/* 111 */     if (selectedBlocks.isEmpty())
/* 112 */       return;  selectedBlocks = Set.of();
/* 113 */     clearCache();
/* 114 */     requestScan();
/* 115 */     Config.save();
/*     */   }
/*     */   public static void requestScan() {
/* 118 */     scanRequested = true;
/*     */   }
/*     */   
/*     */   public static void onServerBlockUpdate(class_2338 position, class_2680 serverState) {
/* 122 */     class_310 mc = class_310.method_1551();
/* 123 */     if (!Features.BLOCK_ESP.enabled || mc.field_1687 == null || mc.field_1724 == null || cachedLevel != mc.field_1687 || selectedBlocks
/* 124 */       .isEmpty())
/*     */       return; 
/* 126 */     class_2338 playerPosition = mc.field_1724.method_24515();
/* 127 */     long dx = position.method_10263() - playerPosition.method_10263();
/* 128 */     long dz = position.method_10260() - playerPosition.method_10260();
/* 129 */     if (dx * dx + dz * dz > 102400L)
/*     */       return; 
/* 131 */     long key = chunkKey(Math.floorDiv(position.method_10263(), 16), Math.floorDiv(position.method_10260(), 16));
/* 132 */     long packed = position.method_10063();
/* 133 */     long[] cached = positionsByChunk.get(Long.valueOf(key));
/* 134 */     boolean present = false;
/* 135 */     if (cached != null) {
/* 136 */       for (long candidate : cached) {
/* 137 */         if (candidate == packed) {
/* 138 */           present = true;
/*     */           break;
/*     */         } 
/*     */       } 
/*     */     }
/* 143 */     boolean shouldBePresent = selectedBlocks.contains(serverState.method_26204());
/* 144 */     if (present == shouldBePresent)
/*     */       return; 
/* 146 */     if (shouldBePresent) {
/* 147 */       int oldLength = (cached == null) ? 0 : cached.length;
/* 148 */       if (oldLength >= 4096)
/* 149 */         return;  long[] updated = new long[oldLength + 1];
/* 150 */       if (oldLength > 0) System.arraycopy(cached, 0, updated, 0, oldLength); 
/* 151 */       updated[oldLength] = packed;
/* 152 */       positionsByChunk.put(Long.valueOf(key), updated);
/* 153 */     } else if (cached != null) {
/* 154 */       long[] updated = new long[cached.length - 1];
/* 155 */       int index = 0;
/* 156 */       for (long candidate : cached) { if (candidate != packed) updated[index++] = candidate;  }
/* 157 */        if (index == 0) { positionsByChunk.remove(Long.valueOf(key)); }
/* 158 */       else { positionsByChunk.put(Long.valueOf(key), Arrays.copyOf(updated, index)); }
/*     */     
/* 160 */     }  renderListDirty = true;
/*     */   }
/*     */   
/*     */   public static void loadOptions(Properties properties) {
/* 164 */     Set<class_2248> loaded = new LinkedHashSet<>();
/* 165 */     String serialized = properties.getProperty("block_esp.blocks", "");
/* 166 */     for (String rawId : serialized.split(",")) {
/* 167 */       String id = rawId.trim();
/* 168 */       if (!id.isEmpty()) {
/*     */         try {
/* 170 */           class_2960 identifier = class_2960.method_12829(id);
/* 171 */           if (identifier != null) { Objects.requireNonNull(loaded); class_7923.field_41175.method_17966(identifier).ifPresent(loaded::add); } 
/* 172 */         } catch (RuntimeException runtimeException) {}
/*     */       }
/*     */     } 
/* 175 */     selectedBlocks = Set.copyOf(loaded);
/*     */     try {
/* 177 */       colorIndex = Math.floorMod(Integer.parseInt(properties.getProperty("block_esp.color", "0")), COLORS.length);
/* 178 */     } catch (NumberFormatException ignored) {
/* 179 */       colorIndex = 0;
/*     */     } 
/* 181 */     clearCache();
/* 182 */     requestScan();
/*     */   }
/*     */ 
/*     */   
/*     */   public static void saveOptions(Properties properties) {
/* 187 */     Objects.requireNonNull(class_7923.field_41175);
/*     */ 
/*     */     
/* 190 */     String blockIds = selectedBlocks.stream().map(class_7923.field_41175::method_10221).map(class_2960::toString).sorted().collect(Collectors.joining(","));
/* 191 */     properties.setProperty("block_esp.blocks", blockIds);
/* 192 */     properties.setProperty("block_esp.color", Integer.toString(colorIndex));
/*     */   }
/*     */   
/*     */   public static String blockId(class_2248 block) {
/* 196 */     class_2960 id = class_7923.field_41175.method_10221(block);
/* 197 */     return (id == null) ? "" : id.toString();
/*     */   }
/*     */   
/*     */   private static void clearCache() {
/* 201 */     positionsByChunk.clear();
/* 202 */     scannedChunks.clear();
/* 203 */     foundPositions = List.of();
/* 204 */     scanQueue = List.of();
/* 205 */     scanCursor = 0;
/* 206 */     renderListDirty = false;
/*     */   }
/*     */   
/*     */   private static void tick(class_310 mc) {
/* 210 */     if (!Features.BLOCK_ESP.enabled || mc.field_1687 == null || mc.field_1724 == null || selectedBlocks.isEmpty()) {
/* 211 */       clearCache();
/* 212 */       cachedLevel = mc.field_1687;
/* 213 */       scanRequested = false;
/*     */       
/*     */       return;
/*     */     } 
/* 217 */     if (cachedLevel != mc.field_1687) {
/* 218 */       clearCache();
/* 219 */       cachedLevel = mc.field_1687;
/* 220 */       scanRequested = true;
/*     */     } 
/*     */     
/* 223 */     int playerChunkX = mc.field_1724.method_24515().method_10263() >> 4;
/* 224 */     int playerChunkZ = mc.field_1724.method_24515().method_10260() >> 4;
/* 225 */     if (Math.abs(playerChunkX - scanCenterChunkX) >= 10 || 
/* 226 */       Math.abs(playerChunkZ - scanCenterChunkZ) >= 10) {
/* 227 */       scanRequested = true;
/*     */     }
/*     */     
/* 230 */     if (renderListDirty) publishRenderList(); 
/* 231 */     if (scanRequested) beginScan(mc); 
/* 232 */     if (!scanQueue.isEmpty()) scanBatch(mc); 
/*     */   }
/*     */   
/*     */   private static void beginScan(class_310 mc) {
/* 236 */     scanRequested = false;
/* 237 */     if (mc.field_1687 == null || mc.field_1724 == null)
/* 238 */       return;  class_2338 playerPos = mc.field_1724.method_24515();
/* 239 */     scanCenterX = playerPos.method_10263();
/* 240 */     scanCenterY = playerPos.method_10264();
/* 241 */     scanCenterZ = playerPos.method_10260();
/* 242 */     scanCenterChunkX = Math.floorDiv(scanCenterX, 16);
/* 243 */     scanCenterChunkZ = Math.floorDiv(scanCenterZ, 16);
/*     */     
/* 245 */     scanMinY = mc.field_1687.method_31607();
/* 246 */     scanMaxY = mc.field_1687.method_31600() - 1;
/*     */     
/* 248 */     List<ChunkTarget> targets = new ArrayList<>(1681);
/* 249 */     Set<Long> wantedChunkKeys = new LinkedHashSet<>();
/* 250 */     int radiusSquared = 400;
/* 251 */     for (int dx = -20; dx <= 20; dx++) {
/* 252 */       for (int dz = -20; dz <= 20; dz++) {
/* 253 */         int distanceSquared = dx * dx + dz * dz;
/* 254 */         if (distanceSquared <= radiusSquared) {
/* 255 */           int chunkX = scanCenterChunkX + dx;
/* 256 */           int chunkZ = scanCenterChunkZ + dz;
/* 257 */           wantedChunkKeys.add(Long.valueOf(chunkKey(chunkX, chunkZ)));
/* 258 */           long key = chunkKey(chunkX, chunkZ);
/* 259 */           if (!scannedChunks.contains(Long.valueOf(key))) targets.add(new ChunkTarget(chunkX, chunkZ, distanceSquared)); 
/*     */         } 
/*     */       } 
/*     */     } 
/* 263 */     targets.sort(Comparator.comparingInt(ChunkTarget::distanceSquared));
/* 264 */     if (positionsByChunk.keySet().retainAll(wantedChunkKeys)) publishRenderList(); 
/* 265 */     scannedChunks.retainAll(wantedChunkKeys);
/* 266 */     scanQueue = targets;
/* 267 */     scanCursor = 0;
/* 268 */     if (scanQueue.isEmpty()) publishRenderList(); 
/*     */   }
/*     */   
/*     */   private static void scanBatch(class_310 mc) {
/* 272 */     if (mc.field_1687 == null)
/* 273 */       return;  Set<class_2248> selected = selectedBlocks;
/* 274 */     int end = Math.min(scanQueue.size(), scanCursor + 8);
/* 275 */     for (; scanCursor < end; scanCursor++) {
/* 276 */       ChunkTarget target = scanQueue.get(scanCursor);
/* 277 */       long key = chunkKey(target.x, target.z);
/*     */       
/* 279 */       class_2818 chunk = mc.field_1687.method_2935().method_2857(target.x, target.z, class_2806.field_12803, false);
/* 280 */       if (chunk != null) {
/*     */ 
/*     */         
/* 283 */         long[] hits = scanChunk(chunk, selected);
/* 284 */         if (hits.length == 0) { positionsByChunk.remove(Long.valueOf(key)); }
/* 285 */         else { positionsByChunk.put(Long.valueOf(key), hits); }
/* 286 */          scannedChunks.add(Long.valueOf(key));
/*     */       } 
/*     */     } 
/*     */     
/* 290 */     publishRenderList();
/* 291 */     if (scanCursor >= scanQueue.size()) {
/* 292 */       scanQueue = List.of();
/* 293 */       scanCursor = 0;
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void queueChunkScanIfNeeded(class_2818 chunk) {
/* 298 */     class_310 mc = class_310.method_1551();
/* 299 */     if (mc.field_1724 == null || mc.field_1687 == null)
/* 300 */       return;  int chunkX = Math.floorDiv(chunk.method_12004().method_8326(), 16);
/* 301 */     int chunkZ = Math.floorDiv(chunk.method_12004().method_8328(), 16);
/* 302 */     int centerX = Math.floorDiv(mc.field_1724.method_24515().method_10263(), 16);
/* 303 */     int centerZ = Math.floorDiv(mc.field_1724.method_24515().method_10260(), 16);
/* 304 */     int dx = chunkX - centerX;
/* 305 */     int dz = chunkZ - centerZ;
/* 306 */     if (dx * dx + dz * dz > 400)
/* 307 */       return;  long key = chunkKey(chunkX, chunkZ);
/* 308 */     if (scannedChunks.contains(Long.valueOf(key)))
/* 309 */       return;  for (int i = scanCursor; i < scanQueue.size(); i++) {
/* 310 */       ChunkTarget pending = scanQueue.get(i);
/* 311 */       if (pending.x == chunkX && pending.z == chunkZ)
/*     */         return; 
/* 313 */     }  List<ChunkTarget> queued = new ArrayList<>(scanQueue);
/* 314 */     queued.add(new ChunkTarget(chunkX, chunkZ, dx * dx + dz * dz));
/* 315 */     scanQueue = queued;
/*     */   }
/*     */   
/*     */   private static long[] scanChunk(class_2818 chunk, Set<class_2248> selected) {
/* 319 */     if (selected.isEmpty()) return new long[0]; 
/* 320 */     class_2826[] sections = chunk.method_12006();
/* 321 */     int minSectionY = Math.floorDiv(chunk.method_31607(), 16);
/* 322 */     List<Long> hits = new ArrayList<>();
/* 323 */     int radiusSquared = 102400;
/* 324 */     int baseX = chunk.method_12004().method_8326();
/* 325 */     int baseZ = chunk.method_12004().method_8328();
/*     */     
/* 327 */     for (int sectionIndex = 0; sectionIndex < sections.length; sectionIndex++) {
/* 328 */       int baseY = minSectionY + sectionIndex << 4;
/* 329 */       if (baseY + 15 >= scanMinY && baseY <= scanMaxY) {
/* 330 */         class_2826 section = sections[sectionIndex];
/* 331 */         if (section != null && !section.method_38292() && section
/* 332 */           .method_19523(state -> selected.contains(state.method_26204())))
/*     */         {
/* 334 */           for (int x = 0; x < 16; x++) {
/* 335 */             int worldX = baseX + x;
/* 336 */             int dx = worldX - scanCenterX;
/* 337 */             for (int z = 0; z < 16; z++) {
/* 338 */               int worldZ = baseZ + z;
/* 339 */               int dz = worldZ - scanCenterZ;
/* 340 */               if (dx * dx + dz * dz <= radiusSquared)
/* 341 */                 for (int y = 0; y < 16; y++) {
/* 342 */                   int worldY = baseY + y;
/* 343 */                   if (worldY >= scanMinY && worldY <= scanMaxY) {
/* 344 */                     class_2680 state = section.method_12254(x, y, z);
/* 345 */                     if (!state.method_26215() && selected.contains(state.method_26204())) {
/* 346 */                       hits.add(Long.valueOf(class_2338.method_10064(worldX, worldY, worldZ)));
/* 347 */                       if (hits.size() >= 4096)
/* 348 */                         return toLongArray(hits); 
/*     */                     } 
/*     */                   } 
/*     */                 }  
/*     */             } 
/*     */           }  } 
/*     */       } 
/* 355 */     }  return toLongArray(hits);
/*     */   }
/*     */   
/*     */   private static long[] toLongArray(List<Long> hits) {
/* 359 */     long[] packed = new long[hits.size()];
/* 360 */     for (int i = 0; i < hits.size(); ) { packed[i] = ((Long)hits.get(i)).longValue(); i++; }
/* 361 */      return packed;
/*     */   }
/*     */   
/*     */   private static void publishRenderList() {
/* 365 */     long total = 0L;
/* 366 */     for (long[] positions : positionsByChunk.values()) total += positions.length; 
/* 367 */     if (total == 0L) {
/* 368 */       foundPositions = List.of();
/* 369 */       renderListDirty = false;
/*     */       
/*     */       return;
/*     */     } 
/* 373 */     Comparator<class_2338> nearestFirst = Comparator.comparingLong(BlockEsp::distanceFromScanCenterSquared);
/* 374 */     List<class_2338> visible = new ArrayList<>((int)Math.min(total, 4096L));
/* 375 */     if (total <= 4096L) {
/* 376 */       for (long[] positions : positionsByChunk.values()) {
/* 377 */         for (long packed : positions) visible.add(class_2338.method_10092(packed));
/*     */       
/*     */       } 
/*     */     } else {
/* 381 */       PriorityQueue<class_2338> nearest = new PriorityQueue<>(4096, nearestFirst.reversed());
/* 382 */       for (long[] positions : positionsByChunk.values()) {
/* 383 */         for (long packed : positions) {
/* 384 */           class_2338 position = class_2338.method_10092(packed);
/* 385 */           if (nearest.size() < 4096) { nearest.add(position); }
/* 386 */           else if (nearestFirst.compare(position, nearest.peek()) < 0)
/* 387 */           { nearest.poll();
/* 388 */             nearest.add(position); }
/*     */         
/*     */         } 
/*     */       } 
/* 392 */       visible.addAll(nearest);
/* 393 */       visible.sort(nearestFirst);
/*     */     } 
/* 395 */     foundPositions = List.copyOf(visible);
/* 396 */     renderListDirty = false;
/*     */   }
/*     */   
/*     */   private static long distanceFromScanCenterSquared(class_2338 position) {
/* 400 */     long dx = (position.method_10263() - scanCenterX);
/* 401 */     long dy = (position.method_10264() - scanCenterY);
/* 402 */     long dz = (position.method_10260() - scanCenterZ);
/* 403 */     return dx * dx + dy * dy + dz * dz;
/*     */   }
/*     */   
/*     */   private static long chunkKey(int x, int z) {
/* 407 */     return x << 32L | z & 0xFFFFFFFFL;
/*     */   }
/*     */   
/*     */   private static void render(WorldRenderContext context) {
/* 411 */     if (!Features.BLOCK_ESP.enabled || foundPositions.isEmpty())
/* 412 */       return;  class_310 mc = class_310.method_1551();
/* 413 */     if (mc.field_1687 == null || mc.field_1724 == null || mc.field_1773 == null)
/* 414 */       return;  class_243 camera = mc.field_1773.method_19418().method_71156();
/* 415 */     int outlineColor = selectedColor();
/* 416 */     for (class_2338 position : foundPositions)
/* 417 */       EntityEsp.drawBlockOutline(context, position, camera, outlineColor); 
/*     */   }
/*     */   private static final class ChunkTarget extends Record { private final int x; private final int z; private final int distanceSquared;
/*     */     
/* 421 */     private ChunkTarget(int x, int z, int distanceSquared) { this.x = x; this.z = z; this.distanceSquared = distanceSquared; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/meleclient/BlockEsp$ChunkTarget;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #421	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/* 421 */       //   0	7	0	this	Lcom/meleclient/BlockEsp$ChunkTarget; } public int x() { return this.x; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/meleclient/BlockEsp$ChunkTarget;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #421	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/meleclient/BlockEsp$ChunkTarget; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/meleclient/BlockEsp$ChunkTarget;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #421	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/meleclient/BlockEsp$ChunkTarget;
/* 421 */       //   0	8	1	o	Ljava/lang/Object; } public int z() { return this.z; } public int distanceSquared() { return this.distanceSquared; }
/*     */      }
/*     */ 
/*     */ }


/* Location:              D:\Meleclient.jar!\com\meleclient\BlockEsp.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */