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
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Aa10;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.finance.bs.PublicDefrayal;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad03;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad11;
/*     */ import com.insigma.siis.local.business.netbank.bs.MessageHandler;
/*     */ import com.insigma.siis.local.business.netbank.bs.NetBankPaymentDTO;
/*     */ import com.insigma.siis.local.business.netbank.bs.RequestMessage;
/*     */ import com.insigma.siis.local.business.netbank.bs.ResponseMessage;
/*     */ import com.insigma.siis.local.business.netbank.entity.Adb1;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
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
/*     */ public class NetBankPaymentBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<NetBankPaymentDTO> doQuery(String eae054, String aae036_b, String aae036_a, String aac003) throws AppException {
/*  39 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  41 */     StringBuffer hql = new StringBuffer("from Adb1 a where a.eae054=:eae054");
/*     */     
/*  43 */     if (aae036_b != null && !aae036_b.trim().equals("")) {
/*  44 */       hql.append(" and a.aae036>=:aae036b");
/*     */     }
/*  46 */     if (aae036_a != null && !aae036_a.trim().equals("")) {
/*  47 */       hql.append(" and a.aae036<=:aae036a");
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  54 */     hql.append(" order by a.ead001 desc");
/*     */     
/*  56 */     Query query = sess.createQuery(hql.toString());
/*  57 */     query.setString("eae054", eae054);
/*  58 */     if (aae036_b != null && !aae036_b.trim().equals("")) {
/*  59 */       query.setDate("aae036b", DateUtil.parseDate(aae036_b));
/*     */     }
/*  61 */     if (aae036_a != null && !aae036_a.trim().equals("")) {
/*  62 */       query.setDate("aae036a", new Date(DateUtil.parseDate(aae036_a).getTime() + 86400000L));
/*     */     }
/*  64 */     List<Adb1> list_Adb1 = query.list();
/*     */     
/*  66 */     List<NetBankPaymentDTO> list = new ArrayList<NetBankPaymentDTO>();
/*     */     
/*  68 */     for (Adb1 adb1 : list_Adb1) {
/*     */       
/*  70 */       NetBankPaymentDTO netBankPaymentDTO = new NetBankPaymentDTO();
/*     */       
/*  72 */       String hql_ad11 = "from Ad11 a where a.ead001=:ead001";
/*  73 */       Query query_ad11 = sess.createQuery(hql_ad11);
/*  74 */       query_ad11.setLong("ead001", adb1.getEad001().longValue());
/*  75 */       Ad11 ad11 = (Ad11)query_ad11.uniqueResult();
/*  76 */       if (ad11 != null) {
/*  77 */         String hql_ac01 = "from Ac01 a where a.aac001=" + ad11.getAac001();
/*  78 */         if (aac003 != null && !aac003.trim().equals("")) {
/*  79 */           hql_ac01 = "from Ac01 a where a.aac001=" + ad11.getAac001() + " and a.aac003 like '%" + aac003 + "%'";
/*     */         }
/*  81 */         Query query_ac01 = sess.createQuery(hql_ac01);
/*  82 */         Ac01 ac01 = (Ac01)query_ac01.uniqueResult();
/*  83 */         if (ac01 != null) {
/*  84 */           netBankPaymentDTO.setAac003(ac01.getAac003());
/*     */         } else {
/*     */           continue;
/*     */         } 
/*     */       } 
/*     */       
/*  90 */       String hql_Ad03 = "from Ad03 a where a.ead014=:ead014";
/*  91 */       Query query_Ad03 = sess.createQuery(hql_Ad03);
/*  92 */       query_Ad03.setLong("ead014", adb1.getEad014().longValue());
/*  93 */       Ad03 ad03 = (Ad03)query_Ad03.uniqueResult();
/*  94 */       if (ad03 != null) {
/*  95 */         netBankPaymentDTO.setAae009s(ad03.getAae009());
/*  96 */         netBankPaymentDTO.setAae010s(ad03.getAae010());
/*     */       } 
/*     */       
/*  99 */       BeanUtil.propertyCopy(adb1, netBankPaymentDTO);
/* 100 */       netBankPaymentDTO.setAae036s(DateUtil.formatDateTime(adb1.getAae036()));
/* 101 */       if (adb1.getEad185() != null) {
/* 102 */         netBankPaymentDTO.setEad185s(DateUtil.formatDateTime(adb1.getEad185()));
/*     */       }
/*     */       
/* 105 */       list.add(netBankPaymentDTO);
/*     */     } 
/*     */     
/* 108 */     return list;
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
/*     */   
/*     */   public void doPayByNetBank(List<NetBankPaymentDTO> items) throws AppException {
/* 122 */     HBSession sess = null;
/* 123 */     HBTransaction trans = null;
/*     */     
/* 125 */     for (NetBankPaymentDTO dto : items) {
/*     */ 
/*     */       
/*     */       try {
/*     */         
/* 130 */         Long aaz002 = BusinessLogBS.initializeBusLog("D10097", "2");
/*     */         
/* 132 */         sess = HBUtil.getHBSession();
/* 133 */         trans = sess.beginTransaction();
/* 134 */         OpLogManager.dutab();
/*     */         
/* 136 */         String hql = "from Adb1 a where a.ead001=:ead001";
/* 137 */         Query query = sess.createQuery(hql);
/* 138 */         query.setLong("ead001", dto.getEad001().longValue());
/* 139 */         Adb1 adb1 = (Adb1)query.uniqueResult();
/*     */         
/* 141 */         if (adb1 == null) {
/* 142 */           throw new AppException("鎵句笉鍒拌储鍔″簲寰佸簲浠業D鎵€瀵瑰簲鐨勬暟鎹紒");
/*     */         }
/*     */ 
/*     */         
/* 146 */         PublicDefrayal publicDefrayal = new PublicDefrayal();
/*     */ 
/*     */         
/* 149 */         List<Long> ead001_s = new ArrayList<Long>();
/* 150 */         ead001_s.add(adb1.getEad001());
/*     */ 
/*     */         
/* 153 */         publicDefrayal.audit();
/*     */ 
/*     */         
/* 156 */         adb1.setEaz122(dto.getEaz122());
/* 157 */         adb1.setEae055(dto.getEae055());
/* 158 */         adb1.setEae056(dto.getEae056());
/* 159 */         adb1.setEae054("1");
/* 160 */         adb1.setEad201(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 161 */         adb1.setEad185(HBUtil.getSysdate());
/* 162 */         sess.update(adb1);
/* 163 */         sess.flush();
/*     */         
/* 165 */         hql = "from Ad03 a where a.ead014=:ead014";
/* 166 */         query = sess.createQuery(hql);
/* 167 */         query.setLong("ead014", adb1.getEad014().longValue());
/* 168 */         Ad03 ad03 = (Ad03)query.uniqueResult();
/* 169 */         if (ad03 == null) {
/* 170 */           throw new AppException("鎵句笉鍒扮ぞ淇濊处鍙凤紒");
/*     */         }
/*     */         
/* 173 */         hql = "from Aa10 a where a.aaa100='EAE055' and a.aaa102=:aaa102";
/* 174 */         query = sess.createQuery(hql);
/* 175 */         query.setString("aaa102", dto.getEae055());
/* 176 */         Aa10 aa10 = (Aa10)query.uniqueResult();
/* 177 */         if (aa10 == null) {
/* 178 */           throw new AppException("鎵句笉鍒扳€滄墍鍦ㄧ渷鈥濅俊鎭紒");
/*     */         }
/* 180 */         String eae055 = aa10.getAaa103();
/*     */         
/* 182 */         aa10 = null;
/* 183 */         hql = "from Aa10 a where a.aaa100='EAE056' and a.aaa102=:aaa102";
/* 184 */         query = sess.createQuery(hql);
/* 185 */         query.setString("aaa102", dto.getEae056());
/* 186 */         aa10 = (Aa10)query.uniqueResult();
/* 187 */         if (aa10 == null) {
/* 188 */           throw new AppException("鎵句笉鍒扳€滄墍鍦ㄥ競鈥濅俊鎭紒");
/*     */         }
/* 190 */         String eae056 = aa10.getAaa103();
/*     */         
/* 192 */         RequestMessage request = null;
/* 193 */         if (dto.getEaz122().trim().equals("0")) {
/* 194 */           request = new RequestMessage(0);
/* 195 */         } else if (dto.getEaz122().trim().equals("1")) {
/* 196 */           request = new RequestMessage(1);
/*     */         } else {
/* 198 */           throw new AppException("鈥滃鍏绉佹爣蹇椻€濆嚭閿欙紒");
/*     */         } 
/*     */         
/* 201 */         request.setReqParam("PayAccNo", ad03.getAae010());
/* 202 */         request.setReqParam("PayAccNameCN", ad03.getAae009());
/* 203 */         request.setReqParam("RecAccNo", adb1.getAae010());
/* 204 */         request.setReqParam("RecAccNameCN", adb1.getAae009());
/* 205 */         request.setReqParam("RecCityName", String.valueOf(eae055) + eae056);
/* 206 */         request.setReqParam("RecBankName", adb1.getAae008());
/* 207 */         request.setReqParam("PayAmt", Long.valueOf((long)(adb1.getEad031().doubleValue() * 100.0D)));
/* 208 */         request.setReqParam("Name", dto.getAac003());
/*     */         
/* 210 */         ResponseMessage response = new ResponseMessage();
/* 211 */         MessageHandler mh = MessageHandler.getInstance();
/* 212 */         mh.send(request, response);
/*     */         
/* 214 */         String fSeqno = response.getSignFromResponse(response.getXml(), "fSeqno");
/* 215 */         if (fSeqno == null) {
/* 216 */           throw new AppException("杩斿洖淇℃伅涓棤<fSeqno>鏍囩");
/*     */         }
/* 218 */         String SerialNo = response.getSignFromResponse(response.getXml(), "SerialNo");
/* 219 */         if (SerialNo == null) {
/* 220 */           throw new AppException("杩斿洖淇℃伅涓棤<SerialNo>鏍囩");
/*     */         }
/*     */         
/*     */         try {
/* 224 */           adb1.setEaz111(fSeqno);
/* 225 */           adb1.setEaz112(SerialNo);
/* 226 */           String OrderNo = response.getSignFromResponse(response.getXml(), "OrderNo");
/* 227 */           if (OrderNo != null && !OrderNo.trim().equals("")) {
/* 228 */             adb1.setEaz113(OrderNo);
/*     */           }
/* 230 */           sess.update(adb1);
/* 231 */           sess.flush();
/* 232 */         } catch (Exception e) {
/* 233 */           throw new AppException("缃戦摱鏀粯宸叉垚鍔?浣嗙ぞ淇濈郴缁熷嚭閿欙紒\n璇风墷璁颁互涓嬩俊鎭痋n璐㈠姟搴斿緛搴斾粯ID:" + 
/*     */               
/* 235 */               adb1.getEad001() + "\n" + 
/* 236 */               "寮€鎴烽摱琛?" + adb1.getAae008() + "\n" + 
/* 237 */               "鏀粯甯愬彿:" + adb1.getAae010() + "\n" + 
/* 238 */               "甯愭埛鍚嶇О:" + adb1.getAae009() + "\n" + 
/* 239 */               "搴斾粯閲戦:" + adb1.getEad031() + "\n" + 
/* 240 */               "閾惰浜ゆ槗packageid:" + adb1.getEaz111() + "\n" + 
/* 241 */               "閾惰浜ゆ槗娴佹按鍙?" + adb1.getEaz112() + "\n" + 
/* 242 */               "骞朵笌绠＄悊鍛樿仈绯伙紒", e);
/*     */         } 
/*     */         
/* 245 */         trans.commit();
/* 246 */       } catch (Exception e) {
/* 247 */         if (trans != null) trans.rollback(); 
/* 248 */         if (e instanceof AppException) {
/* 249 */           throw (AppException)e;
/*     */         }
/* 251 */         throw new AppException("缃戦摱鏀粯澶辫触", e);
/*     */       } finally {
/*     */         
/* 254 */         if (sess != null) sess.closeSession(); 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\netbank\bs\NetBankPaymentBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
