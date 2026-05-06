/*     */ package WEB.com.insigma.siis.local.business.zerobalance;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.siis.local.business.zerobalance.SocketHandleBS;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.io.OutputStream;
/*     */ import java.io.UnsupportedEncodingException;
/*     */ import java.net.ServerSocket;
/*     */ import java.net.Socket;
/*     */ import javax.net.ServerSocketFactory;
/*     */ 
/*     */ public class ServerThread
/*     */   extends Thread {
/*     */   private int port;
/*     */   
/*     */   public ServerThread(int aListenPort) {
/*  18 */     this.port = aListenPort;
/*     */   }
/*     */ 
/*     */   
/*     */   public void run() {
/*  23 */     ServerSocketFactory serverSocketFactory = ServerSocketFactory.getDefault();
/*     */     
/*     */     try {
/*  26 */       ServerSocket serverSocket = serverSocketFactory.createServerSocket(this.port);
/*     */       
/*  28 */       Socket s = null;
/*     */       
/*     */       while (true) {
/*  31 */         s = serverSocket.accept();
/*     */ 
/*     */         
/*  34 */         processRequest(s);
/*     */       } 
/*  36 */     } catch (IOException e) {
/*  37 */       e.printStackTrace();
/*  38 */     } catch (Exception e) {
/*  39 */       e.printStackTrace();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void processRequest(Socket s) throws AppException {
/*  47 */     String receive = null;
/*     */ 
/*     */     
/*     */     try {
/*  51 */       InputStream inputStream = s.getInputStream();
/*  52 */       int receiveHeadLen = 10;
/*     */       
/*  54 */       byte[] headBytes = new byte[receiveHeadLen];
/*  55 */       int readFlag = inputStream.read(headBytes);
/*  56 */       if (readFlag == -1 || readFlag != receiveHeadLen) {
/*  57 */         String message = "璇诲彇鍗佷綅鎶ユ枃闀垮害澶辫触";
/*  58 */         Exception e = null;
/*  59 */         throw new AppException(message, e);
/*     */       } 
/*     */       
/*  62 */       String receiveLenStr = null;
/*     */       try {
/*  64 */         receiveLenStr = new String(headBytes, "GB2312");
/*  65 */       } catch (UnsupportedEncodingException e) {
/*  66 */         System.out.println(e.toString());
/*  67 */         throw new AppException("瀛楃涓叉牸寮忚浆鍖栭敊璇?);
/*     */       } 
/*     */       
/*  70 */       int receiveLen = Integer.parseInt(receiveLenStr.trim());
/*     */ 
/*     */ 
/*     */       
/*  74 */       byte[] receiveContentBytes = (byte[])null;
/*     */       
/*  76 */       int index = 0;
/*  77 */       int actuallyLen = 0;
/*  78 */       if (receiveLen > 0) {
/*  79 */         receiveContentBytes = new byte[receiveLen];
/*  80 */         while (index < receiveLen) {
/*  81 */           byte tmpByte = (byte)inputStream.read();
/*  82 */           if (tmpByte == -1) {
/*     */             break;
/*     */           }
/*  85 */           receiveContentBytes[index] = tmpByte;
/*  86 */           index++;
/*  87 */           actuallyLen++;
/*     */         } 
/*     */       } 
/*     */       
/*  91 */       if (actuallyLen < receiveLen) {
/*  92 */         byte[] actuallyBytes = new byte[actuallyLen];
/*  93 */         System.arraycopy(receiveContentBytes, 0, actuallyBytes, 0, actuallyLen);
/*  94 */         receiveContentBytes = actuallyBytes;
/*     */       } 
/*     */       
/*     */       try {
/*  98 */         receive = new String(receiveContentBytes, "GB2312");
/*     */ 
/*     */       
/*     */       }
/* 102 */       catch (UnsupportedEncodingException e) {
/* 103 */         System.out.println(e.toString());
/* 104 */         throw new AppException("瀛楃涓叉牸寮忚浆鍖栭敊璇?);
/*     */       } 
/*     */       
/* 107 */       SocketHandleBS socketHandleBS = new SocketHandleBS();
/* 108 */       socketHandleBS.doXml(receive);
/* 109 */       String xml = socketHandleBS.sendAnswer(receive);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 117 */       OutputStream outputStream = null;
/*     */       try {
/* 119 */         outputStream = s.getOutputStream();
/*     */         
/* 121 */         byte[] contentBytes = xml.getBytes();
/*     */         
/* 123 */         int contentLen = contentBytes.length;
/*     */         
/* 125 */         int sendBufferSize = 1024;
/* 126 */         int buffersNum = contentLen / sendBufferSize;
/* 127 */         int remainBytesNum = contentLen % sendBufferSize;
/*     */         
/* 129 */         byte[] bufferBytes = (byte[])null;
/*     */         
/* 131 */         for (int i = 0; i < buffersNum; i++) {
/* 132 */           bufferBytes = new byte[sendBufferSize];
/* 133 */           System.arraycopy(contentBytes, i * sendBufferSize, bufferBytes, 0, sendBufferSize);
/* 134 */           outputStream.write(bufferBytes);
/* 135 */           outputStream.flush();
/*     */         } 
/*     */         
/* 138 */         if (remainBytesNum > 0) {
/* 139 */           bufferBytes = new byte[remainBytesNum];
/* 140 */           System.arraycopy(contentBytes, buffersNum * sendBufferSize, bufferBytes, 0, remainBytesNum);
/* 141 */           outputStream.write(bufferBytes);
/* 142 */           outputStream.flush();
/*     */         } 
/* 144 */       } catch (Exception e) {
/* 145 */         throw new AppException(e.getMessage(), e);
/*     */       } finally {
/*     */         try {
/* 148 */           if (outputStream != null) {
/* 149 */             outputStream.close();
/*     */           }
/* 151 */         } catch (IOException e1) {
/*     */           
/* 153 */           e1.printStackTrace();
/*     */         } 
/*     */       } 
/* 156 */     } catch (Exception e) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 162 */       e.printStackTrace();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\zerobalance\ServerThread.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
