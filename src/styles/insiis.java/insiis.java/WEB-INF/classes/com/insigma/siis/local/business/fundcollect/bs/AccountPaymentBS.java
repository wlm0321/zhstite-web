/*     */ package WEB.com.insigma.siis.local.business.fundcollect.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.finance.bs.Ad10DTO;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad10;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.AccountPaymentDetailsDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ab66;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ada1;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ada2;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ada2Id;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.Iterator;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ public class AccountPaymentBS
/*     */   implements IEvent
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
/*  47 */     return this.aaz002;
/*     */   }
/*     */   
/*     */   public void setAaz002(Long aaz002) {
/*  51 */     this.aaz002 = aaz002;
/*     */   }
/*     */   
/*     */   public Long getAae002() {
/*  55 */     return this.aae002;
/*     */   }
/*     */   
/*     */   public void setAae002(Long aae002) {
/*  59 */     this.aae002 = aae002;
/*     */   }
/*     */   
/*     */   public String getEae051() {
/*  63 */     return this.eae051;
/*     */   }
/*     */   
/*     */   public void setEae051(String eae051) {
/*  67 */     this.eae051 = eae051;
/*     */   }
/*     */   
/*     */   public Date getAae079() {
/*  71 */     return this.aae079;
/*     */   }
/*     */   
/*     */   public void setAae079(Date aae079) {
/*  75 */     this.aae079 = aae079;
/*     */   }
/*     */   
/*     */   public Object save() throws AppException {
/*  79 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*  80 */     eventDto.setAaz002(this.aaz002);
/*  81 */     eventDto.setAaz309("ADA1");
/*  82 */     Long aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  83 */     Ada1 ada1 = new Ada1();
/*  84 */     ada1.setAae002(this.aae002);
/*  85 */     ada1.setAae079(this.aae079);
/*  86 */     ada1.setAaz002(this.aaz002);
/*  87 */     ada1.setAaz308(aaz308);
/*  88 */     ada1.setEae051(this.eae051);
/*  89 */     HBSession sess = HBUtil.getHBSession();
/*  90 */     sess.save(ada1);
/*  91 */     for (int i = 0; i < this.ead001list.size(); i++) {
/*  92 */       Query query = sess.createQuery("from Ada2 a where a.id.ead001=:ead001");
/*  93 */       query.setLong("ead001", ((Ad10DTO)this.ead001list.get(i)).getEad001().longValue());
/*  94 */       if (query.list().size() > 0) {
/*  95 */         throw new AppException("璇ヨ褰曞凡鍋氬埌璐?搴斿緛搴斾粯ID:" + ((Ad10DTO)this.ead001list.get(i)).getEad001());
/*     */       }
/*  97 */       Ada2 ada2 = new Ada2();
/*  98 */       Ada2Id ada2id = new Ada2Id();
/*  99 */       ada2id.setAaz308(aaz308);
/* 100 */       ada2id.setEad001(((Ad10DTO)this.ead001list.get(i)).getEad001());
/* 101 */       ada2.setEae054(Double.valueOf(((Ad10DTO)this.ead001list.get(i)).getEae054()));
/* 102 */       ada2.setEae055(Double.valueOf(((Ad10DTO)this.ead001list.get(i)).getEae055()));
/* 103 */       ada2.setId(ada2id);
/* 104 */       sess.save(ada2);
/*     */     } 
/* 106 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 111 */     HBSession sess = HBUtil.getHBSession();
/* 112 */     this.ada1 = (Ada1)sess.load(Ada1.class, aaz308);
/* 113 */     Query query = sess.createQuery("from Ada2 a where a.id.aaz308=:aaz308");
/* 114 */     query.setLong("aaz308", aaz308.longValue());
/* 115 */     this.ada2list = query.list();
/*     */   }
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/* 120 */     HBSession sess = HBUtil.getHBSession();
/* 121 */     Long aae228 = DateUtil.strDateToNum(DateUtil.formatDate(this.ada1.getAae079()));
/* 122 */     String aae078 = "1";
/* 123 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 124 */     for (int i = 0; i < this.ada2list.size(); i++) {
/*     */       try {
/* 126 */         CallableStatement proc = sess.connection().prepareCall(
/* 127 */             "{call SBP_ACCOUNT.p_Finaceentry(?,?,?,?,?,?,?)}");
/* 128 */         proc.setLong(1, ((Ada2)this.ada2list.get(i)).getId().getEad001().longValue());
/* 129 */         proc.setLong(2, aae228.longValue());
/* 130 */         proc.setString(3, aae078);
/* 131 */         proc.setString(4, aae011);
/* 132 */         proc.setString(5, this.ada1.getEae051());
/* 133 */         proc.registerOutParameter(6, 4);
/* 134 */         proc.registerOutParameter(7, 12);
/* 135 */         proc.execute();
/* 136 */         int return_ret = proc.getInt(6);
/* 137 */         String return_msg = proc.getString(7);
/* 138 */         proc.close();
/* 139 */         if (return_ret == -1) {
/* 140 */           throw new AppException(return_msg);
/*     */         }
/* 142 */         Ad10 ad10update = (Ad10)sess.load(Ad10.class, ((Ada2)this.ada2list.get(i)).getId().getEad001());
/* 143 */         ad10update.setEad136("1");
/* 144 */         ad10update.setEae051(this.ada1.getEae051());
/* 145 */         ad10update.setAae079(HBUtil.getSysdate());
/* 146 */         ad10update.setEae052(aae011);
/* 147 */         ad10update.setEae054(((Ada2)this.ada2list.get(i)).getEae054());
/* 148 */         ad10update.setEae055(((Ada2)this.ada2list.get(i)).getEae055());
/* 149 */         sess.update(ad10update);
/* 150 */         Ad10 ad10 = (Ad10)sess.get(Ad10.class, ((Ada2)this.ada2list.get(i)).getId().getEad001());
/* 151 */         if (((Ada2)this.ada2list.get(i)).getEae054().doubleValue() > ad10.getAae020().doubleValue()) {
/* 152 */           Ab66 ab66 = new Ab66();
/* 153 */           ab66.setAaz134(Long.valueOf(HBUtil.getSequence("sq_aaz134")));
/* 154 */           ab66.setAae002(ad10.getAae002());
/* 155 */           ab66.setAae020(Double.valueOf(((Ada2)this.ada2list.get(i)).getEae054().doubleValue() - ad10.getAae020().doubleValue()));
/* 156 */           ab66.setAae140(ad10.getAae140());
/* 157 */           ab66.setAaz001(ad10.getAaz001());
/* 158 */           ab66.setAae013("涓氬姟鍒拌处锛氬疄鍒板崟浣嶉噾棰濆浜庡簲鍒板崟浣嶉噾棰?);
/* 159 */           sess.save(ab66);
/*     */         } 
/* 161 */       } catch (Exception e) {
/* 162 */         throw new AppException("璋冪敤瀛樺偍杩囩▼寮傚父", e);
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
/* 207 */     HBSession sess = HBUtil.getHBSession();
/* 208 */     Query query = sess.createQuery("select a.aac003, b.aae002, b.aae003, b.aae140, b.aae020, b.aae021, b.aae022, b.aae023, b.aae058, b.aic020 from Ac01 a, Ac43 b, Ab10 c, Ad10 d where a.aac001 = b.aac001 and b.eaz058 = c.eaz058 and b.eaz035 = c.eaz035 and c.ead001 = d.ead001 and d.ead001 = :ead001  and b.aae078='0'");
/*     */ 
/*     */     
/* 211 */     query.setLong("ead001", ead001.longValue());
/* 212 */     Iterator<?> iterator = query.iterate();
/* 213 */     String aac003 = null;
/* 214 */     Long aae002 = null;
/* 215 */     Long aae003 = null;
/* 216 */     String aae140 = null;
/* 217 */     Double aae020 = null;
/* 218 */     Double aae021 = null;
/* 219 */     Double aae022 = null;
/* 220 */     Double aae023 = null;
/* 221 */     Double aae058 = null;
/* 222 */     Double aic020 = null;
/* 223 */     List<AccountPaymentDetailsDTO> list = new ArrayList<AccountPaymentDetailsDTO>();
/* 224 */     if (iterator.hasNext()) {
/* 225 */       while (iterator.hasNext()) {
/* 226 */         Object[] obj = (Object[])iterator.next();
/* 227 */         aac003 = (String)obj[0];
/* 228 */         aae002 = (Long)obj[1];
/* 229 */         aae003 = (Long)obj[2];
/* 230 */         aae140 = (String)obj[3];
/* 231 */         aae020 = (Double)obj[4];
/* 232 */         aae021 = (Double)obj[5];
/* 233 */         aae022 = (Double)obj[6];
/* 234 */         aae023 = (Double)obj[7];
/* 235 */         aae058 = (Double)obj[8];
/* 236 */         aic020 = (Double)obj[9];
/* 237 */         AccountPaymentDetailsDTO dto = new AccountPaymentDetailsDTO();
/* 238 */         dto.setAac003(aac003);
/* 239 */         dto.setAae002(aae002);
/* 240 */         dto.setAae003(aae003);
/* 241 */         dto.setAae140(aae140);
/* 242 */         dto.setAae020(aae020);
/* 243 */         dto.setAae021(aae021);
/* 244 */         dto.setAae022(aae022);
/* 245 */         dto.setAae023(aae023);
/* 246 */         dto.setAae058(aae058);
/* 247 */         dto.setAic020(aic020);
/* 248 */         list.add(dto);
/*     */       } 
/*     */     }
/* 251 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean chechEae051(String eae051) throws AppException {
/* 261 */     HBSession sess = HBUtil.getHBSession();
/* 262 */     Query query = sess.createQuery("from Ad10 a where a.eae051=:eae051");
/* 263 */     query.setString("eae051", eae051);
/* 264 */     if (query.list().size() <= 0) {
/* 265 */       return Boolean.valueOf(false);
/*     */     }
/*     */     
/* 268 */     return Boolean.valueOf(true);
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
/*     */   public Double getEab025(Long ead001) throws AppException {
/* 280 */     HBSession sess = HBUtil.getHBSession();
/* 281 */     Query query = sess.createQuery("select sum(a.eab025) from Ab10 a where a.ead001=:ead001");
/* 282 */     query.setLong("ead001", ead001.longValue());
/* 283 */     List<Double> list = query.list();
/* 284 */     if (list.size() <= 0) {
/* 285 */       return Double.valueOf(0.0D);
/*     */     }
/* 287 */     if (list.get(0) == null) {
/* 288 */       return Double.valueOf(0.0D);
/*     */     }
/* 290 */     return Double.valueOf(((Double)list.get(0)).toString());
/*     */   }
/*     */   
/*     */   public List<Ad10DTO> getEad001list() {
/* 294 */     return this.ead001list;
/*     */   }
/*     */   
/*     */   public void setEad001list(List<Ad10DTO> ead001list) {
/* 298 */     this.ead001list = ead001list;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\bs\AccountPaymentBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
