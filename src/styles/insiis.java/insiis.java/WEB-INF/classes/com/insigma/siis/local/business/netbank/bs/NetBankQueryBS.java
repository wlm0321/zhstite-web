/*     */ package WEB.com.insigma.siis.local.business.netbank.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBTransaction;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.netbank.bs.MessageHandler;
/*     */ import com.insigma.siis.local.business.netbank.bs.NetBankPaymentDTO;
/*     */ import com.insigma.siis.local.business.netbank.bs.RequestMessage;
/*     */ import com.insigma.siis.local.business.netbank.bs.ResponseMessage;
/*     */ import com.insigma.siis.local.business.netbank.entity.Adb1;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class NetBankQueryBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<NetBankPaymentDTO> doQuery(String aae036_b, String aae036_a) throws AppException {
/*  32 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  34 */     StringBuffer hql = new StringBuffer("from Adb1 a where a.eae054='1'");
/*  35 */     if (aae036_b != null && !aae036_b.trim().equals("")) {
/*  36 */       hql.append(" and a.aae036>=:aae036b");
/*     */     }
/*  38 */     if (aae036_a != null && !aae036_a.trim().equals("")) {
/*  39 */       hql.append(" and a.aae036<=:aae036a");
/*     */     }
/*  41 */     hql.append(" order by a.ead001 desc");
/*     */     
/*  43 */     Query query = sess.createQuery(hql.toString());
/*     */     
/*  45 */     if (aae036_b != null && !aae036_b.trim().equals("")) {
/*  46 */       query.setDate("aae036b", DateUtil.parseDate(aae036_b));
/*     */     }
/*  48 */     if (aae036_a != null && !aae036_a.trim().equals("")) {
/*  49 */       query.setDate("aae036a", new Date(DateUtil.parseDate(aae036_a).getTime() + 86400000L));
/*     */     }
/*  51 */     List<Adb1> list_Adb1 = query.list();
/*     */     
/*  53 */     List<NetBankPaymentDTO> list = new ArrayList<NetBankPaymentDTO>();
/*     */     
/*  55 */     for (Adb1 adb1 : list_Adb1) {
/*     */       
/*  57 */       NetBankPaymentDTO netBankPaymentDTO = new NetBankPaymentDTO();
/*  58 */       BeanUtil.propertyCopy(adb1, netBankPaymentDTO);
/*  59 */       netBankPaymentDTO.setAae036s(DateUtil.formatDateTime(adb1.getAae036()));
/*  60 */       if (adb1.getEad185() != null) {
/*  61 */         netBankPaymentDTO.setEad185s(DateUtil.formatDateTime(adb1.getEad185()));
/*     */       }
/*  63 */       list.add(netBankPaymentDTO);
/*     */     } 
/*     */     
/*  66 */     return list;
/*     */   }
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
/*     */   public void doQueryByNetBank(List<NetBankPaymentDTO> items) throws AppException {
/*  79 */     HBSession sess = null;
/*  80 */     HBTransaction trans = null;
/*     */     
/*  82 */     for (NetBankPaymentDTO dto : items) {
/*     */ 
/*     */       
/*     */       try {
/*  86 */         sess = HBUtil.getHBSession();
/*  87 */         trans = sess.beginTransaction();
/*  88 */         OpLogManager.dutab();
/*     */         
/*  90 */         String hql = "from Adb1 a where a.ead001=:ead001";
/*  91 */         Query query = sess.createQuery(hql);
/*  92 */         query.setLong("ead001", dto.getEad001().longValue());
/*  93 */         Adb1 adb1 = (Adb1)query.uniqueResult();
/*     */         
/*  95 */         if (adb1 == null) {
/*  96 */           throw new AppException("鎵句笉鍒拌储鍔″簲寰佸簲浠業D鎵€瀵瑰簲鐨勬暟鎹紒");
/*     */         }
/*     */ 
/*     */         
/* 100 */         RequestMessage request = null;
/* 101 */         if (adb1.getEaz122().trim().equals("0")) {
/* 102 */           request = new RequestMessage(2);
/* 103 */         } else if (adb1.getEaz122().trim().equals("1")) {
/* 104 */           request = new RequestMessage(3);
/*     */         } else {
/* 106 */           throw new AppException("鈥滃鍏绉佹爣蹇椻€濆嚭閿欙紒");
/*     */         } 
/* 108 */         request.setReqParam("QryfSeqno", dto.getEaz111());
/* 109 */         request.setReqParam("QrySerialNo", dto.getEaz112());
/* 110 */         request.setReqParam("QryOrderNo", adb1.getEaz113());
/*     */         
/* 112 */         ResponseMessage response = new ResponseMessage();
/* 113 */         MessageHandler mh = MessageHandler.getInstance();
/* 114 */         mh.send(request, response);
/*     */         
/* 116 */         String instrRetCode = response.getSignFromResponse(response.getXml(), "instrRetCode");
/* 117 */         String Result = response.getSignFromResponse(response.getXml(), "Result");
/* 118 */         if (instrRetCode.trim().equals("0") && Result.trim().equals("7")) {
/* 119 */           adb1.setEae054("2");
/* 120 */           sess.update(adb1);
/* 121 */           sess.flush();
/* 122 */         } else if (!instrRetCode.trim().equals("") && !instrRetCode.trim().equals("0") && (Result.equals("6") || Result.equals("8") || Result.equals("11"))) {
/* 123 */           adb1.setEae054("3");
/* 124 */           String instrRetMsg = response.getSignFromResponse(response.getXml(), "instrRetMsg");
/* 125 */           adb1.setEaz110(instrRetMsg);
/* 126 */           sess.update(adb1);
/* 127 */           sess.flush();
/*     */         } 
/*     */         
/* 130 */         trans.commit();
/* 131 */       } catch (Exception e) {
/* 132 */         if (trans != null) trans.rollback(); 
/* 133 */         if (e instanceof AppException) {
/* 134 */           throw (AppException)e;
/*     */         }
/* 136 */         throw new AppException("缃戦摱鑱旀満鏌ヨ澶辫触", e);
/*     */       } finally {
/*     */         
/* 139 */         if (sess != null) sess.closeSession(); 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\netbank\bs\NetBankQueryBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
