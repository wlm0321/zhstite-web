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
/*     */ public class FundEntryBySelfBS
/*     */   extends BSSupport
/*     */ {
/*     */   private Long aaz308;
/*     */   
/*     */   public Long getAaz308() {
/*  41 */     return this.aaz308;
/*     */   }
/*     */   
/*     */   public void setAaz308(Long aaz308) {
/*  45 */     this.aaz308 = aaz308;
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
/*     */   private String createSql(Long aaz001, Long aac001, String aae140, Long aae002, String ead136) throws AppException {
/*  60 */     StringBuffer sql = new StringBuffer();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  67 */     sql.append(" Select a.*, Case When a.aaz001<> 0 Or a.aaz001 is Not Null Then (Select b.aab004 from ae10 b Where b.aaz001 = a.aaz001) Else '' End As aab004,Case When a.aac001<> 0 Or a.aac001 is Not Null Then (Select b.aac003 from ac01 b Where b.aac001 = a.aac001) Else '' End As aac003 from ad10 a,ab01 b Where (a.aab033 = '3' or a.aab033 = '0') and a.aaa121 <>'A10024'  and a.aaz001=b.aaz001(+)  and a.ezd402 is null");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  73 */     if (aaz001 != null && aaz001.longValue() != 0L) {
/*  74 */       sql.append(" and a.aaz001 = '" + aaz001 + "'");
/*     */     }
/*     */     
/*  77 */     if (aac001 != null && aac001.longValue() != 0L) {
/*  78 */       sql.append(" and a.aac001 = " + aac001);
/*     */     }
/*     */     
/*  81 */     if (aae140 != null && !aae140.trim().equals("")) {
/*  82 */       aae140 = aae140.replaceAll("'", "'");
/*  83 */       sql.append(" and Sbp_Public.f_Isbeingintersection(a.aae140,'" + aae140 + "',',') = 1 ");
/*  84 */       sql.append(" and ((Sbp_Public.f_Isbeingintersection('10','" + aae140 + "',',') = 1 and a.aaa121 <>'A20033' ) or Sbp_Public.f_Isbeingintersection('10','" + aae140 + "',',') = 0 )");
/*     */     } 
/*     */     
/*  87 */     if (ead136 != null && !ead136.trim().equals("")) {
/*  88 */       ead136 = ead136.replaceAll("'", "'");
/*  89 */       sql.append(" and a.ead136 = '" + ead136 + "'");
/*     */     } 
/*     */     
/*  92 */     if (aae002 != null && aae002.longValue() != 0L) {
/*  93 */       sql.append(" and a.aae002 = ");
/*  94 */       sql.append(aae002);
/*     */     } 
/*     */ 
/*     */     
/*  98 */     return sql.toString();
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
/*     */   private String createSqls(Long aaz001, Long aac001, String aae140, Long aae002, String ead136) throws AppException {
/* 111 */     StringBuffer sql = new StringBuffer();
/* 112 */     sql.append(" Select a.*, Case When a.aaz001<> 0 Or a.aaz001 is Not Null Then (Select b.aab004 from ae10 b Where b.aaz001 = a.aaz001) Else '' End As aab004,Case When a.aac001<> 0 Or a.aac001 is Not Null Then (Select b.aac003 from ac01 b Where b.aac001 = a.aac001) Else '' End As aac003 from ad10 a,ab01 b Where (a.aab033 = '3' or a.aab033 = '0') and a.aaa121 <>'A10024'  and a.aaz001=b.aaz001 and (b.eab014<>'6' or a.aaa121 in ('A20054','A20062','A21020','A21021')) and a.ezd402='1' ");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 118 */     if (aaz001 != null && aaz001.longValue() != 0L) {
/* 119 */       sql.append(" and a.aaz001 = '" + aaz001 + "'");
/*     */     }
/*     */     
/* 122 */     if (aac001 != null && aac001.longValue() != 0L) {
/* 123 */       sql.append(" and a.aac001 = " + aac001);
/*     */     }
/*     */     
/* 126 */     if (aae140 != null && !aae140.trim().equals("")) {
/* 127 */       aae140 = aae140.replaceAll("'", "'");
/* 128 */       sql.append(" and Sbp_Public.f_Isbeingintersection(a.aae140,'" + aae140 + "',',') = 1 ");
/* 129 */       sql.append(" and ((Sbp_Public.f_Isbeingintersection('10','" + aae140 + "',',') = 1 and a.aaa121 <>'A20033' ) or Sbp_Public.f_Isbeingintersection('10','" + aae140 + "',',') = 0 )");
/*     */     } 
/*     */     
/* 132 */     if (ead136 != null && !ead136.trim().equals("")) {
/* 133 */       ead136 = ead136.replaceAll("'", "'");
/* 134 */       sql.append(" and a.ead136 = '" + ead136 + "'");
/*     */     } 
/*     */     
/* 137 */     if (aae002 != null && aae002.longValue() != 0L) {
/* 138 */       sql.append(" and a.aae002 = ");
/* 139 */       sql.append(aae002);
/*     */     } 
/*     */ 
/*     */     
/* 143 */     return sql.toString();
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
/*     */   public List<Ad10DTO> getAutonomousAccountData(Long aaz001, Long aac001, String aae140, Long aae002, String ead136) throws AppException {
/* 157 */     HBSession session = HBUtil.getHBSession();
/* 158 */     CommonQueryBS query = new CommonQueryBS();
/* 159 */     query.setConnection(session.connection());
/* 160 */     query.setQuerySQL(createSql(aaz001, aac001, aae140, aae002, ead136));
/* 161 */     List<Ad10DTO> list = null;
/* 162 */     Vector<?> vector = query.query();
/* 163 */     Iterator<?> iterator = vector.iterator();
/* 164 */     if (iterator.hasNext()) {
/* 165 */       list = new LinkedList<Ad10DTO>();
/* 166 */       while (iterator.hasNext()) {
/* 167 */         Ad10DTO dto = new Ad10DTO();
/* 168 */         HashMap tmp = (HashMap)iterator.next();
/* 169 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 170 */         list.add(dto);
/*     */       } 
/*     */     } 
/* 173 */     return list;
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
/*     */   public List<Ad10DTO> getAutonomousAccountDatas(Long aaz001, Long aac001, String aae140, Long aae002, String ead136) throws AppException {
/* 187 */     HBSession session = HBUtil.getHBSession();
/* 188 */     CommonQueryBS query = new CommonQueryBS();
/* 189 */     query.setConnection(session.connection());
/* 190 */     query.setQuerySQL(createSqls(aaz001, aac001, aae140, aae002, ead136));
/* 191 */     List<Ad10DTO> list = null;
/* 192 */     Vector<?> vector = query.query();
/* 193 */     Iterator<?> iterator = vector.iterator();
/* 194 */     if (iterator.hasNext()) {
/* 195 */       list = new LinkedList<Ad10DTO>();
/* 196 */       while (iterator.hasNext()) {
/* 197 */         Ad10DTO dto = new Ad10DTO();
/* 198 */         HashMap tmp = (HashMap)iterator.next();
/* 199 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 200 */         list.add(dto);
/*     */       } 
/*     */     } 
/* 203 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(Ad50DTO dto) throws AppException {
/* 213 */     Ad50 ad50 = new Ad50();
/* 214 */     HBSession session = HBUtil.getHBSession();
/* 215 */     BeanUtil.propertyCopy(dto, ad50);
/* 216 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 217 */     eventDto.setAaz002(dto.getSno());
/* 218 */     eventDto.setAaz309("AD50");
/*     */     try {
/* 220 */       this.aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 221 */     } catch (Exception e) {
/* 222 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!!");
/*     */     } 
/* 224 */     ad50.setAaz308(this.aaz308);
/* 225 */     session.save(ad50);
/* 226 */     for (int i = 0; i < dto.getList().size(); i++) {
/* 227 */       Ad51 ad51 = new Ad51();
/* 228 */       BeanUtil.propertyCopy(dto.getList().get(i), ad51);
/* 229 */       ad51.setAaz308(ad50.getAaz308());
/* 230 */       String ead170 = HBUtil.getSequence("SQ_EAD170");
/* 231 */       ad51.setEad170(Long.valueOf(ead170));
/* 232 */       session.save(ad51);
/*     */     } 
/* 234 */     session.flush();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(long eventId) throws AppException {
/* 244 */     HBSession session = HBUtil.getHBSession();
/* 245 */     String hql = "from Ad50 a where a.aaz308=" + eventId;
/* 246 */     Query query = session.createQuery(hql);
/* 247 */     List<?> list = query.list();
/* 248 */     if (list.size() < 0) {
/*     */       return;
/*     */     }
/* 251 */     CallableStatement proc = null;
/*     */ 
/*     */     
/*     */     try {
/* 255 */       proc = session
/* 256 */         .connection()
/* 257 */         .prepareCall(
/* 258 */           "{ call Sbp_Finance.p_Finaceentry(?,?,?,?) }");
/* 259 */       proc.setLong(1, eventId);
/* 260 */       proc.setString(2, SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 261 */       proc.registerOutParameter(3, 4);
/* 262 */       proc.registerOutParameter(4, 12);
/* 263 */       proc.execute();
/* 264 */       Integer ret = Integer.valueOf(proc.getInt(3));
/* 265 */       String msg = proc.getString(4);
/* 266 */       if (ret.intValue() == -1) {
/* 267 */         throw new AppException(msg);
/*     */       
/*     */       }
/*     */     }
/* 271 */     catch (Exception e) {
/* 272 */       throw new AppException("璐㈠姟鍒拌处浜嬩欢瀹℃牳澶辫触锛?, e);
/*     */     } finally {
/*     */       try {
/* 275 */         if (proc != null)
/* 276 */           proc.close(); 
/* 277 */       } catch (SQLException ex) {
/* 278 */         throw new AppException("", ex);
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
/*     */   public String checkFinanceSet(String aaa121) throws AppException {
/* 293 */     String flag = "0";
/* 294 */     Query query = HBUtil.getHBSession().createQuery("from Aa10 a where a.aaa100='FINANCE' and a.aaa102=:aaa121 and a.aae100='1'")
/* 295 */       .setString("aaa121", aaa121);
/* 296 */     if (query.list().size() > 0) {
/* 297 */       flag = "1";
/*     */     }
/* 299 */     return flag;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\finance\bs\FundEntryBySelfBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
