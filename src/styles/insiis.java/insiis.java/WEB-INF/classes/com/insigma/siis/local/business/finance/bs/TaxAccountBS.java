/*     */ package WEB.com.insigma.siis.local.business.finance.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.finance.bs.Ad10DTO;
/*     */ import com.insigma.siis.local.business.finance.bs.Ad50DTO;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad50;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad51;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.SQLException;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.LinkedList;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class TaxAccountBS
/*     */   extends BSSupport
/*     */ {
/*     */   private Long aaz308;
/*     */   
/*     */   public Long getAaz308() {
/*  39 */     return this.aaz308;
/*     */   }
/*     */   
/*     */   public void setAaz308(Long aaz308) {
/*  43 */     this.aaz308 = aaz308;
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
/*     */   private String createSql(Long aaz001, Long aac001, String aae140, Long begin_time, Long end_time, String ead136) throws AppException {
/*  58 */     StringBuffer sql = new StringBuffer();
/*  59 */     sql.append(" Select a.*, Case When a.aaz001<> 0 Or a.aaz001 is Not Null Then (Select b.aab004 from ae10 b Where b.aaz001 = a.aaz001) Else '' End As aae044,Case When a.aac001<> 0 Or a.aac001 is Not Null Then (Select b.aac003 from ac01 b Where b.aac001 = a.aac001) Else '' End As aac003 from ad10 a Where (a.aab033 = '2' or a.aab033 = '4') ");
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  64 */     if (aaz001 != null && aaz001.longValue() != 0L) {
/*  65 */       sql.append(" and a.aaz001 = '" + aaz001 + "'");
/*     */     }
/*     */     
/*  68 */     if (aac001 != null && aac001.longValue() != 0L) {
/*  69 */       sql.append(" and a.aac001 = " + aac001);
/*     */     }
/*     */     
/*  72 */     if (aae140 != null && !aae140.trim().equals("")) {
/*  73 */       aae140 = aae140.replaceAll("'", "'");
/*  74 */       sql.append(" and Sbp_Public.f_Isbeingintersection(a.aae140,'" + aae140 + "',',') = 1 ");
/*     */     } 
/*     */     
/*  77 */     if (ead136 != null && !ead136.trim().equals("")) {
/*  78 */       ead136 = ead136.replaceAll("'", "'");
/*  79 */       sql.append(" and a.ead136 = '" + ead136 + "'");
/*     */     } 
/*     */     
/*  82 */     if (begin_time != null && end_time != null && begin_time.longValue() != 0L && end_time.longValue() != 0L) {
/*  83 */       sql.append(" and a.aae002 between ");
/*  84 */       sql.append(begin_time);
/*  85 */       sql.append(" and ");
/*  86 */       sql.append(end_time);
/*     */     }
/*  88 */     else if (begin_time != null && begin_time.longValue() != 0L && (end_time == null || end_time.longValue() == 0L)) {
/*  89 */       sql.append(" and a.aae002 >= ");
/*  90 */       sql.append(begin_time);
/*     */     
/*     */     }
/*  93 */     else if ((begin_time == null || begin_time.longValue() == 0L) && end_time != null && end_time.longValue() != 0L) {
/*  94 */       sql.append(" and a.aae002 <= ");
/*  95 */       sql.append(end_time);
/*     */     } 
/*  97 */     return sql.toString();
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
/*     */   public List<Ad10DTO> getAccountData(Long aaz001, Long aac001, String aae140, Long begin_time, Long end_time, String ead136, String aab033) throws AppException {
/* 115 */     HBSession session = HBUtil.getHBSession();
/* 116 */     CommonQueryBS query = new CommonQueryBS();
/* 117 */     query.setConnection(session.connection());
/* 118 */     query.setQuerySQL(accountCreateSql(aaz001, aac001, aae140, begin_time, end_time, ead136, aab033));
/* 119 */     List<Ad10DTO> list = null;
/* 120 */     Vector<?> vector = query.query();
/* 121 */     Iterator<?> iterator = vector.iterator();
/* 122 */     if (iterator.hasNext()) {
/* 123 */       list = new LinkedList<Ad10DTO>();
/* 124 */       while (iterator.hasNext()) {
/* 125 */         Ad10DTO dto = new Ad10DTO();
/* 126 */         HashMap tmp = (HashMap)iterator.next();
/* 127 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 128 */         list.add(dto);
/*     */       } 
/*     */     } 
/* 131 */     return list;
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
/* 147 */     StringBuffer sql = new StringBuffer();
/* 148 */     sql.append(" Select a.*, Case When a.aaz001<> 0 Or a.aaz001 is Not Null Then (Select b.aab004 from ae10 b Where b.aaz001 = a.aaz001) Else '' End As aae044,Case When a.aac001<> 0 Or a.aac001 is Not Null Then (Select b.aac003 from ac01 b Where b.aac001 = a.aac001) Else '' End As aac003 from ad10 a Where 1=1 ");
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 153 */     if (aaz001 != null && aaz001.longValue() != 0L) {
/* 154 */       sql.append(" and a.aaz001 = '" + aaz001 + "'");
/*     */     }
/* 156 */     if (aab033 != null && !aab033.trim().equals("")) {
/* 157 */       sql.append(" and a.aab033 = '" + aab033 + "'");
/*     */     }
/*     */     
/* 160 */     if (aac001 != null && aac001.longValue() != 0L) {
/* 161 */       sql.append(" and a.aac001 = " + aac001);
/*     */     }
/*     */     
/* 164 */     if (aae140 != null && !aae140.trim().equals("")) {
/* 165 */       aae140 = aae140.replaceAll("'", "'");
/* 166 */       sql.append(" and Sbp_Public.f_Isbeingintersection(a.aae140,'" + aae140 + "',',') = 1 ");
/*     */     } 
/*     */     
/* 169 */     if (ead136 != null && !ead136.trim().equals("")) {
/* 170 */       ead136 = ead136.replaceAll("'", "'");
/* 171 */       sql.append(" and a.ead136 = '" + ead136 + "'");
/*     */     } 
/*     */     
/* 174 */     if (begin_time != null && end_time != null && begin_time.longValue() != 0L && end_time.longValue() != 0L) {
/* 175 */       sql.append(" and to_number(to_char(a.aae036,'yyyymmdd')) between ");
/* 176 */       sql.append(begin_time);
/* 177 */       sql.append(" and ");
/* 178 */       sql.append(end_time);
/*     */     }
/* 180 */     else if (begin_time != null && begin_time.longValue() != 0L && (end_time == null || end_time.longValue() == 0L)) {
/* 181 */       sql.append(" and to_number(to_char(a.aae036,'yyyymmdd')) >= ");
/* 182 */       sql.append(begin_time);
/*     */     
/*     */     }
/* 185 */     else if ((begin_time == null || begin_time.longValue() == 0L) && end_time != null && end_time.longValue() != 0L) {
/* 186 */       sql.append(" and to_number(to_char(a.aae036,'yyyymmdd')) <= ");
/* 187 */       sql.append(end_time);
/*     */     } 
/* 189 */     return sql.toString();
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
/*     */   public List<Ad10DTO> getTaxAccountData(Long aaz001, Long aac001, String aae140, Long begin_time, Long end_time, String ead136) throws AppException {
/* 205 */     HBSession session = HBUtil.getHBSession();
/* 206 */     CommonQueryBS query = new CommonQueryBS();
/* 207 */     query.setConnection(session.connection());
/* 208 */     query.setQuerySQL(createSql(aaz001, aac001, aae140, begin_time, end_time, ead136));
/* 209 */     List<Ad10DTO> list = null;
/* 210 */     Vector<?> vector = query.query();
/* 211 */     Iterator<?> iterator = vector.iterator();
/* 212 */     if (iterator.hasNext()) {
/* 213 */       list = new LinkedList<Ad10DTO>();
/* 214 */       while (iterator.hasNext()) {
/* 215 */         Ad10DTO dto = new Ad10DTO();
/* 216 */         HashMap tmp = (HashMap)iterator.next();
/* 217 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 218 */         list.add(dto);
/*     */       } 
/*     */     } 
/* 221 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(Ad50DTO dto) throws AppException {
/* 232 */     Ad50 ad50 = new Ad50();
/* 233 */     HBSession session = HBUtil.getHBSession();
/* 234 */     BeanUtil.propertyCopy(dto, ad50);
/* 235 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 236 */     eventDto.setAaz002(dto.getSno());
/* 237 */     eventDto.setAaz309("AD50");
/*     */     try {
/* 239 */       this.aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 240 */     } catch (Exception e) {
/* 241 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!!");
/*     */     } 
/* 243 */     ad50.setAaz308(this.aaz308);
/* 244 */     session.save(ad50);
/* 245 */     for (int i = 0; i < dto.getList().size(); i++) {
/* 246 */       Ad51 ad51 = new Ad51();
/* 247 */       BeanUtil.propertyCopy(dto.getList().get(i), ad51);
/* 248 */       ad51.setAaz308(ad50.getAaz308());
/* 249 */       String ead170 = HBUtil.getSequence("SQ_EAD170");
/* 250 */       ad51.setEad170(Long.valueOf(ead170));
/* 251 */       session.save(ad51);
/*     */     } 
/* 253 */     session.flush();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(long eventId) throws AppException {
/* 263 */     HBSession session = HBUtil.getHBSession();
/* 264 */     CallableStatement proc = null;
/*     */     try {
/* 266 */       proc = session
/* 267 */         .connection()
/* 268 */         .prepareCall(
/* 269 */           "{ call Sbp_Finance.p_Finaceentry(?,?,?,?) }");
/* 270 */       proc.setLong(1, eventId);
/* 271 */       proc.setString(2, SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 272 */       proc.registerOutParameter(3, 4);
/* 273 */       proc.registerOutParameter(4, 12);
/* 274 */       proc.execute();
/* 275 */       Integer ret = Integer.valueOf(proc.getInt(3));
/* 276 */       String msg = proc.getString(4);
/* 277 */       if (ret.intValue() == -1) {
/* 278 */         throw new AppException(msg);
/*     */       }
/* 280 */     } catch (Exception e) {
/* 281 */       throw new AppException("璐㈠姟鍒拌处浜嬩欢瀹℃牳澶辫触锛?, e);
/*     */     } finally {
/*     */       try {
/* 284 */         if (proc != null)
/* 285 */           proc.close(); 
/* 286 */       } catch (SQLException ex) {
/* 287 */         throw new AppException("", ex);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\finance\bs\TaxAccountBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
