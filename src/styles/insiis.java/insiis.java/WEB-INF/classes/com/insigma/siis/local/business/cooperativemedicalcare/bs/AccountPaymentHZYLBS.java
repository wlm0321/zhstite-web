/*     */ package WEB.com.insigma.siis.local.business.cooperativemedicalcare.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.finance.bs.Ad10DTO;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad10;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.AccountPaymentDetailsDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ab66;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ada1;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ada2;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ada2Id;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.LinkedList;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class AccountPaymentHZYLBS
/*     */   extends BSSupport
/*     */ {
/*     */   private Long aaz002;
/*     */   private Long aae002;
/*     */   private String eae051;
/*     */   private Date aae079;
/*     */   private List<Ad10DTO> ead001list;
/*     */   private Ada1 ada1;
/*     */   private List<Ada2> ada2list;
/*     */   
/*     */   public Long getAaz002() {
/*  42 */     return this.aaz002;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setAaz002(Long aaz002) {
/*  47 */     this.aaz002 = aaz002;
/*     */   }
/*     */   
/*     */   public Long getAae002() {
/*  51 */     return this.aae002;
/*     */   }
/*     */   
/*     */   public void setAae002(Long aae002) {
/*  55 */     this.aae002 = aae002;
/*     */   }
/*     */   
/*     */   public String getEae051() {
/*  59 */     return this.eae051;
/*     */   }
/*     */   
/*     */   public void setEae051(String eae051) {
/*  63 */     this.eae051 = eae051;
/*     */   }
/*     */   
/*     */   public Date getAae079() {
/*  67 */     return this.aae079;
/*     */   }
/*     */   
/*     */   public void setAae079(Date aae079) {
/*  71 */     this.aae079 = aae079;
/*     */   }
/*     */   
/*     */   public List<Ad10DTO> getEad001list() {
/*  75 */     return this.ead001list;
/*     */   }
/*     */   
/*     */   public void setEad001list(List<Ad10DTO> ead001list) {
/*  79 */     this.ead001list = ead001list;
/*     */   }
/*     */   
/*     */   public Object save() throws AppException {
/*  83 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*  84 */     eventDto.setAaz002(this.aaz002);
/*  85 */     eventDto.setAaz309("ADA1");
/*  86 */     Long aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  87 */     Ada1 ada1 = new Ada1();
/*  88 */     ada1.setAae002(this.aae002);
/*  89 */     ada1.setAae079(this.aae079);
/*  90 */     ada1.setAaz002(this.aaz002);
/*  91 */     ada1.setAaz308(aaz308);
/*  92 */     ada1.setEae051(this.eae051);
/*  93 */     HBSession sess = HBUtil.getHBSession();
/*  94 */     sess.save(ada1);
/*  95 */     for (int i = 0; i < this.ead001list.size(); i++) {
/*  96 */       Query query = sess.createQuery("from Ada2 a where a.id.ead001=:ead001");
/*  97 */       query.setLong("ead001", ((Ad10DTO)this.ead001list.get(i)).getEad001().longValue());
/*  98 */       if (query.list().size() > 0) {
/*  99 */         throw new AppException("璇ヨ褰曞凡鍋氬埌璐?搴斿緛搴斾粯ID:" + ((Ad10DTO)this.ead001list.get(i)).getEad001());
/*     */       }
/* 101 */       Ada2 ada2 = new Ada2();
/* 102 */       Ada2Id ada2id = new Ada2Id();
/* 103 */       ada2id.setAaz308(aaz308);
/* 104 */       ada2id.setEad001(((Ad10DTO)this.ead001list.get(i)).getEad001());
/* 105 */       ada2.setEae054(Double.valueOf(((Ad10DTO)this.ead001list.get(i)).getEae054()));
/* 106 */       ada2.setEae055(Double.valueOf(((Ad10DTO)this.ead001list.get(i)).getEae055()));
/* 107 */       ada2.setId(ada2id);
/* 108 */       sess.save(ada2);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 114 */     return null;
/*     */   }
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 118 */     HBSession sess = HBUtil.getHBSession();
/* 119 */     this.ada1 = (Ada1)sess.load(Ada1.class, aaz308);
/* 120 */     Query query = sess.createQuery("from Ada2 a where a.id.aaz308=:aaz308");
/* 121 */     query.setLong("aaz308", aaz308.longValue());
/* 122 */     this.ada2list = query.list();
/*     */   }
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/* 127 */     HBSession sess = HBUtil.getHBSession();
/* 128 */     Long aae228 = DateUtil.strDateToNum(DateUtil.formatDate(this.ada1.getAae079()));
/* 129 */     String aae078 = "1";
/* 130 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 131 */     for (int i = 0; i < this.ada2list.size(); i++) {
/*     */       try {
/* 133 */         CallableStatement proc = sess.connection().prepareCall(
/* 134 */             "{call SBP_ACCOUNT.p_Finaceentry(?,?,?,?,?,?,?)}");
/* 135 */         proc.setLong(1, ((Ada2)this.ada2list.get(i)).getId().getEad001().longValue());
/* 136 */         proc.setLong(2, aae228.longValue());
/* 137 */         proc.setString(3, aae078);
/* 138 */         proc.setString(4, aae011);
/* 139 */         proc.setString(5, this.ada1.getEae051());
/* 140 */         proc.registerOutParameter(6, 4);
/* 141 */         proc.registerOutParameter(7, 12);
/* 142 */         proc.execute();
/* 143 */         int return_ret = proc.getInt(6);
/* 144 */         String return_msg = proc.getString(7);
/* 145 */         proc.close();
/* 146 */         if (return_ret == -1) {
/* 147 */           throw new AppException(return_msg);
/*     */         }
/* 149 */         Ad10 ad10update = (Ad10)sess.load(Ad10.class, ((Ada2)this.ada2list.get(i)).getId().getEad001());
/* 150 */         ad10update.setEad136("1");
/* 151 */         ad10update.setEae051(this.ada1.getEae051());
/* 152 */         ad10update.setAae079(HBUtil.getSysdate());
/* 153 */         ad10update.setEae052(aae011);
/* 154 */         ad10update.setEae054(((Ada2)this.ada2list.get(i)).getEae054());
/* 155 */         ad10update.setEae055(((Ada2)this.ada2list.get(i)).getEae055());
/* 156 */         sess.update(ad10update);
/* 157 */         Ad10 ad10 = (Ad10)sess.get(Ad10.class, ((Ada2)this.ada2list.get(i)).getId().getEad001());
/* 158 */         if (((Ada2)this.ada2list.get(i)).getEae054().doubleValue() > ad10.getAae020().doubleValue()) {
/* 159 */           Ab66 ab66 = new Ab66();
/* 160 */           ab66.setAaz134(Long.valueOf(HBUtil.getSequence("sq_aaz134")));
/* 161 */           ab66.setAae002(ad10.getAae002());
/* 162 */           ab66.setAae020(Double.valueOf(((Ada2)this.ada2list.get(i)).getEae054().doubleValue() - ad10.getAae020().doubleValue()));
/* 163 */           ab66.setAae140(ad10.getAae140());
/* 164 */           ab66.setAaz001(ad10.getAaz001());
/* 165 */           ab66.setAae013("涓氬姟鍒拌处锛氬疄鍒板崟浣嶉噾棰濆浜庡簲鍒板崟浣嶉噾棰?);
/* 166 */           sess.save(ab66);
/*     */         } 
/* 168 */       } catch (Exception e) {
/* 169 */         throw new AppException("璋冪敤瀛樺偍杩囩▼寮傚父", e);
/*     */       } 
/*     */     } 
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
/*     */   public List<AccountPaymentDetailsDTO> getDetails(Long ead001) throws AppException {
/* 214 */     HBSession sess = HBUtil.getHBSession();
/* 215 */     Query query = sess.createQuery("select a.aac003, b.aae002, b.aae003, b.aae140, b.aae020, b.aae021, b.aae022, b.aae023, b.aae058, b.aic020 from Ac01 a, Ac43 b, Ab10 c, Ad10 d where a.aac001 = b.aac001 and b.eaz058 = c.eaz058 and b.eaz035 = c.eaz035 and c.ead001 = d.ead001 and d.ead001 = :ead001  and b.aae078='0'");
/*     */ 
/*     */     
/* 218 */     query.setLong("ead001", ead001.longValue());
/* 219 */     Iterator<?> iterator = query.iterate();
/* 220 */     String aac003 = null;
/* 221 */     Long aae002 = null;
/* 222 */     Long aae003 = null;
/* 223 */     String aae140 = null;
/* 224 */     Double aae020 = null;
/* 225 */     Double aae021 = null;
/* 226 */     Double aae022 = null;
/* 227 */     Double aae023 = null;
/* 228 */     Double aae058 = null;
/* 229 */     Double aic020 = null;
/* 230 */     List<AccountPaymentDetailsDTO> list = new ArrayList<AccountPaymentDetailsDTO>();
/* 231 */     if (iterator.hasNext()) {
/* 232 */       while (iterator.hasNext()) {
/* 233 */         Object[] obj = (Object[])iterator.next();
/* 234 */         aac003 = (String)obj[0];
/* 235 */         aae002 = (Long)obj[1];
/* 236 */         aae003 = (Long)obj[2];
/* 237 */         aae140 = (String)obj[3];
/* 238 */         aae020 = (Double)obj[4];
/* 239 */         aae021 = (Double)obj[5];
/* 240 */         aae022 = (Double)obj[6];
/* 241 */         aae023 = (Double)obj[7];
/* 242 */         aae058 = (Double)obj[8];
/* 243 */         aic020 = (Double)obj[9];
/* 244 */         AccountPaymentDetailsDTO dto = new AccountPaymentDetailsDTO();
/* 245 */         dto.setAac003(aac003);
/* 246 */         dto.setAae002(aae002);
/* 247 */         dto.setAae003(aae003);
/* 248 */         dto.setAae140(aae140);
/* 249 */         dto.setAae020(aae020);
/* 250 */         dto.setAae021(aae021);
/* 251 */         dto.setAae022(aae022);
/* 252 */         dto.setAae023(aae023);
/* 253 */         dto.setAae058(aae058);
/* 254 */         dto.setAic020(aic020);
/* 255 */         list.add(dto);
/*     */       } 
/*     */     }
/* 258 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean chechEae051(String eae051) throws AppException {
/* 268 */     HBSession sess = HBUtil.getHBSession();
/* 269 */     Query query = sess.createQuery("from Ad10 a where a.eae051=:eae051");
/* 270 */     query.setString("eae051", eae051);
/* 271 */     if (query.list().size() <= 0) {
/* 272 */       return Boolean.valueOf(false);
/*     */     }
/*     */     
/* 275 */     return Boolean.valueOf(true);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Double getEab025(Long ead001) throws AppException {
/* 286 */     HBSession sess = HBUtil.getHBSession();
/* 287 */     Query query = sess.createQuery("select sum(a.eab025) from Ab10 a where a.ead001=:ead001");
/* 288 */     query.setLong("ead001", ead001.longValue());
/* 289 */     List<Double> list = query.list();
/* 290 */     if (list.size() <= 0) {
/* 291 */       return Double.valueOf(0.0D);
/*     */     }
/* 293 */     if (list.get(0) == null) {
/* 294 */       return Double.valueOf(0.0D);
/*     */     }
/* 296 */     return Double.valueOf(((Double)list.get(0)).toString());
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Ad10DTO> getAccountData(Long aaz001, Long aac001, String aae140, Long begin_time, Long end_time, String ead136, String aab033) throws AppException {
/* 316 */     HBSession session = HBUtil.getHBSession();
/* 317 */     CommonQueryBS query = new CommonQueryBS();
/* 318 */     query.setConnection(session.connection());
/* 319 */     query.setQuerySQL(accountCreateSql(aaz001, aac001, aae140, begin_time, end_time, ead136, aab033));
/* 320 */     List<Ad10DTO> list = null;
/* 321 */     Vector<?> vector = query.query();
/* 322 */     Iterator<?> iterator = vector.iterator();
/* 323 */     if (iterator.hasNext()) {
/* 324 */       list = new LinkedList<Ad10DTO>();
/* 325 */       while (iterator.hasNext()) {
/* 326 */         Ad10DTO dto = new Ad10DTO();
/* 327 */         HashMap tmp = (HashMap)iterator.next();
/* 328 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 329 */         list.add(dto);
/*     */       } 
/*     */     } 
/* 332 */     return list;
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
/*     */ 
/*     */   
/*     */   private String accountCreateSql(Long aaz001, Long aac001, String aae140, Long begin_time, Long end_time, String ead136, String aab033) throws AppException {
/* 348 */     StringBuffer sql = new StringBuffer();
/* 349 */     sql.append(" Select a.*, Case When a.aaz001<> 0 Or a.aaz001 is Not Null Then (Select b.aab004 from ae10 b Where b.aaz001 = a.aaz001) Else '' End As aae044,Case When a.aac001<> 0 Or a.aac001 is Not Null Then (Select b.aac003 from ac01 b Where b.aac001 = a.aac001) Else '' End As aac003 from ad10 a Where a.ead136 = '0' ");
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 354 */     if (aaz001 != null && aaz001.longValue() != 0L) {
/* 355 */       sql.append(" and a.aaz001 = '" + aaz001 + "'");
/*     */     }
/* 357 */     if (aab033 != null && !aab033.trim().equals("")) {
/* 358 */       sql.append(" and a.aab033 = '" + aab033 + "'");
/*     */     }
/*     */     
/* 361 */     if (aac001 != null && aac001.longValue() != 0L) {
/* 362 */       sql.append(" and a.aac001 = " + aac001);
/*     */     }
/*     */     
/* 365 */     if (aae140 != null && !aae140.trim().equals("")) {
/* 366 */       aae140 = aae140.replaceAll("'", "'");
/* 367 */       sql.append(" and Sbp_Public.f_Isbeingintersection(a.aae140,'" + aae140 + "',',') = 1 ");
/*     */     } 
/*     */     
/* 370 */     if (ead136 != null && !ead136.trim().equals("")) {
/* 371 */       ead136 = ead136.replaceAll("'", "'");
/* 372 */       sql.append(" and a.ead136 = '" + ead136 + "'");
/*     */     } 
/*     */     
/* 375 */     if (begin_time != null && end_time != null && begin_time.longValue() != 0L && end_time.longValue() != 0L) {
/* 376 */       sql.append(" and to_number(to_char(a.aae036,'yyyymmdd')) between ");
/* 377 */       sql.append(begin_time);
/* 378 */       sql.append(" and ");
/* 379 */       sql.append(end_time);
/*     */     }
/* 381 */     else if (begin_time != null && begin_time.longValue() != 0L && (end_time == null || end_time.longValue() == 0L)) {
/* 382 */       sql.append(" and to_number(to_char(a.aae036,'yyyymmdd')) >= ");
/* 383 */       sql.append(begin_time);
/*     */     
/*     */     }
/* 386 */     else if ((begin_time == null || begin_time.longValue() == 0L) && end_time != null && end_time.longValue() != 0L) {
/* 387 */       sql.append(" and to_number(to_char(a.aae036,'yyyymmdd')) <= ");
/* 388 */       sql.append(end_time);
/*     */     } 
/* 390 */     return sql.toString();
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\cooperativemedicalcare\bs\AccountPaymentHZYLBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
