/*     */ package WEB.com.insigma.siis.local.module.fundcollection.delaypaymentJBYL;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.siis.local.business.accountmanage.entity.GG21;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopertyDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac10;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20ac25;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.bs.YearPolicyParaBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ae10;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.FreelanceFillYearBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalCommonBS;
/*     */ import com.insigma.siis.local.module.fundcollection.delaypaymentJBYL.DelaypaymentJBYLForm;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.CheckAae140DTO;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class DelaypaymentJBYLVS
/*     */   extends VSSupport
/*     */ {
/*     */   public String gettxsj(String aac001) throws AppException {
/*  75 */     HBSession session = HBUtil.getHBSession();
/*  76 */     String aae002 = null;
/*  77 */     StringBuffer sql = new StringBuffer();
/*  78 */     sql.append("SELECT to_char(max(aae036),'yyyymm') aae002 FROM sbds_userlog WHERE functionid='4d55404f1294d5251a3dcf0d1a8a0512' and eae024='0' and aac001='" + aac001 + "'");
/*  79 */     CommonQueryBS query = new CommonQueryBS();
/*  80 */     query.setConnection(session.connection());
/*  81 */     query.setQuerySQL(sql.toString());
/*  82 */     Vector<?> vector = query.query();
/*  83 */     Iterator<?> iterator = vector.iterator();
/*  84 */     String aab001 = null;
/*  85 */     if (iterator.hasNext()) {
/*  86 */       while (iterator.hasNext()) {
/*  87 */         HashMap tmp = (HashMap)iterator.next();
/*  88 */         aae002 = tmp.get("aae002").toString();
/*     */       } 
/*     */     } else {
/*  91 */       throw new AppException("璇ヤ汉鍛樻湭鍋氬湪鑱岃浆閫€浼?);
/*     */     } 
/*  93 */     return aae002;
/*     */   }
/*     */   public String getAaz001JBYLAac001(Long aac001) throws AppException {
/*  96 */     HBSession sess = HBUtil.getHBSession();
/*  97 */     Query queryAc20 = sess.createQuery("from Ac20 where aae140='20' and aac001=:aac001");
/*  98 */     queryAc20.setLong("aac001", aac001.longValue());
/*  99 */     List<Ac20> ac20List = queryAc20.list();
/* 100 */     if (ac20List.size() > 0) {
/* 101 */       List<Ab01> ab01List = sess.createQuery("from Ab01 a where a.aaz001='" + ((Ac20)ac20List.get(0)).getAaz001() + "'").list();
/* 102 */       if (ab01List.size() <= 0) {
/* 103 */         throw new AppException("鍗曚綅缂栫爜涓嶅瓨鍦?);
/*     */       }
/* 105 */       Ab01 ab01 = ab01List.get(0);
/*     */       
/* 107 */       return ab01.getAab001();
/*     */     } 
/* 109 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<Ac10> getMedicareMonth(Long aac001) {
/* 114 */     return (new FreelanceFillYearBS()).getMedicareMonth(aac001);
/*     */   }
/*     */   
/*     */   public String checkzt(Long aac001) throws AppException {
/* 118 */     HBSession sess = HBUtil.getHBSession();
/* 119 */     Query queryAc20 = sess.createQuery("from Ac20 where aae140='20' and aac001=:aac001");
/* 120 */     queryAc20.setLong("aac001", aac001.longValue());
/* 121 */     List<Ac20> ac20List = queryAc20.list();
/* 122 */     if (ac20List != null && !ac20List.isEmpty()) {
/* 123 */       for (int i = 0; i < ac20List.size(); i++) {
/* 124 */         Ac20 ac20 = ac20List.get(i);
/* 125 */         if (!"".equals(ac20.getAac031()) && ac20.getAac031() != null && 
/* 126 */           !ac20.getAac031().equals("3")) {
/* 127 */           return "璇ヤ汉鍛樿亴宸ュ尰淇濈即璐圭姸鎬侀潪缁堟鐘舵€?;
/*     */         }
/*     */       } 
/*     */     } else {
/*     */       
/* 132 */       return "璇ヤ汉鍛樻棤鑱屽伐鍖讳繚闄╃";
/*     */     } 
/*     */     
/* 135 */     Query queryAc25 = sess.createQuery("from Ac20ac25 where aae140='20' and aac001=:aac001");
/* 136 */     queryAc25.setLong("aac001", aac001.longValue());
/* 137 */     List<Ac20ac25> ac25List = queryAc25.list();
/* 138 */     if (ac25List != null && !ac25List.isEmpty()) {
/* 139 */       for (int i = 0; i < ac25List.size(); i++) {
/* 140 */         Ac20ac25 ac25 = ac25List.get(i);
/* 141 */         if (!"".equals(ac25.getAac031()) && ac25.getAac031() != null && 
/* 142 */           !ac25.getAac031().equals("3")) {
/* 143 */           return "璇ヤ汉鍛樿亴宸ュ尰淇濈即璐圭姸鎬侀潪缁堟鐘舵€?;
/*     */         }
/*     */       } 
/*     */     } else {
/*     */       
/* 148 */       return "璇ヤ汉鍛樻棤鑱屽伐鍖讳繚闄╃";
/*     */     } 
/*     */     
/* 151 */     Query queryAc02 = sess.createQuery("from Ac02 where aae140='20' and aac001=:aac001");
/* 152 */     queryAc02.setLong("aac001", aac001.longValue());
/* 153 */     List<Ac02> ac02List = queryAc02.list();
/* 154 */     if (ac02List != null && !ac02List.isEmpty()) {
/* 155 */       for (int i = 0; i < ac02List.size(); i++) {
/* 156 */         Ac02 ac02 = ac02List.get(i);
/* 157 */         if (!"".equals(ac02.getEac070()) && ac02.getEac070() != null && 
/* 158 */           ac02.getEac070().equals("0")) {
/* 159 */           return "璇ヤ汉鍛樿亴宸ュ尰淇濈姸鎬佷负鍦ㄨ亴鐘舵€?;
/*     */         }
/*     */       } 
/*     */     } else {
/*     */       
/* 164 */       return "璇ヤ汉鍛樻棤鑱屽伐鍖讳繚闄╃";
/*     */     } 
/* 166 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long save(DelaypaymentJBYLForm form) throws AppException {
/* 175 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 176 */     logDto.setAaa121("A20146");
/* 177 */     Long aaz002 = null;
/*     */     try {
/* 179 */       aaz002 = BusinessLogBS.initializeBusLog("A20146", "1");
/* 180 */     } catch (Exception e) {
/* 181 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 183 */     HBSession sess = HBUtil.getHBSession();
/* 184 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 185 */     eventDto.setAaz002(aaz002);
/* 186 */     eventDto.setAaz309("GG21");
/* 187 */     Long aaz308 = null;
/*     */     try {
/* 189 */       aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 190 */     } catch (Exception e) {
/* 191 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */     } 
/* 193 */     if (form.getAic004() != null && !"".equals(form.getAic004())) {
/* 194 */       Query query = sess.createQuery("from GG21 a where   a.aac001=:aac001 ");
/* 195 */       query.setLong("aac001", form.getAac001().longValue());
/* 196 */       List<GG21> gg21Lst = query.list();
/*     */       
/* 198 */       if (gg21Lst != null && !gg21Lst.isEmpty()) {
/* 199 */         for (int i = 0; i < gg21Lst.size(); i++) {
/* 200 */           GG21 gG21 = gg21Lst.get(i);
/* 201 */           gG21.setYxbj("0");
/* 202 */           sess.update(gG21);
/*     */         } 
/* 204 */         GG21 gg21 = new GG21();
/* 205 */         gg21.setAaz002(aaz002);
/* 206 */         gg21.setAaz001(form.getAaz001());
/* 207 */         gg21.setAac001(form.getAac001());
/* 208 */         gg21.setYxbj("1");
/* 209 */         gg21.setMonth(form.getMonth());
/* 210 */         gg21.setAic004(form.getAic004());
/* 211 */         gg21.setAic005(form.getAic005());
/* 212 */         gg21.setAae030(form.getAae030());
/* 213 */         gg21.setAae002(Long.valueOf(String.valueOf(DateUtil.sysDateToNum()).substring(0, 6)));
/* 214 */         gg21.setAae036(HBUtil.getSysdate());
/* 215 */         sess.save(gg21);
/*     */       } else {
/*     */         
/* 218 */         GG21 gg21 = new GG21();
/* 219 */         gg21.setAaz002(aaz002);
/* 220 */         gg21.setAaz001(form.getAaz001());
/* 221 */         gg21.setAac001(form.getAac001());
/* 222 */         gg21.setYxbj("1");
/* 223 */         gg21.setAae030(form.getAae030());
/* 224 */         gg21.setMonth(form.getMonth());
/* 225 */         gg21.setAic004(form.getAic004());
/* 226 */         gg21.setAic005(form.getAic005());
/* 227 */         gg21.setAae002(Long.valueOf(String.valueOf(DateUtil.sysDateToNum()).substring(0, 6)));
/* 228 */         gg21.setAae036(HBUtil.getSysdate());
/* 229 */         sess.save(gg21);
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 234 */     if (form.getAic004() != null && !"".equals(form.getAic004()) && 
/* 235 */       "1".equals(form.getAic004())) {
/* 236 */       Query query = sess.createQuery("from Ac20 a where a.aac001=:aac001 and aac031='3' and aae140 in('20','21') ");
/* 237 */       query.setLong("aac001", form.getAac001().longValue());
/* 238 */       List<Ac20> ac20Lst = query.list();
/* 239 */       if (ac20Lst != null && !ac20Lst.isEmpty()) {
/* 240 */         for (int i = 0; i < ac20Lst.size(); i++) {
/* 241 */           Ac20 ac20 = ac20Lst.get(i);
/* 242 */           Long aaz001 = ac20.getAaz001();
/* 243 */           Query query5 = sess.createQuery("from Ae10 a where a.aaz001=:aaz001 ");
/* 244 */           query5.setLong("aaz001", aaz001.longValue());
/* 245 */           List<Ae10> ae10Lst = query5.list();
/* 246 */           if (ae10Lst != null && !ae10Lst.isEmpty()) {
/* 247 */             Ae10 ae10 = ae10Lst.get(0);
/* 248 */             if ("330402".equals(ae10.getAab301())) {
/* 249 */               ac20.setAac031("1");
/* 250 */               ac20.setEaz132("1");
/* 251 */               ac20.setAaz001(Long.valueOf(246852L));
/* 252 */               ac20.setAae030(form.getAae030());
/* 253 */               YearPolicyParaBS bs = new YearPolicyParaBS();
/* 254 */               SysCal syscal = new SysCal();
/* 255 */               Long aae003 = syscal.getOpym();
/* 256 */               Double aic020_upper = Double.valueOf(bs.getYearPolicyPara("95", aae003));
/* 257 */               if ("20".equals(ac20.getAae140())) {
/* 258 */                 ac20.setAaz289(Long.valueOf(2008L));
/*     */               }
/* 260 */               ac20.setAic020(aic020_upper);
/* 261 */               ac20.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 262 */               ac20.setAae036(HBUtil.getSysdate());
/* 263 */               ac20.setAaz308(aaz308);
/* 264 */               sess.update(ac20);
/*     */             } 
/* 266 */             if ("330411".equals(ae10.getAab301())) {
/* 267 */               ac20.setAac031("1");
/* 268 */               ac20.setEaz132("1");
/* 269 */               ac20.setAaz001(Long.valueOf(1169L));
/* 270 */               YearPolicyParaBS bs = new YearPolicyParaBS();
/* 271 */               SysCal syscal = new SysCal();
/* 272 */               Long aae003 = syscal.getOpym();
/* 273 */               ac20.setAae030(form.getAae030());
/* 274 */               Double aic020_upper = Double.valueOf(bs.getYearPolicyPara("95", aae003));
/* 275 */               if ("20".equals(ac20.getAae140())) {
/* 276 */                 ac20.setAaz289(Long.valueOf(2008L));
/*     */               }
/* 278 */               ac20.setAic020(aic020_upper);
/* 279 */               ac20.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 280 */               ac20.setAae036(HBUtil.getSysdate());
/* 281 */               ac20.setAaz308(aaz308);
/* 282 */               sess.update(ac20);
/*     */             } 
/*     */           } else {
/* 285 */             throw new AppException("璇ヤ汉鍛樺崟浣嶄俊鎭湁璇?);
/*     */           } 
/*     */         } 
/*     */       } else {
/*     */         
/* 290 */         throw new AppException("璇ヤ汉鍛樺熀鏈尰鐤楅潪缁堟缂磋垂");
/*     */       } 
/* 292 */       Query query1 = sess.createQuery("from Ac02 a where a.aac001=:aac001 and eac070<>0 and aae140 in('20','21') ");
/* 293 */       query1.setLong("aac001", form.getAac001().longValue());
/* 294 */       List<Ac02> ac02Lst = query1.list();
/* 295 */       if (ac02Lst != null && !ac02Lst.isEmpty()) {
/* 296 */         for (int i = 0; i < ac02Lst.size(); i++) {
/* 297 */           Ac02 ac02 = ac02Lst.get(i);
/* 298 */           ac02.setEac070("0");
/* 299 */           ac02.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 300 */           ac02.setAae036(HBUtil.getSysdate());
/* 301 */           ac02.setAaz308(aaz308);
/* 302 */           sess.update(ac02);
/*     */         } 
/*     */       } else {
/* 305 */         throw new AppException("璇ヤ汉鍛樹韩鍙楀緟閬囩姸鎬佷负鍦ㄨ亴");
/*     */       } 
/*     */     } 
/*     */     
/* 309 */     PrintManager.addBillPrint("YB0000010", "", "AAZ002 " + aaz002, true, 1);
/* 310 */     AuditManager.addAudit(aaz002);
/* 311 */     return aaz002;
/*     */   }
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 316 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/* 317 */     HBSession sess = HBUtil.getHBSession();
/* 318 */     Query query = sess.createQuery("from GG21 a where a.aaz002=:aaz002 and a.yxbj='1' ");
/* 319 */     query.setLong("aaz002", aaz002.longValue());
/* 320 */     List<GG21> gg21Lst = query.list();
/* 321 */     if (gg21Lst != null && !gg21Lst.isEmpty()) {
/* 322 */       GG21 gg21 = gg21Lst.get(0);
/* 323 */       if ("1".equals(gg21.getAic004())) {
/* 324 */         SysCal syscal = new SysCal();
/* 325 */         String time = null;
/* 326 */         time = String.valueOf(syscal.getOpym() + "01");
/* 327 */         Date aae035 = DateUtil.compactStringToDate(time);
/* 328 */         ShuXingAlterBS sxAlter = new ShuXingAlterBS();
/* 329 */         PeopertyDTO dto_old = sxAlter.getPeopertyDTO(gg21.getAac001());
/* 330 */         String akc021 = null;
/*     */         try {
/* 332 */           Long ai_flag = Long.valueOf(0L);
/* 333 */           List<CheckAae140DTO> li = checkAae140(gg21.getAac001(), "20");
/* 334 */           if (li != null) {
/* 335 */             ai_flag = Long.valueOf(1L);
/*     */           }
/* 337 */           akc021 = MedicalCommonBS.getChangeQualification(String.valueOf(gg21.getAac001()), "1", dto_old.getEac076(), dto_old.getEac078(), dto_old.getEac077(), "0", aae035, SysUtil.getCacheCurrentUser().getUser().getUsername(), ai_flag);
/* 338 */         } catch (Exception e) {
/* 339 */           throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊", e);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<CheckAae140DTO> checkAae140(Long aac001, String aae140) throws AppException {
/* 351 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/* 352 */     String flag = bs.medicalInsuranceInterrupt(aac001, aae140);
/*     */     
/* 354 */     if (flag.equalsIgnoreCase("false")) {
/* 355 */       return null;
/*     */     }
/* 357 */     List<CheckAae140DTO> list = new ArrayList<CheckAae140DTO>();
/* 358 */     CheckAae140DTO dto = new CheckAae140DTO();
/* 359 */     dto.setAae140(aae140);
/* 360 */     dto.setFlag2(true);
/* 361 */     list.add(dto);
/* 362 */     return list;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\delaypaymentJBYL\DelaypaymentJBYLVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
