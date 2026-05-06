/*     */ package WEB.com.insigma.siis.local.module.medicalmgmt.bankfailimport;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Acd8;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.finance.bs.FinancePayImportBS;
/*     */ import com.insigma.siis.local.business.finance.bs.PublicDefrayal;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad11;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad12;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad13;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad52;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad53;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ab10;
/*     */ import com.insigma.siis.local.business.maternity.entity.Mc09;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kc57;
/*     */ import com.insigma.siis.local.module.medicalmgmt.bankfailimport.BankFailQueryDTO;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ public class BankFailImportBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<BankFailQueryDTO> queryFailInfo(Long begin, Long end, Long beginfs, Long endfs, String recaccountname, String recaccount) throws AppException {
/*  35 */     List<BankFailQueryDTO> list = new ArrayList<BankFailQueryDTO>();
/*  36 */     HBSession sess = HBUtil.getHBSession();
/*  37 */     StringBuffer sqlbuffer = new StringBuffer();
/*  38 */     sqlbuffer.append(" Select a.id,to_date(to_char(a.transferdate,'YYYYMMDD'),'YYYY/MM/DD') transferdate,a.ACCOUNTNO,a.OTHERACCNO,a.RECACCOUNTNAME,a.TRANSFERTIME,a.transfersum,b.ead001 from transactiondetails a, transfer_details b, ad11 c where  a.otheraccno = b.recaccount and a.recaccountname = b.recaccountname and abs(a.transfersum) = b.payamount and b.ead001 = c.ead001  and a.subtranflow = '3' ");
/*  39 */     if (begin != null && !"".equals(begin)) {
/*  40 */       sqlbuffer.append(" and to_char(a.transfertime,'yyyymmdd')>='" + begin + "' ");
/*     */     }
/*  42 */     if (end != null && !"".equals(end)) {
/*  43 */       sqlbuffer.append(" and to_char(a.transfertime,'yyyymmdd')<='" + end + "' ");
/*     */     }
/*  45 */     if (beginfs != null && !"".equals(beginfs)) {
/*  46 */       sqlbuffer.append(" and to_char(b.transfertime,'yyyymmdd')>='" + beginfs + "' ");
/*     */     }
/*  48 */     if (endfs != null && !"".equals(endfs)) {
/*  49 */       sqlbuffer.append(" and to_char(b.transfertime,'yyyymmdd')<='" + endfs + "' ");
/*     */     }
/*  51 */     if (recaccountname != null && !"".equals(recaccountname)) {
/*  52 */       sqlbuffer.append(" and  recaccountname like '%" + recaccountname + "%' ");
/*     */     }
/*  54 */     if (recaccount != null && !"".equals(recaccount)) {
/*  55 */       sqlbuffer.append(" and  recaccount like '%" + recaccount + "%' ");
/*     */     }
/*  57 */     sqlbuffer.append(" and not exists (select 1 from ade1 t where t.ead001=c.ead001) ");
/*     */ 
/*     */     
/*  60 */     CommonQueryBS query = new CommonQueryBS();
/*  61 */     query.setConnection(sess.connection());
/*     */     
/*  63 */     query.setQuerySQL(sqlbuffer.toString());
/*  64 */     Vector<?> vector = query.query();
/*  65 */     Iterator<?> iterator = vector.iterator();
/*  66 */     if (iterator.hasNext()) {
/*  67 */       while (iterator.hasNext()) {
/*  68 */         BankFailQueryDTO dto = new BankFailQueryDTO();
/*  69 */         HashMap tmp = (HashMap)iterator.next();
/*  70 */         if (tmp.get("id") != null)
/*  71 */           dto.setId(Long.valueOf(tmp.get("id").toString())); 
/*  72 */         if (tmp.get("accountno") != null)
/*  73 */           dto.setAccountno(tmp.get("accountno").toString()); 
/*  74 */         if (tmp.get("transferdate") != null)
/*  75 */           dto.setTransferdate(tmp.get("transferdate").toString()); 
/*  76 */         if (tmp.get("transfersum") != null)
/*  77 */           dto.setTransfersum(Double.valueOf(tmp.get("transfersum").toString())); 
/*  78 */         if (tmp.get("otheraccno") != null)
/*  79 */           dto.setOtheraccno(tmp.get("otheraccno").toString()); 
/*  80 */         if (tmp.get("recaccountname") != null)
/*  81 */           dto.setRecaccountname(tmp.get("recaccountname").toString()); 
/*  82 */         if (tmp.get("transfertime") != null)
/*  83 */           dto.setTransfertime(tmp.get("transfertime").toString()); 
/*  84 */         if (tmp.get("ead001") != null)
/*  85 */           dto.setEad001(tmp.get("ead001").toString()); 
/*  86 */         list.add(dto);
/*     */       } 
/*     */     }
/*  89 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(Long ead001, String ead185) throws AppException {
/*  95 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  97 */     Query query = sess.createQuery("select a from Ad11 a where a.ead001=:ead001").setLong("ead001", ead001.longValue());
/*  98 */     List<Ad11> list = query.list();
/*     */ 
/*     */     
/* 101 */     if (!((Ad11)list.get(0)).getAae117().equals("0") && !((Ad11)list.get(0)).getAae117().equals("7")) {
/*     */ 
/*     */       
/* 104 */       for (Ad11 ad11 : list) {
/* 105 */         Ad11 ad11back = new Ad11();
/* 106 */         Long ead001back = Long.valueOf(HBUtil.getSequence("SQ_EAD001"));
/* 107 */         BeanUtil.propertyCopy(ad11, ad11back);
/* 108 */         ad11back.setEad001(ead001back);
/* 109 */         ad11back.setAae117("0");
/* 110 */         ad11back.setEad031(Double.valueOf(-ad11.getEad031().doubleValue()));
/* 111 */         ad11back.setEad028(Long.valueOf(0L));
/* 112 */         sess.save(ad11back);
/*     */         
/* 114 */         List<Ad12> list_ad12 = sess.createQuery("select a from Ad12 a where a.ead001=:ead001").setLong("ead001", ad11.getEad001().longValue()).list();
/* 115 */         for (Ad12 ad12 : list_ad12) {
/* 116 */           Ad12 ad12back = new Ad12();
/* 117 */           BeanUtil.propertyCopy(ad12, ad12back);
/* 118 */           Long ead027 = Long.valueOf(HBUtil.getSequence("SQ_EAD027"));
/* 119 */           ad12back.setEad027(ead027);
/* 120 */           ad12back.setEad001(ad11back.getEad001());
/* 121 */           ad12back.setEad018(Double.valueOf(-ad12back.getEad018().doubleValue()));
/* 122 */           sess.save(ad12back);
/*     */         } 
/*     */         
/* 125 */         Long aaz002 = null;
/* 126 */         if (ad11back.getAaa121().equals("N10081") || ad11back.getAaa121().equals("K10081")) {
/* 127 */           aaz002 = BusinessLogBS.initializeBusLog("D10102", "2");
/* 128 */         } else if (ad11back.getAaa121().equals("N10082") || ad11back.getAaa121().equals("K10082")) {
/* 129 */           aaz002 = BusinessLogBS.initializeBusLog("D10104", "2");
/* 130 */         } else if (ad11back.getAaa121().equals("N10083") || ad11back.getAaa121().equals("K10083")) {
/* 131 */           aaz002 = BusinessLogBS.initializeBusLog("D10106", "2");
/* 132 */         } else if (ad11back.getAaa121().equals("M10001") || ad11back.getAaa121().equals("M10003") || ad11back.getAaa121().equals("M10011")) {
/* 133 */           aaz002 = BusinessLogBS.initializeBusLog("D10023", "2");
/* 134 */         } else if (ad11back.getAaa121().equals("A20024")) {
/* 135 */           aaz002 = BusinessLogBS.initializeBusLog("A20024", "2");
/*     */         } else {
/* 137 */           aaz002 = BusinessLogBS.initializeBusLog("D10037", "2");
/*     */         } 
/* 139 */         Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "AD52");
/*     */         
/* 141 */         Ad52 ad52 = new Ad52();
/* 142 */         ad52.setAaz308(aaz308);
/* 143 */         if (ad11.getAaa121().equals("N10001") || ad11.getAaa121().equals("N20007")) {
/* 144 */           ad52.setAaa121("D10037");
/* 145 */           ad52.setEad014(Long.valueOf(681L));
/* 146 */         } else if (ad11back.getAaa121().equals("N10081") || ad11back.getAaa121().equals("K10081")) {
/* 147 */           ad52.setAaa121(ad11.getAaa121());
/* 148 */           ad52.setEad014(Long.valueOf(355L));
/* 149 */         } else if (ad11back.getAaa121().equals("N10082") || ad11back.getAaa121().equals("K10082")) {
/* 150 */           ad52.setAaa121(ad11.getAaa121());
/* 151 */           ad52.setEad014(Long.valueOf(356L));
/* 152 */         } else if (ad11back.getAaa121().equals("N10083") || ad11back.getAaa121().equals("K10083")) {
/* 153 */           ad52.setAaa121(ad11.getAaa121());
/* 154 */           ad52.setEad014(Long.valueOf(357L));
/* 155 */         } else if (ad11back.getAaa121().equals("M10001") || ad11back.getAaa121().equals("M10003") || ad11back.getAaa121().equals("M10011")) {
/* 156 */           ad52.setAaa121("D10023");
/* 157 */           ad52.setEad014(Long.valueOf(601L));
/* 158 */         } else if (ad11.getAaa121().equals("K10088") || ad11.getAaa121().equals("K10098") || ad11.getAaa121().equals("N10018") || ad11.getAaa121().equals("N10019") || ad11.getAaa121().equals("N10020")) {
/* 159 */           ad52.setAaa121(ad11.getAaa121());
/* 160 */           ad52.setEad014(Long.valueOf(962L));
/*     */         }
/*     */         else {
/*     */           
/* 164 */           Ad13 ad13 = (Ad13)sess.load(Ad13.class, ad11.getEad028());
/* 165 */           ad52.setAaa121(ad13.getAaa121());
/* 166 */           ad52.setEad014(ad13.getEad014());
/*     */         } 
/*     */         
/* 169 */         ad52.setEad041(ad11back.getEad031());
/*     */         
/* 171 */         ad52.setEad131(DateUtil.compactStringToDate(ead185));
/* 172 */         if (ad11.getAaa121().equals("K10088") || 
/* 173 */           ad11.getAaa121().equals("K10098") || 
/* 174 */           ad11.getAaa121().equals("N10018") || 
/* 175 */           ad11.getAaa121().equals("N10019") || 
/* 176 */           ad11.getAaa121().equals("N10020")) {
/* 177 */           ad52.setEad040("106");
/*     */         } else {
/* 179 */           ad52.setEad040("103");
/*     */         } 
/*     */         
/* 182 */         ad52.setAae008(ad11back.getAae008());
/* 183 */         ad52.setAae009(ad11back.getAae009());
/* 184 */         ad52.setAae010(ad11back.getAae010());
/* 185 */         ad52.setEad165("0");
/* 186 */         sess.save(ad52);
/* 187 */         Ad53 ad53 = new Ad53();
/* 188 */         ad53.setAaz308(aaz308);
/* 189 */         ad53.setEad001(ad11back.getEad001());
/* 190 */         ad53.setEad135(Long.valueOf(HBUtil.getSequence("SQ_EAD135")));
/* 191 */         sess.save(ad53);
/* 192 */         PublicDefrayal def = new PublicDefrayal();
/* 193 */         def.setSno(aaz002);
/* 194 */         def.audit();
/*     */         
/* 196 */         sess.flush();
/* 197 */         FinancePayImportBS bs = new FinancePayImportBS();
/* 198 */         bs.audit(aaz002);
/*     */         
/* 200 */         Ad11 ad11new = new Ad11();
/* 201 */         Long ead001new = Long.valueOf(HBUtil.getSequence("SQ_EAD001"));
/* 202 */         BeanUtil.propertyCopy(ad11, ad11new);
/* 203 */         ad11new.setEad001(ead001new);
/* 204 */         ad11new.setAae117("0");
/* 205 */         ad11new.setEad028(Long.valueOf(0L));
/* 206 */         ad11new.setAae011("鍐嶆敮浠?);
/* 207 */         for (Ad12 ad12 : list_ad12) {
/* 208 */           Ad12 ad12new = new Ad12();
/* 209 */           BeanUtil.propertyCopy(ad12, ad12new);
/* 210 */           Long ead027 = Long.valueOf(HBUtil.getSequence("SQ_EAD027"));
/* 211 */           ad12new.setEad027(ead027);
/* 212 */           ad12new.setEad001(ad11new.getEad001());
/* 213 */           ad12new.setEad167("0");
/* 214 */           sess.save(ad12new);
/*     */         } 
/* 216 */         if (ad11new.getAaa121().equals("N20007")) {
/* 217 */           Ab10 ab10 = (Ab10)sess.createQuery("from Ab10 a where a.ead001=:ead001").setLong("ead001", ad11.getEad001().longValue()).uniqueResult();
/* 218 */           ab10.setEad001(ead001new);
/* 219 */           sess.update(ab10);
/* 220 */         } else if (!ad11new.getAaa121().equals("K10073") && !ad11new.getAaa121().equals("K10007") && !ad11new.getAaa121().equals("K10003") && !"A20068".equals(ad11new.getAaa121()) && !"K10017".equals(ad11new.getAaa121()) && !"K10073".equals(ad11new.getAaa121()) && !"K10074".equals(ad11new.getAaa121()) && 
/* 221 */           !"N10081".equals(ad11new.getAaa121()) && !"K10016".equals(ad11new.getAaa121()) && !"A20024".equals(ad11new.getAaa121()) && !"A20224".equals(ad11new.getAaa121()) && !"K10088".equals(ad11new.getAaa121())) {
/*     */           
/* 223 */           if ("M10001".equals(ad11new.getAaa121()) || "M10003".equals(ad11new.getAaa121()) || "M10010".equals(ad11new.getAaa121())) {
/* 224 */             Acd8 acd8 = (Acd8)sess.createQuery("from Acd8 a where a.ead001=:ead001").setLong("ead001", ad11.getEad001().longValue()).uniqueResult();
/* 225 */             acd8.setEad001(ead001new);
/* 226 */             sess.update(acd8);
/* 227 */           } else if ("M10011".equals(ad11new.getAaa121())) {
/* 228 */             Mc09 mc09 = (Mc09)sess.createQuery("from Mc09 a where a.ead001=:ead001").setLong("ead001", ad11.getEad001().longValue()).uniqueResult();
/* 229 */             mc09.setEad001(ead001new);
/* 230 */             sess.update(mc09);
/*     */           
/*     */           }
/*     */           else {
/*     */             
/* 235 */             Kc57 kc57 = (Kc57)sess.createQuery("from Kc57 a where a.ead001=:ead001").setLong("ead001", ad11.getEad001().longValue()).uniqueResult();
/* 236 */             kc57.setEad001(ead001new);
/* 237 */             sess.update(kc57);
/*     */           } 
/* 239 */         }  sess.save(ad11new);
/*     */ 
/*     */         
/* 242 */         String sqlinert = "insert into ade1(ead001) values('" + ead001 + "')";
/* 243 */         HBUtil.executeUpdate(sqlinert);
/*     */       
/*     */       }
/*     */ 
/*     */     
/*     */     }
/* 249 */     else if (((Ad11)list.get(0)).getAae117().equals("7")) {
/* 250 */       for (Ad11 ad11 : list) {
/* 251 */         ad11.setAae117("4");
/* 252 */         sess.update(ad11);
/* 253 */         Ad11 ad11new = new Ad11();
/* 254 */         Long ead001new = Long.valueOf(HBUtil.getSequence("SQ_EAD001"));
/* 255 */         BeanUtil.propertyCopy(ad11, ad11new);
/* 256 */         ad11new.setEad001(ead001new);
/* 257 */         ad11new.setAae117("0");
/* 258 */         ad11new.setEad028(Long.valueOf(0L));
/* 259 */         ad11new.setAae011("鍐嶆敮浠?);
/* 260 */         List<Ad12> list_ad12 = sess.createQuery("select a from Ad12 a where a.ead001=:ead001").setLong("ead001", ad11.getEad001().longValue()).list();
/* 261 */         for (Ad12 ad12 : list_ad12) {
/* 262 */           Ad12 ad12new = new Ad12();
/* 263 */           BeanUtil.propertyCopy(ad12, ad12new);
/* 264 */           Long ead027 = Long.valueOf(HBUtil.getSequence("SQ_EAD027"));
/* 265 */           ad12new.setEad027(ead027);
/* 266 */           ad12new.setEad001(ad11new.getEad001());
/* 267 */           ad12new.setEad167("0");
/* 268 */           sess.save(ad12new);
/*     */         } 
/* 270 */         if (ad11new.getAaa121().equals("N20007")) {
/* 271 */           Ab10 ab10 = (Ab10)sess.createQuery("from Ab10 a where a.ead001=:ead001").setLong("ead001", ad11.getEad001().longValue()).uniqueResult();
/* 272 */           ab10.setEad001(ead001new);
/* 273 */           sess.update(ab10);
/* 274 */         } else if (!ad11new.getAaa121().equals("K10003")) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 280 */           Kc57 kc57 = (Kc57)sess.createQuery("from Kc57 a where a.ead001=:ead001").setLong("ead001", ad11.getEad001().longValue()).uniqueResult();
/* 281 */           kc57.setEad001(ead001new);
/* 282 */           sess.update(kc57);
/*     */         } 
/*     */         
/* 285 */         sess.save(ad11new);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\bankfailimport\BankFailImportBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
