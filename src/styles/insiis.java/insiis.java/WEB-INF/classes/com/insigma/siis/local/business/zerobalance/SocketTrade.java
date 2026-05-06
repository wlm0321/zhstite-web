/*     */ package WEB.com.insigma.siis.local.business.zerobalance;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.siis.local.business.zerobalance.ITrade;
/*     */ import com.insigma.siis.local.business.zerobalance.TradeConfig;
/*     */ import java.io.BufferedReader;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.io.InputStreamReader;
/*     */ import java.io.OutputStream;
/*     */ import java.io.PrintWriter;
/*     */ import java.io.UnsupportedEncodingException;
/*     */ import java.net.Socket;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class SocketTrade
/*     */   implements ITrade
/*     */ {
/*     */   private static TradeConfig config;
/*  28 */   private PrintWriter out = null;
/*     */ 
/*     */ 
/*     */   
/*  32 */   private BufferedReader in = null;
/*     */ 
/*     */ 
/*     */   
/*  36 */   protected Socket socket = null;
/*  37 */   OutputStream outputStream = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private final void socketClose() throws AppException {
/*  45 */     if (this.socket != null) {
/*     */       try {
/*  47 */         this.socket.close();
/*  48 */       } catch (IOException e) {
/*  49 */         throw new AppException("鍏抽棴Socket杩炴帴鏃禝O寮傚父锛?, e);
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public Object send(String param) throws AppException {
/*  56 */     if (config == null) {
/*  57 */       config = new TradeConfig();
/*     */     }
/*  59 */     return send(param, config);
/*     */   }
/*     */   
/*     */   public Object sends(String param, TradeConfig config) throws AppException {
/*  63 */     String receive = null;
/*     */     try {
/*  65 */       if (this.socket == null) {
/*     */         try {
/*  67 */           this.socket = new Socket(config.getIP(), config.getPort());
/*  68 */         } catch (Exception e) {
/*  69 */           socketClose();
/*  70 */           throw new AppException("鍙戣捣Socket浜ゆ槗璇锋眰澶辫触锛岃涓庣郴缁熺鐞嗗憳鑱旂郴锛?, e);
/*     */         } 
/*     */       }
/*  73 */       this.out = new PrintWriter(this.socket.getOutputStream());
/*  74 */       this.out.println(param);
/*  75 */       this.out.flush();
/*  76 */       this.in = new BufferedReader(new InputStreamReader(this.socket.getInputStream()));
/*  77 */       receive = this.in.readLine();
/*     */     
/*     */     }
/*  80 */     catch (Exception e) {
/*  81 */       throw new AppException(e.getMessage(), e);
/*     */     } finally {
/*  83 */       socketClose();
/*  84 */       this.out.close();
/*  85 */       if (this.in != null) {
/*     */         try {
/*  87 */           this.in.close();
/*  88 */         } catch (Exception e) {
/*  89 */           throw new AppException("璇诲彇浜ゆ槗杩斿洖鍊兼椂鍙戠敓浜嗗紓甯革紒", e);
/*     */         } 
/*     */       }
/*     */     } 
/*  93 */     return receive;
/*     */   }
/*     */ 
/*     */   
/*     */   public Object sends(String param) throws AppException {
/*  98 */     if (config == null) {
/*  99 */       config = new TradeConfig();
/*     */     }
/* 101 */     return send(param, config);
/*     */   }
/*     */   
/*     */   public Object send(String param, TradeConfig config) throws AppException {
/* 105 */     String receive = null;
/*     */     try {
/* 107 */       if (this.socket == null) {
/*     */         try {
/* 109 */           this.socket = new Socket(config.getIP(), config.getPort());
/* 110 */         } catch (Exception e) {
/* 111 */           socketClose();
/* 112 */           throw new AppException("鍙戣捣Socket浜ゆ槗璇锋眰澶辫触锛岃涓庣郴缁熺鐞嗗憳鑱旂郴锛?, e);
/*     */         } 
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 126 */       this.outputStream = this.socket.getOutputStream();
/* 127 */       byte[] contentBytes = param.getBytes();
/*     */       
/* 129 */       int contentLen = contentBytes.length;
/*     */       
/* 131 */       int sendBufferSize = 1024;
/* 132 */       int buffersNum = contentLen / sendBufferSize;
/* 133 */       int remainBytesNum = contentLen % sendBufferSize;
/*     */       
/* 135 */       byte[] bufferBytes = (byte[])null;
/*     */       
/* 137 */       for (int i = 0; i < buffersNum; i++) {
/* 138 */         bufferBytes = new byte[sendBufferSize];
/* 139 */         System.arraycopy(contentBytes, i * sendBufferSize, bufferBytes, 0, sendBufferSize);
/* 140 */         this.outputStream.write(bufferBytes);
/* 141 */         this.outputStream.flush();
/*     */       } 
/*     */       
/* 144 */       if (remainBytesNum > 0) {
/* 145 */         bufferBytes = new byte[remainBytesNum];
/* 146 */         System.arraycopy(contentBytes, buffersNum * sendBufferSize, bufferBytes, 0, remainBytesNum);
/* 147 */         this.outputStream.write(bufferBytes);
/* 148 */         this.outputStream.flush();
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 155 */       InputStream inputStream = this.socket.getInputStream();
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 160 */       int maxSTOW = 400;
/* 161 */       int maxSST = 50;
/* 162 */       int sleepTimeOnWait = 0;
/* 163 */       int receiveHeadLen = 10;
/*     */       
/* 165 */       inputStream = this.socket.getInputStream();
/* 166 */       int len = 0;
/* 167 */       while ((len = inputStream.available()) > 0) {
/* 168 */         if (sleepTimeOnWait >= maxSTOW) {
/* 169 */           String message = "绛夊緟杩斿洖淇℃伅瓒呰繃鏈€澶х瓑寰呮椂闂? + ((maxSTOW * maxSST) / 1000.0D) + "绉?";
/*     */ 
/*     */           
/*     */           continue;
/*     */         } 
/*     */ 
/*     */         
/* 176 */         Thread.sleep(maxSST);
/* 177 */         sleepTimeOnWait++;
/*     */       } 
/*     */ 
/*     */       
/* 181 */       byte[] headBytes = new byte[receiveHeadLen];
/* 182 */       int readFlag = inputStream.read(headBytes);
/* 183 */       if (readFlag == -1 || readFlag != receiveHeadLen) {
/* 184 */         String message = "璇诲彇鍗佷綅鎶ユ枃闀垮害澶辫触";
/* 185 */         Exception e = null;
/* 186 */         throw new AppException(message, e);
/*     */       } 
/* 188 */       String receiveLenStr = null;
/*     */       try {
/* 190 */         receiveLenStr = new String(headBytes, "UTF-8");
/* 191 */       } catch (UnsupportedEncodingException e) {
/* 192 */         System.out.println(e.toString());
/* 193 */         throw new AppException("瀛楃涓叉牸寮忚浆鍖栭敊璇?);
/*     */       } 
/* 195 */       int receiveLen = Integer.parseInt(receiveLenStr.trim());
/* 196 */       byte[] receiveContentBytes = (byte[])null;
/*     */       
/* 198 */       int index = 0;
/* 199 */       int actuallyLen = 0;
/* 200 */       if (receiveLen > 0) {
/* 201 */         receiveContentBytes = new byte[receiveLen];
/* 202 */         while (index < receiveLen) {
/* 203 */           byte tmpByte = (byte)inputStream.read();
/* 204 */           if (tmpByte == -1) {
/*     */             break;
/*     */           }
/* 207 */           receiveContentBytes[index] = tmpByte;
/* 208 */           index++;
/* 209 */           actuallyLen++;
/*     */         } 
/*     */       } 
/*     */       
/* 213 */       if (actuallyLen < receiveLen) {
/* 214 */         byte[] actuallyBytes = new byte[actuallyLen];
/* 215 */         System.arraycopy(receiveContentBytes, 0, actuallyBytes, 0, actuallyLen);
/* 216 */         receiveContentBytes = actuallyBytes;
/*     */       } 
/*     */       
/*     */       try {
/* 220 */         receive = new String(receiveContentBytes, "UTF-8");
/* 221 */       } catch (UnsupportedEncodingException e) {
/* 222 */         System.out.println(e.toString());
/* 223 */         throw new AppException("瀛楃涓叉牸寮忚浆鍖栭敊璇?);
/*     */       }
/*     */     
/*     */     }
/* 227 */     catch (Exception e) {
/* 228 */       throw new AppException(e.getMessage(), e);
/*     */     } finally {
/* 230 */       socketClose();
/*     */       try {
/* 232 */         if (this.outputStream != null) {
/* 233 */           this.outputStream.close();
/*     */         }
/*     */       }
/* 236 */       catch (IOException e1) {
/*     */         
/* 238 */         e1.printStackTrace();
/*     */       } 
/* 240 */       if (this.in != null) {
/*     */         try {
/* 242 */           this.in.close();
/* 243 */         } catch (Exception e) {
/* 244 */           throw new AppException("璇诲彇浜ゆ槗杩斿洖鍊兼椂鍙戠敓浜嗗紓甯革紒", e);
/*     */         } 
/*     */       }
/*     */     } 
/* 248 */     return receive;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\zerobalance\SocketTrade.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
