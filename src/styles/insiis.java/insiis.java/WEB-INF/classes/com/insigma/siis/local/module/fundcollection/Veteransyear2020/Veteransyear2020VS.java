/*     */ package WEB.com.insigma.siis.local.module.fundcollection.Veteransyear2020;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac10;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesPublicBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ty01;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.Ac45DTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.FillmedYearApplyBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.FreelanceFillYearBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.StaffFillMed;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.StaffFillMedCollectionBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.SubsequentCollectionCalculateIntFace;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.SubsequentCollectionDTO;
/*     */ import com.insigma.siis.local.module.fundcollection.Veteransyear2020.Ty01DTO;
/*     */ import com.insigma.siis.local.module.fundcollection.Veteransyear2020.Veteransyear2020DTO;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.sql.SQLException;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Veteransyear2020VS
/*     */   extends VSSupport
/*     */ {
/*     */   private Long sno;
/*     */   
/*     */   public Long getSno() {
/*  46 */     return this.sno;
/*     */   }
/*     */   public void setSno(Long sno) {
/*  49 */     this.sno = sno;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<KeyAndValueDTO<Long, String>> getOrg(Long aac001) throws AppException {
/*  58 */     List<KeyAndValueDTO<Long, String>> list = (new ArchivesPublicBS()).getMedInsuranceCompany(aac001);
/*  59 */     if (list == null || list.size() < 1)
/*     */     {
/*  61 */       throw new AppException("鏈壘鍒颁汉鍛樺弬淇濆崟浣嶏紒");
/*     */     }
/*  63 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String cheakyibao(Long aac001) {
/*  72 */     HBSession sess = HBUtil.getHBSession();
/*  73 */     List<Ac20> li_ac20 = sess.createQuery("from Ac20 where aae140='20' and aac031='1' and aac001=" + aac001).list();
/*  74 */     if (li_ac20.size() > 0) {
/*  75 */       if (((Ac20)li_ac20.get(0)).getEzd001().equals("20")) {
/*  76 */         return "璇ヤ汉鍛樺凡鍙傚姞缁熶簩";
/*     */       }
/*  78 */       if (((Ac20)li_ac20.get(0)).getEzd001().equals("24")) {
/*  79 */         return "璇ヤ汉鍛樺凡鍙傚姞缁熶竴";
/*     */       }
/*  81 */       return null;
/*     */     } 
/*  83 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String cheakty(Long aac001) {
/*  92 */     HBSession sess = HBUtil.getHBSession();
/*  93 */     Query query = sess.createQuery("from Ty01 a where   a.aac001=:aac001 and flag='0'");
/*  94 */     query.setLong("aac001", aac001.longValue());
/*  95 */     List<Ty01> ty01Lst = query.list();
/*  96 */     Ty01 ty01 = new Ty01();
/*  97 */     if (ty01Lst != null && !ty01Lst.isEmpty()) {
/*  98 */       return "璇ヤ汉鍛樺湪閫€褰瑰啗浜哄悕鍗曚腑";
/*     */     }
/* 100 */     return null;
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
/*     */   public Ac20 getInsur(Long aac001, String aae140) {
/* 112 */     return (new FreelanceFillYearBS()).getInsur(aac001, aae140);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Ac20 injoy(Long aac001) throws AppException {
/* 121 */     return (new FreelanceFillYearBS()).injoy(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Ac10> getMedicareMonth(Long aac001) {
/* 131 */     return (new FreelanceFillYearBS()).getMedicareMonth(aac001);
/*     */   }
/*     */   
/*     */   public Ty01DTO getTy01(Long aac001, Long aaz159) throws AppException, SQLException {
/* 135 */     HBSession session = HBUtil.getHBSession();
/* 136 */     Query query = session.createQuery("from Ty01 a where   a.aac001=:aac001 ");
/* 137 */     query.setLong("aac001", aac001.longValue());
/* 138 */     Long ym = (new SysCal()).getOpym();
/* 139 */     List<Ty01> ty01Lst = query.list();
/* 140 */     Ty01 ty01 = new Ty01();
/* 141 */     if (ty01Lst != null && !ty01Lst.isEmpty()) {
/* 142 */       ty01 = ty01Lst.get(0);
/*     */     } else {
/* 144 */       throw new AppException("璇ヤ汉鍛樻湭鍦ㄩ€€褰瑰啗浜哄悕鍗曚腑锛岃鏍稿疄锛?);
/*     */     } 
/*     */     
/* 147 */     Long aac030_az = ty01.getAac030_az();
/* 148 */     Long aac031_az = ty01.getAac031_az();
/* 149 */     Long month_az = ty01.getMonth_az();
/* 150 */     Long ybkb = ty01.getYbkb();
/* 151 */     Long aac030_fy = ty01.getAac030_fy();
/* 152 */     Long aac031_fy = ty01.getAac031_fy();
/* 153 */     Long month_fy = ty01.getMonth_fy();
/* 154 */     Long ljyf = Long.valueOf(0L);
/* 155 */     String aab301 = ty01.getAab301();
/* 156 */     if (month_az.longValue() == 0L) {
/* 157 */       ljyf = getmonth(aac031_fy, Long.valueOf(201901L));
/*     */     } else {
/* 159 */       ljyf = getmonth(aac031_az, Long.valueOf(201901L));
/*     */     } 
/*     */     
/* 162 */     Long ybnx = Long.valueOf(0L);
/* 163 */     if (month_az.longValue() == 0L) {
/* 164 */       ybnx = getyb12nx(aaz159, aac031_fy);
/*     */     } else {
/* 166 */       ybnx = getyb12nx(aaz159, aac031_az);
/*     */     } 
/*     */     
/* 169 */     Long tydjnx = Long.valueOf(ljyf.longValue() - ybnx.longValue());
/*     */     
/* 171 */     Long tystnx = Long.valueOf(0L);
/* 172 */     Long tybjnx = Long.valueOf(0L);
/* 173 */     if (tydjnx.longValue() <= month_fy.longValue()) {
/* 174 */       tybjnx = tydjnx;
/*     */     } else {
/* 176 */       tybjnx = month_fy;
/*     */     } 
/* 178 */     if (aac030_az.longValue() < 201207L && month_az.longValue() != 0L) {
/* 179 */       tystnx = getmonth(aac030_az, Long.valueOf(201207L));
/*     */     }
/* 181 */     if (tystnx.longValue() > month_az.longValue()) {
/* 182 */       tystnx = month_az;
/*     */     }
/* 184 */     Ty01DTO dto = new Ty01DTO();
/*     */     
/* 186 */     dto.setAac030_az(aac030_az);
/* 187 */     dto.setAac031_az(aac031_az);
/* 188 */     dto.setAac030_fy(aac030_fy);
/* 189 */     dto.setAac031_fy(aac031_fy);
/* 190 */     dto.setMonth_az(month_az);
/* 191 */     dto.setMonth_fy(month_fy);
/* 192 */     dto.setTydjnx(tydjnx);
/* 193 */     dto.setTystnx(tystnx);
/* 194 */     dto.setTybjnx(tybjnx);
/* 195 */     dto.setAab301(aab301);
/* 196 */     dto.setYbkb(ybkb);
/* 197 */     return dto;
/*     */   }
/*     */   
/*     */   public Long getmonth(Long start, Long end) {
/* 201 */     String endnf = String.valueOf(end).substring(0, 4);
/* 202 */     String endyf = String.valueOf(end).substring(4, 6);
/* 203 */     String startnf = String.valueOf(start).substring(0, 4);
/* 204 */     String startyf = String.valueOf(start).substring(4, 6);
/* 205 */     long ljyf = (Long.valueOf(endnf).longValue() - Long.valueOf(startnf).longValue()) * 12L + Long.valueOf(endyf).longValue() - Long.valueOf(startyf).longValue();
/* 206 */     return Long.valueOf(ljyf);
/*     */   }
/*     */   
/*     */   public Long getyb12nx(Long aaz159, Long nx) throws AppException, SQLException {
/* 210 */     HBSession sess = HBUtil.getHBSession();
/* 211 */     CommonQueryBS query = new CommonQueryBS();
/* 212 */     query.setConnection(sess.connection());
/* 213 */     String sql = "Select Nvl(Sum(Eac003), 0) nx From (Select Distinct Aae003, Eac003 From Ac43 Where aaz159 = " + 
/*     */ 
/*     */       
/* 216 */       aaz159 + 
/* 217 */       " And Aae140 ='20' " + 
/* 218 */       " And Eac002 = '0'" + 
/* 219 */       " And Aae017 = '0'" + 
/* 220 */       " and aae078='1'" + 
/* 221 */       " and Aae003<=201901" + 
/* 222 */       " And Aae003 >" + nx + " )";
/* 223 */     query.setQuerySQL(sql);
/* 224 */     Vector<?> vector = query.query();
/* 225 */     Iterator<?> iterator = vector.iterator();
/* 226 */     Long Ylnx15 = Long.valueOf(0L);
/* 227 */     if (iterator.hasNext()) {
/* 228 */       HashMap tmp = (HashMap)iterator.next();
/* 229 */       Ylnx15 = Long.valueOf(tmp.get("nx").toString());
/*     */     } 
/* 231 */     return Ylnx15;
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
/*     */   public List<Ac45DTO> calculate(String grid, String aaa121, String aaa115, String eaa035, String eaz133) throws AppException {
/* 257 */     JSONArray jList = JSONArray.fromObject(grid);
/* 258 */     SubsequentCollectionDTO dto = new SubsequentCollectionDTO();
/* 259 */     dto.setAaa115(aaa115);
/* 260 */     dto.setAaa121(aaa121);
/* 261 */     dto.setEaz133(eaz133);
/* 262 */     for (int i = 0; i < jList.size(); i++) {
/* 263 */       JSONObject jObj = jList.getJSONObject(i);
/* 264 */       Long eaz036 = Long.valueOf(jObj.getLong("eaz036"));
/* 265 */       Long eaz037 = Long.valueOf(jObj.getLong("eaz037"));
/* 266 */       double aic020 = jObj.getDouble("aic020");
/* 267 */       double eaa048 = jObj.getDouble("eaa048");
/* 268 */       Long aaz157 = Long.valueOf(jObj.getLong("aaz157"));
/* 269 */       Long aaz159 = Long.valueOf(jObj.getLong("aaz159"));
/* 270 */       String aac003 = jObj.getString("aac003");
/* 271 */       String aae140 = jObj.getString("aae140");
/* 272 */       String ezd001 = jObj.getString("ezd001");
/* 273 */       String aab033 = jObj.getString("aab033");
/* 274 */       Long eac003 = Long.valueOf(jObj.getLong("eac003"));
/* 275 */       dto.setParameters(aaz159, aaz157, aac003, aae140, ezd001, aic020, eaa048, aab033, eac003, eaz036, eaz037);
/*     */     } 
/*     */     
/* 278 */     return (new StaffFillMed()).calculate(dto, (SubsequentCollectionCalculateIntFace)new StaffFillMedCollectionBS(), false);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save(Veteransyear2020DTO dto) throws AppException {
/* 286 */     HBSession sess = HBUtil.getHBSession();
/* 287 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 288 */     logDto.setAaa121(dto.getAaa121());
/*     */     
/* 290 */     if (!"250194".equals(dto.getAaz001()) && 250194L != dto.getAaz001().longValue()) {
/* 291 */       throw new AppException("蹇呴』鍦?00093鍗曚綅涓嬭繘琛岃ˉ缂?");
/*     */     }
/*     */     
/* 294 */     SubsequentCollectionDTO collectiondto = new SubsequentCollectionDTO();
/* 295 */     BeanUtil.propertyCopy(dto, collectiondto);
/* 296 */     JSONArray jList = JSONArray.fromObject(dto.getGrid1Data());
/* 297 */     for (int i = 0; i < jList.size(); i++) {
/* 298 */       JSONObject jObj = jList.getJSONObject(i);
/* 299 */       Long eaz036 = Long.valueOf(jObj.getLong("eaz036"));
/* 300 */       Long eaz037 = Long.valueOf(jObj.getLong("eaz037"));
/* 301 */       double aic020 = jObj.getDouble("aic020");
/* 302 */       double eaa048 = jObj.getDouble("eaa048");
/* 303 */       Long aaz157 = Long.valueOf(jObj.getLong("aaz157"));
/* 304 */       Long aaz159 = Long.valueOf(jObj.getLong("aaz159"));
/* 305 */       String aac003 = jObj.getString("aac003");
/* 306 */       String aae140 = jObj.getString("aae140");
/* 307 */       String ezd001 = jObj.getString("ezd001");
/*     */       
/* 309 */       String aab033 = dto.getAab033();
/* 310 */       Long eac003 = Long.valueOf(jObj.getLong("eac003"));
/* 311 */       collectiondto.setParameters(aaz159, aaz157, aac003, aae140, ezd001, aic020, eaa048, aab033, eac003, eaz036, eaz037);
/*     */     } 
/* 313 */     if (dto.getTystnx().longValue() >= 0L && dto.getTystnx() != null) {
/* 314 */       Query query_ac10 = sess.createQuery("from Ac10 a where a.aac001=:aac001 and a.aac155='TYSTNX'");
/* 315 */       query_ac10.setLong("aac001", Long.valueOf(dto.getAac001()).longValue());
/* 316 */       if (query_ac10.list().size() > 0) {
/* 317 */         throw new AppException("璇ヤ汉鍛樺凡瀛樺湪閫€褰瑰啗浜鸿ˉ缂磋褰曪紝璇峰嬁澶氭琛ョ即锛?);
/*     */       }
/* 319 */       Ac10 ac10 = new Ac10();
/* 320 */       ac10.setAac155("TYSTNX");
/* 321 */       ac10.setAac156(String.valueOf(dto.getTystnx()));
/* 322 */       ac10.setAac001(Long.valueOf(dto.getAac001()));
/* 323 */       ac10.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 324 */       sess.save(ac10);
/*     */     } 
/*     */     
/* 327 */     if (dto.getTybjnx().longValue() >= 0L && dto.getTybjnx() != null) {
/* 328 */       Query query_ac10 = sess.createQuery("from Ac10 a where a.aac001=:aac001 and a.aac155='TYBJNX'");
/* 329 */       query_ac10.setLong("aac001", Long.valueOf(dto.getAac001()).longValue());
/* 330 */       if (query_ac10.list().size() > 0) {
/* 331 */         throw new AppException("璇ヤ汉鍛樺凡瀛樺湪閫€褰瑰啗浜鸿ˉ缂磋褰曪紝璇峰嬁澶氭琛ョ即锛?);
/*     */       }
/* 333 */       Ac10 ac10 = new Ac10();
/* 334 */       ac10.setAac155("TYBJNX");
/* 335 */       ac10.setAac156(String.valueOf(dto.getTybjnx()));
/* 336 */       ac10.setAac001(Long.valueOf(dto.getAac001()));
/* 337 */       ac10.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 338 */       sess.save(ac10);
/*     */     } 
/*     */     
/* 341 */     Query query_ty01 = sess.createQuery("from Ty01 a where a.aac001=:aac001 and flag='0'");
/* 342 */     query_ty01.setLong("aac001", Long.valueOf(dto.getAac001()).longValue());
/* 343 */     if (query_ty01.list().size() > 0) {
/* 344 */       Ty01 ty01 = query_ty01.list().get(0);
/* 345 */       ty01.setFlag("1");
/* 346 */       sess.update(ty01);
/*     */     } else {
/* 348 */       throw new AppException("璇ヤ汉鍛樺凡瀛樺湪閫€褰瑰啗浜鸿ˉ缂磋褰曪紝璇峰嬁澶氭琛ョ即锛?);
/*     */     } 
/*     */     
/* 351 */     List<Ac45DTO> list = (new StaffFillMed()).calculate(collectiondto, (SubsequentCollectionCalculateIntFace)new StaffFillMedCollectionBS(), false);
/*     */     
/* 353 */     if (list == null || list.size() < 1)
/* 354 */       throw new AppException("娌℃湁闇€瑕佺即璐圭殑淇℃伅锛?); 
/* 355 */     for (Ac45DTO ac45dto : list) {
/* 356 */       ac45dto.setAaz001(dto.getAaz001());
/* 357 */       ac45dto.setEab009(dto.getEab009());
/*     */     } 
/*     */     
/*     */     try {
/* 361 */       this.sno = BusinessLogBS.initializeBusLog(dto.getAaa121(), "1");
/* 362 */       collectiondto.setSno(this.sno);
/* 363 */     } catch (Exception e) {
/* 364 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */     } 
/* 366 */     (new FreelanceFillYearBS(this.sno)).save(list);
/* 367 */     AuditManager.addAudit(this.sno);
/* 368 */     PrintManager.addBillPrint("YB0000002", "", "sno " + this.sno, true, 1);
/* 369 */     PrintManager.addBillPrint("YB0000003", "", "sno " + this.sno, true, 2);
/* 370 */     PrintManager.addBillPrint("YB0000005", "", "sno " + this.sno, true, 3);
/* 371 */     PrintManager.addBillPrint("YB0000004", "", "sno " + this.sno, true, 4);
/* 372 */     return this.sno;
/*     */   }
/*     */   
/*     */   public void audit(Long businessID) throws AppException {
/* 376 */     (new FillmedYearApplyBS(businessID)).audit((SubsequentCollectionCalculateIntFace)new StaffFillMedCollectionBS());
/* 377 */     PrintManager.addBillPrint("YB0000004", "", "sno " + OpLogManager.getOpseno(), true, 1);
/* 378 */     BusinessLogBS.auditBusLog(businessID, "1", "1");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\Veteransyear2020\Veteransyear2020VS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
