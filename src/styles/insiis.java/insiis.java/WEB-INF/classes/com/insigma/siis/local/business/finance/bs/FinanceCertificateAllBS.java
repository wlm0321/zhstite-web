/*     */ package WEB.com.insigma.siis.local.business.finance.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.comm.query.PageQueryData;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.search.SearchDTO;
/*     */ import com.insigma.siis.local.business.finance.bs.DataBase;
/*     */ import com.insigma.siis.local.business.finance.bs.FinanceCertificateAllDTO;
/*     */ import com.insigma.siis.local.business.finance.bs.U8DTO;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad13;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad16;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad17;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad56;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad57;
/*     */ import com.insigma.siis.local.business.landlessmgmt.bs.LandlessInsureRegBS;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Connection;
/*     */ import java.sql.Date;
/*     */ import java.sql.PreparedStatement;
/*     */ import java.sql.ResultSet;
/*     */ import java.sql.SQLException;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class FinanceCertificateAllBS
/*     */   implements IEvent
/*     */ {
/*     */   private Long aaz308;
/*     */   private Ad56 ad56;
/*  43 */   private String ead028 = "";
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private FinanceCertificateAllDTO dto;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PageQueryData getAd13(String ead005, String aaa121_s, String ead040, String ead130, String begin_time, String end_time, int start, int limit) throws AppException {
/*  62 */     HBSession session = HBUtil.getHBSession();
/*  63 */     StringBuffer buff = new StringBuffer();
/*  64 */     buff.append("select a.* from Ad13 a where a.ead030 = 0 ");
/*  65 */     if (ead005 != null && !ead005.trim().equals("")) {
/*  66 */       ead005 = ead005.replaceAll("'", "'");
/*  67 */       buff.append(" and a.ead005 ='" + ead005 + "'");
/*     */     } 
/*  69 */     if (ead040 != null && !ead040.trim().equals("")) {
/*  70 */       ead040 = ead040.replaceAll("'", "'");
/*  71 */       buff.append(" and a.ead040 ='" + ead040 + "'");
/*     */     } 
/*  73 */     if (ead130 != null && !ead130.trim().equals("")) {
/*  74 */       ead130 = ead130.replaceAll("'", "'");
/*  75 */       buff.append(" and a.ead130 ='" + ead130 + "'");
/*     */     } 
/*  77 */     if (aaa121_s != null && !aaa121_s.trim().equals("")) {
/*  78 */       aaa121_s = aaa121_s.replaceAll("'", "'");
/*  79 */       buff.append(" and SBp_Public.f_Isbeingintersection('" + aaa121_s + "',a.aaa121,',') = 1");
/*     */     } 
/*  81 */     if (begin_time != null && !begin_time.trim().equals("") && end_time != null && !end_time.trim().equals("")) {
/*  82 */       buff.append(" and a.ead131 between to_date('" + begin_time + "','yyyy-mm-dd') and to_date('" + end_time + "','yyyy-mm-dd')");
/*     */     }
/*  84 */     if (begin_time != null && !begin_time.trim().equals("") && (end_time == null || end_time.trim().equals(""))) {
/*  85 */       buff.append(" and a.ead131 >= to_date('" + begin_time + "','yyyy-mm-dd')");
/*     */     }
/*  87 */     if (begin_time == null || (begin_time.trim().equals("") && end_time != null && !end_time.trim().equals(""))) {
/*  88 */       buff.append(" and a.ead131 <= to_date('" + end_time + "','yyyy-mm-dd')");
/*     */     }
/*  90 */     buff.append(" and a.ead041<>0 order by a.aae036 desc");
/*  91 */     SearchDTO searchDTO = new SearchDTO();
/*  92 */     searchDTO.setSearchText(buff.toString());
/*  93 */     searchDTO.setStart(start);
/*  94 */     searchDTO.setLimit(limit);
/*  95 */     PageQueryData data = (new LandlessInsureRegBS()).searchPersonInfo(searchDTO);
/*  96 */     return data;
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
/*     */   public Double getTotal(String ead005, String aaa121_s, String ead040, String ead130, String begin_time, String end_time) throws AppException {
/* 113 */     HBSession session = HBUtil.getHBSession();
/* 114 */     StringBuffer buff = new StringBuffer();
/* 115 */     buff.append("from Ad13 a where a.ead030 = 0 ");
/* 116 */     if (ead005 != null && !ead005.trim().equals("")) {
/* 117 */       ead005 = ead005.replaceAll("'", "'");
/* 118 */       buff.append(" and a.ead005 ='" + ead005 + "'");
/*     */     } 
/* 120 */     if (ead040 != null && !ead040.trim().equals("")) {
/* 121 */       ead040 = ead040.replaceAll("'", "'");
/* 122 */       buff.append(" and a.ead040 ='" + ead040 + "'");
/*     */     } 
/* 124 */     if (ead130 != null && !ead130.trim().equals("")) {
/* 125 */       ead130 = ead130.replaceAll("'", "'");
/* 126 */       buff.append(" and a.ead130 ='" + ead130 + "'");
/*     */     } 
/* 128 */     if (aaa121_s != null && !aaa121_s.trim().equals("")) {
/* 129 */       aaa121_s = aaa121_s.replaceAll("'", "'");
/* 130 */       buff.append(" and SBp_Public.f_Isbeingintersection('" + aaa121_s + "',a.aaa121,',') = 1");
/*     */     } 
/* 132 */     if (begin_time != null && !begin_time.trim().equals("") && end_time != null && !end_time.trim().equals("")) {
/* 133 */       buff.append(" and a.ead131 between to_date('" + begin_time + "','yyyy-mm-dd') and to_date('" + end_time + "','yyyy-mm-dd')");
/*     */     }
/* 135 */     if (begin_time != null && !begin_time.trim().equals("") && (end_time == null || end_time.trim().equals(""))) {
/* 136 */       buff.append(" and a.ead131 >= to_date('" + begin_time + "','yyyy-mm-dd')");
/*     */     }
/* 138 */     if (begin_time == null || (begin_time.trim().equals("") && end_time != null && !end_time.trim().equals(""))) {
/* 139 */       buff.append(" and a.ead131 <= to_date('" + end_time + "','yyyy-mm-dd')");
/*     */     }
/* 141 */     buff.append(" and a.ead041<>0 ");
/* 142 */     Query query = session.createQuery(buff.toString());
/* 143 */     Double total = Double.valueOf(0.0D);
/* 144 */     List<Ad13> list = query.list();
/* 145 */     for (Ad13 ad13 : list) {
/* 146 */       total = Double.valueOf(total.doubleValue() + ad13.getEad041().doubleValue());
/*     */     }
/* 148 */     return total;
/*     */   }
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/* 153 */     Ad56 ad56 = new Ad56();
/* 154 */     HBSession session = HBUtil.getHBSession();
/* 155 */     BeanUtil.propertyCopy(this.dto, ad56);
/* 156 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 157 */     eventDto.setAaz002(this.dto.getAaz002());
/* 158 */     eventDto.setAaz309("AD56");
/* 159 */     ad56.setAaz308(this.dto.getAaz308());
/*     */     
/* 161 */     String ead005 = this.dto.getEad005();
/* 162 */     String aaa121_s = this.dto.getAaa121_s();
/* 163 */     String ead040 = this.dto.getEad040();
/* 164 */     String ead130 = this.dto.getEad130();
/* 165 */     String begin_time = this.dto.getBegin_time();
/* 166 */     String end_time = this.dto.getEnd_time();
/*     */     
/* 168 */     StringBuffer buff = new StringBuffer();
/* 169 */     buff.append("select a from Ad13 a where a.ead030 = 0 ");
/* 170 */     if (ead005 != null && !ead005.trim().equals("")) {
/* 171 */       ead005 = ead005.replaceAll("'", "'");
/* 172 */       buff.append(" and a.ead005 ='" + ead005 + "'");
/*     */     } 
/* 174 */     if (ead040 != null && !ead040.trim().equals("")) {
/* 175 */       ead040 = ead040.replaceAll("'", "'");
/* 176 */       buff.append(" and a.ead040 ='" + ead040 + "'");
/*     */     } 
/* 178 */     if (ead130 != null && !ead130.trim().equals("")) {
/* 179 */       ead130 = ead130.replaceAll("'", "'");
/* 180 */       buff.append(" and a.ead130 ='" + ead130 + "'");
/*     */     } 
/* 182 */     if (aaa121_s != null && !aaa121_s.trim().equals("")) {
/* 183 */       aaa121_s = aaa121_s.replaceAll("'", "'");
/* 184 */       buff.append(" and SBp_Public.f_Isbeingintersection('" + aaa121_s + "',a.aaa121,',') = 1");
/*     */     } 
/* 186 */     if (begin_time != null && !begin_time.trim().equals("") && end_time != null && !end_time.trim().equals("")) {
/* 187 */       buff.append(" and a.ead131 between to_date('" + begin_time + "','yyyy-mm-dd') and to_date('" + end_time + "','yyyy-mm-dd')");
/*     */     }
/* 189 */     if (begin_time != null && !begin_time.trim().equals("") && (end_time == null || end_time.trim().equals(""))) {
/* 190 */       buff.append(" and a.ead131 >= to_date('" + begin_time + "','yyyy-mm-dd')");
/*     */     }
/* 192 */     if (begin_time == null || (begin_time.trim().equals("") && end_time != null && !end_time.trim().equals(""))) {
/* 193 */       buff.append(" and a.ead131 <= to_date('" + end_time + "','yyyy-mm-dd')");
/*     */     }
/* 195 */     buff.append(" and a.ead041<>0 order by a.aae036 desc");
/* 196 */     Query query = session.createQuery(buff.toString());
/* 197 */     List<Ad13> list = query.list();
/*     */     
/* 199 */     for (int i = 0; i < list.size(); i++) {
/* 200 */       Ad57 ad57 = new Ad57();
/* 201 */       ad57.setAaz308(this.dto.getAaz308());
/* 202 */       ad57.setEad028(((Ad13)list.get(i)).getEad028());
/* 203 */       String ead161 = HBUtil.getSequence("SQ_EAD161");
/* 204 */       ad57.setEad161(Long.valueOf(ead161));
/* 205 */       session.save(ad57);
/*     */     } 
/* 207 */     session.save(ad56);
/* 208 */     session.flush();
/* 209 */     return this.dto.getAaz308();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/* 215 */     load(this.aaz308);
/* 216 */     HBSession session = HBUtil.getHBSession();
/* 217 */     CallableStatement proc = null;
/* 218 */     DataBase db = null;
/* 219 */     Connection conn = null;
/* 220 */     PreparedStatement pstmt = null;
/* 221 */     String msg = "";
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 240 */       proc = session
/* 241 */         .connection()
/* 242 */         .prepareCall(
/* 243 */           "{ call Sbp_Financesoftwareinterface.p_Make_Accvouch_new(?,?,?,?,?,?,?) }");
/*     */       
/* 245 */       proc.setString(1, this.aaz308.toString());
/* 246 */       proc.setString(2, SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 247 */       proc.setLong(3, this.ad56.getEad153().longValue());
/* 248 */       proc.setLong(4, this.ad56.getEad154().longValue());
/* 249 */       proc.registerOutParameter(5, 4);
/* 250 */       proc.registerOutParameter(6, 4);
/* 251 */       proc.registerOutParameter(7, 12);
/* 252 */       proc.execute();
/* 253 */       Long ead030 = Long.valueOf(proc.getLong(5));
/* 254 */       Integer ret = Integer.valueOf(proc.getInt(6));
/* 255 */       msg = proc.getString(7);
/*     */       
/* 257 */       if (ret.intValue() == -1) {
/* 258 */         throw new AppException(msg);
/*     */       }
/*     */       
/* 261 */       session.flush();
/* 262 */       Ad16 ad16 = (Ad16)session.get(Ad16.class, ead030);
/* 263 */       if (ad16 == null);
/*     */ 
/*     */       
/* 266 */       Query query = session.createQuery("select  a from Ad17 a where a.ead030 =:ead030 order by a.ead158");
/* 267 */       query.setLong("ead030", ead030.longValue());
/* 268 */       List<Ad17> list = query.list();
/* 269 */       List<U8DTO> ulst = new ArrayList<U8DTO>();
/* 270 */       StringBuffer buff = new StringBuffer();
/* 271 */       buff.append("ufdata_");
/* 272 */       buff.append(String.valueOf(ad16.getEad005()) + "_");
/* 273 */       buff.append(ad16.getEad153().toString().substring(0, 4));
/*     */ 
/*     */       
/* 276 */       db = new DataBase(buff.toString());
/* 277 */       conn = db.getConn();
/* 278 */       conn.setAutoCommit(false);
/* 279 */       pstmt = db.getPstmt("select max(ino_id) ino_id from gl_accvouch where iperiod = ?");
/* 280 */       pstmt.setInt(1, Integer.valueOf(ad16.getEad153().toString().substring(4, 6)).intValue());
/* 281 */       ResultSet rs = pstmt.executeQuery();
/* 282 */       int ino_id = 0;
/* 283 */       while (rs.next()) {
/* 284 */         ino_id = rs.getInt("ino_id");
/*     */       }
/* 286 */       ino_id++;
/* 287 */       for (int i = 0; i < list.size(); i++) {
/* 288 */         U8DTO u8dto = new U8DTO();
/* 289 */         u8dto.setIperiod(Integer.valueOf(ad16.getEad153().toString().substring(4, 6)).intValue());
/* 290 */         u8dto.setInid(((Ad17)list.get(i)).getEad158().intValue());
/* 291 */         if (ad16.getEad153() != null) {
/* 292 */           u8dto.setDbill_date(Date.valueOf(DateUtil.numDateToStr(ad16.getEad153())));
/*     */         } else {
/* 294 */           u8dto.setDbill_date(null);
/* 295 */         }  u8dto.setIdoc(ad16.getEad154().intValue());
/* 296 */         u8dto.setCbill(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/* 297 */         u8dto.setCdigest(((Ad17)list.get(i)).getEad142());
/* 298 */         u8dto.setCcode(((Ad17)list.get(i)).getEad004());
/* 299 */         u8dto.setMd(((Ad17)list.get(i)).getEad143().doubleValue());
/* 300 */         u8dto.setMc(((Ad17)list.get(i)).getEad144().doubleValue());
/* 301 */         u8dto.setCn_id(((Ad17)list.get(i)).getEaz052());
/* 302 */         u8dto.setDt_date(((Ad17)list.get(i)).getEad131());
/* 303 */         u8dto.setCdept_id(((Ad17)list.get(i)).getEad146());
/* 304 */         u8dto.setCcus_id(((Ad17)list.get(i)).getEad148());
/* 305 */         u8dto.setCsup_id(((Ad17)list.get(i)).getEad147());
/* 306 */         if (((Ad17)list.get(i)).getEad145() != null) {
/* 307 */           u8dto.setCitem_id(((Ad17)list.get(i)).getEad145());
/* 308 */           if (((Ad17)list.get(i)).getEad004().equals("103")) {
/* 309 */             u8dto.setCitem_class("01");
/*     */           } else {
/* 311 */             u8dto.setCitem_class("00");
/*     */           } 
/* 313 */           if (ad16.getEad005().equals("005")) {
/* 314 */             u8dto.setCitem_class("97");
/*     */           }
/*     */         } 
/*     */         
/* 318 */         u8dto.setIno_id(ino_id);
/* 319 */         u8dto.setCsettle(((Ad17)list.get(i)).getEad200());
/* 320 */         ulst.add(u8dto);
/*     */       } 
/* 322 */       String sql = "insert into GL_accvouch(iperiod,csign ,isignseq,ino_id,inid,dbill_date,idoc,cbill,cdigest,ccode,md,mc,cn_id,dt_date,cdept_id,ccus_id,csup_id,citem_id,citem_class,Csettle) values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
/*     */ 
/*     */ 
/*     */       
/* 326 */       pstmt = db.getPstmt(sql);
/* 327 */       pstmt.addBatch();
/* 328 */       for (int j = 0; j < ulst.size(); j++) {
/* 329 */         pstmt.setInt(1, ((U8DTO)ulst.get(j)).getIperiod());
/* 330 */         pstmt.setString(2, ((U8DTO)ulst.get(j)).getCsign());
/* 331 */         pstmt.setInt(3, ((U8DTO)ulst.get(j)).getIsignseq());
/* 332 */         pstmt.setInt(4, ((U8DTO)ulst.get(j)).getIno_id());
/* 333 */         pstmt.setInt(5, ((U8DTO)ulst.get(j)).getInid());
/* 334 */         pstmt.setDate(6, (Date)((U8DTO)ulst.get(j)).getDbill_date());
/* 335 */         pstmt.setInt(7, ((U8DTO)ulst.get(j)).getIdoc());
/* 336 */         pstmt.setString(8, ((U8DTO)ulst.get(j)).getCbill());
/* 337 */         pstmt.setString(9, ((U8DTO)ulst.get(j)).getCdigest());
/* 338 */         pstmt.setString(10, ((U8DTO)ulst.get(j)).getCcode());
/* 339 */         pstmt.setDouble(11, ((U8DTO)ulst.get(j)).getMd());
/* 340 */         pstmt.setDouble(12, ((U8DTO)ulst.get(j)).getMc());
/* 341 */         pstmt.setString(13, ((U8DTO)ulst.get(j)).getCn_id());
/* 342 */         if (((U8DTO)ulst.get(j)).getDt_date() != null) {
/* 343 */           pstmt.setDate(14, Date.valueOf(DateUtil.dateToString(((U8DTO)ulst.get(j)).getDt_date(), "yyyy-MM-dd")));
/*     */         } else {
/* 345 */           pstmt.setDate(14, (Date)null);
/* 346 */         }  pstmt.setString(15, ((U8DTO)ulst.get(j)).getCdept_id());
/* 347 */         pstmt.setString(16, ((U8DTO)ulst.get(j)).getCcus_id());
/* 348 */         pstmt.setString(17, ((U8DTO)ulst.get(j)).getCsup_id());
/* 349 */         pstmt.setString(18, ((U8DTO)ulst.get(j)).getCitem_id());
/* 350 */         pstmt.setString(19, ((U8DTO)ulst.get(j)).getCitem_class());
/* 351 */         pstmt.setString(20, ((U8DTO)ulst.get(j)).getCsettle());
/* 352 */         pstmt.executeUpdate();
/* 353 */         pstmt.clearParameters();
/*     */       } 
/* 355 */       conn.commit();
/*     */ 
/*     */       
/* 358 */       ad16.setEad151(Long.valueOf(ino_id));
/*     */       
/* 360 */       ad16.setEad152(Long.valueOf(ad16.getEad153().toString().substring(0, 6)));
/* 361 */       ad16.setEad155(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 362 */       ad16.setEad156(HBUtil.getSysdate());
/* 363 */       ad16.setAaz308(this.aaz308);
/* 364 */       session.update(ad16);
/*     */     
/*     */     }
/* 367 */     catch (Exception e) {
/*     */       try {
/* 369 */         db.getConn().rollback();
/* 370 */       } catch (SQLException ex) {
/* 371 */         throw new AppException("", ex);
/*     */       } 
/* 373 */       throw new AppException("璐㈠姟鍑瘉鍒朵綔寮傚父" + msg, e);
/*     */     } finally {
/*     */       try {
/* 376 */         if (proc != null)
/* 377 */           proc.close(); 
/* 378 */         db.close();
/* 379 */       } catch (SQLException ex) {
/* 380 */         throw new AppException("", ex);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 388 */     HBSession session = HBUtil.getHBSession();
/* 389 */     this.ad56 = (Ad56)session.load(Ad56.class, aaz308);
/* 390 */     Query query = session.createQuery("select a from Ad57 a where a.aaz308 = :aaz308");
/* 391 */     query.setLong("aaz308", aaz308.longValue());
/* 392 */     List<Ad57> list = query.list();
/* 393 */     for (int i = 0; i < list.size(); i++) {
/* 394 */       if (i == list.size() - 1) {
/* 395 */         this.ead028 = String.valueOf(this.ead028) + ((Ad57)list.get(i)).getEad028();
/*     */       } else {
/* 397 */         this.ead028 = String.valueOf(this.ead028) + ((Ad57)list.get(i)).getEad028() + ",";
/*     */       } 
/*     */     } 
/*     */   }
/*     */   public Long getAaz308() {
/* 402 */     return this.aaz308;
/*     */   }
/*     */   
/*     */   public void setAaz308(Long aaz308) {
/* 406 */     this.aaz308 = aaz308;
/*     */   }
/*     */   
/*     */   public FinanceCertificateAllDTO getDto() {
/* 410 */     return this.dto;
/*     */   }
/*     */   
/*     */   public void setDto(FinanceCertificateAllDTO dto) {
/* 414 */     this.dto = dto;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\finance\bs\FinanceCertificateAllBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
