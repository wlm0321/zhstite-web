/*     */ package WEB.com.insigma.siis.local.business.zerobalance;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.finance.entity.Adf2;
/*     */ import com.insigma.siis.local.business.zerobalance.ResponseMessage;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ public class SocketHandleBS
/*     */   extends BSSupport
/*     */ {
/*     */   public void doXml(String receive) throws AppException {
/*  19 */     HBSession sess = HBUtil.getHBSession();
/*     */     try {
/*  21 */       String transNo = (new ResponseMessage()).getSignFromResponse(receive, "TransNo");
/*  22 */       if (transNo == null) {
/*  23 */         throw new AppException("鎺ユ敹鍒扮殑淇℃伅涓棤<TransNo>鏍囩");
/*     */       }
/*  25 */       String ssTransNo = (new ResponseMessage()).getSignFromResponse(receive, "SsTransNo");
/*  26 */       if (ssTransNo == null) {
/*  27 */         throw new AppException("鎺ユ敹鍒扮殑淇℃伅涓棤<SsTransNo>鏍囩");
/*     */       }
/*  29 */       String billStatus = (new ResponseMessage()).getSignFromResponse(receive, "BillStatus");
/*  30 */       if (billStatus == null) {
/*  31 */         throw new AppException("杩斿洖淇℃伅涓棤<BillStatus>鏍囩");
/*     */       }
/*  33 */       String payMode = (new ResponseMessage()).getSignFromResponse(receive, "PayMode");
/*  34 */       if (payMode == null) {
/*  35 */         throw new AppException("杩斿洖淇℃伅涓棤<PayMode>鏍囩");
/*     */       }
/*     */       
/*  38 */       String sql1 = "insert into AD10_LOG (EZD404,EAZ052,EZD403,EZD402,EZD405,EZD407) values ('" + transNo + "','" + payMode + "','" + billStatus + "','" + receive + "','" + ssTransNo + "',sysdate)";
/*  39 */       HBUtil.executeUpdate(sql1);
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     }
/* 211 */     catch (Exception e) {
/* 212 */       if (e instanceof AppException) {
/* 213 */         throw (AppException)e;
/*     */       }
/* 215 */       throw new AppException("璐㈡斂鎺ュ彛CZ616閫氫俊澶辫触!", e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String sendAnswer(String receive) throws AppException {
/* 222 */     String TransNo = (new ResponseMessage()).getSignFromResponse(receive, "TransNo");
/* 223 */     if (TransNo == null) {
/* 224 */       throw new AppException("鎺ユ敹鍒扮殑淇℃伅涓棤<TransNo>鏍囩");
/*     */     }
/*     */     
/* 227 */     StringBuffer sbXml = new StringBuffer();
/* 228 */     sbXml.append("<Res>");
/* 229 */     sbXml.append("<TransCode>CZ616</TransCode>");
/* 230 */     sbXml.append("<TransNo>" + TransNo + "</TransNo>");
/* 231 */     sbXml.append("<ResultCode>1</ResultCode>");
/* 232 */     sbXml.append("<ResultInfo></ResultInfo>");
/* 233 */     sbXml.append("<Date>" + DateUtil.dateToNormalString(HBUtil.getSysdate()) + "</Date>");
/* 234 */     sbXml.append("</Res>");
/*     */     
/* 236 */     int s = (sbXml.toString().getBytes()).length;
/* 237 */     String length = String.valueOf(s);
/* 238 */     while (length.length() < 10) {
/* 239 */       length = String.valueOf(length) + " ";
/*     */     }
/* 241 */     return String.valueOf(length) + sbXml.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void CZ616(String receive) throws AppException {
/* 247 */     HBSession sess = HBUtil.getHBSession();
/*     */     try {
/* 249 */       String transNo = (new ResponseMessage()).getSignFromResponse(receive, "TransNo");
/* 250 */       if (transNo == null) {
/* 251 */         throw new AppException("鎺ユ敹鍒扮殑淇℃伅涓棤<TransNo>鏍囩");
/*     */       }
/* 253 */       String ssTransNo = (new ResponseMessage()).getSignFromResponse(receive, "SsTransNo");
/* 254 */       if (ssTransNo == null) {
/* 255 */         throw new AppException("鎺ユ敹鍒扮殑淇℃伅涓棤<SsTransNo>鏍囩");
/*     */       }
/* 257 */       String billStatus = (new ResponseMessage()).getSignFromResponse(receive, "BillStatus");
/* 258 */       if (billStatus == null) {
/* 259 */         throw new AppException("杩斿洖淇℃伅涓棤<BillStatus>鏍囩");
/*     */       }
/* 261 */       String payMode = (new ResponseMessage()).getSignFromResponse(receive, "PayMode");
/* 262 */       if (payMode == null) {
/* 263 */         throw new AppException("杩斿洖淇℃伅涓棤<PayMode>鏍囩");
/*     */       }
/*     */       
/* 266 */       String sql1 = "insert into AD10_LOG (EZD404,EAZ052,EZD403,EZD402,EZD405,EZD407) values ('" + transNo + "','" + payMode + "','" + billStatus + "','" + receive + "','" + ssTransNo + "',sysdate)";
/* 267 */       HBUtil.executeUpdate(sql1);
/*     */       
/* 269 */       sess.flush();
/* 270 */       String hql = "from Adf2 a where a.ezd404=:ezd404";
/* 271 */       Query query = sess.createQuery(hql);
/* 272 */       query.setString("ezd404", ssTransNo);
/*     */       
/* 274 */       List<Adf2> list_Adf2 = query.list();
/* 275 */       if (list_Adf2.size() > 1) {
/* 276 */         throw new AppException("鎵惧埌澶氭潯鐩稿悓浜ゆ槗鍙风殑淇℃伅锛?);
/*     */       }
/* 278 */       Adf2 adf2 = list_Adf2.get(0);
/*     */       
/* 280 */       CallableStatement proc = null;
/* 281 */       proc = sess.connection().prepareCall("{ call SBP_FINANCE.p_Finance_CZ616(?,?,?,?,?) }");
/* 282 */       proc.setLong(1, adf2.getEzd001().longValue());
/* 283 */       proc.setString(2, payMode);
/* 284 */       proc.registerOutParameter(3, 4);
/* 285 */       proc.registerOutParameter(4, 12);
/* 286 */       proc.execute();
/* 287 */       Integer ret = Integer.valueOf(proc.getInt(3));
/* 288 */       String msg = proc.getString(4);
/* 289 */       if (ret.intValue() == -1) {
/* 290 */         throw new AppException(msg);
/*     */       }
/* 292 */       sess.flush();
/*     */ 
/*     */       
/*     */       try {
/* 296 */         String sql = "update adf2 set ezd007='" + billStatus + "',ezd008='" + payMode + "' where ezd404='" + ssTransNo + "'";
/* 297 */         HBUtil.executeUpdate(sql);
/*     */       }
/* 299 */       catch (Exception e) {
/* 300 */         throw new AppException("缃戦摱鏀粯宸叉垚鍔?浣嗙ぞ淇濈郴缁熷嚭閿欙紒\n璇风墷璁颁互涓嬩俊鎭痋n浜ゆ槗娴佹按鍙?" + 
/*     */             
/* 302 */             ssTransNo + "\n" + 
/* 303 */             "缂存鐘舵€?" + billStatus + "\n" + 
/* 304 */             "缂存鏂瑰紡:" + payMode + "\n" + 
/* 305 */             "骞朵笌绠＄悊鍛樿仈绯伙紒", e);
/*     */       } 
/* 307 */     } catch (Exception e) {
/* 308 */       if (e instanceof AppException) {
/* 309 */         throw (AppException)e;
/*     */       }
/* 311 */       throw new AppException("璐㈡斂鎺ュ彛CZ616閫氫俊澶辫触!", e);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\zerobalance\SocketHandleBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
