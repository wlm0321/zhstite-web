/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.AB02DTO;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.AC01DTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.CollectRuleDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.IdCardManageBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopertyDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonBatchInsureDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PropertyAlterDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsInsureDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac10;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac17;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac21;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac22;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.CheckInsureBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac30;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac31;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelationDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.DeferredContrApplyBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.StaffSubsequentCollectionBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.SubsequentCollectionCalculateIntFace;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.SubsequentCollectionDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac45;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac02DTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac20DTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class AloneInjuryBatchBS
/*     */   extends BSSupport
/*     */ {
/*     */   public Ab01 checkaaz001(Long aaz001) throws AppException {
/*  62 */     HBSession session = HBUtil.getHBSession();
/*  63 */     Query query = session.createQuery("from Ab01 a where a.aaz001=:aaz001");
/*  64 */     query.setLong("aaz001", aaz001.longValue());
/*  65 */     List<Ab01> list = query.list();
/*  66 */     if (list.size() <= 0) {
/*  67 */       throw new AppException("鍗曚綅涓嶅瓨鍦?);
/*     */     }
/*  69 */     Ab01 ab01 = list.get(0);
/*  70 */     return ab01;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<UnitsInsureDTO> findOrgInsInfo(Long aaz001) throws AppException {
/*  81 */     HBSession session = HBUtil.getHBSession();
/*  82 */     SysCal syscal = new SysCal();
/*  83 */     Long aae035 = syscal.getOpym();
/*  84 */     Query query = session
/*  85 */       .createQuery("from Ab02 where aaz001=:aaz001 and aae140='30' and aaz289 not in (3001,3002,3003)");
/*  86 */     query.setLong("aaz001", aaz001.longValue());
/*  87 */     List<Ab02> ab02Lst = query.list();
/*  88 */     List<UnitsInsureDTO> newAb02Lst = new ArrayList<UnitsInsureDTO>();
/*  89 */     if (ab02Lst != null && !ab02Lst.isEmpty()) {
/*  90 */       for (int j = 0; j < ab02Lst.size(); j++) {
/*  91 */         UnitsInsureDTO dto = new UnitsInsureDTO();
/*  92 */         CopyEventBeanExtends.copy(ab02Lst.get(j), dto);
/*  93 */         CollectRuleDTO ruledto = (new UnitsPublicBS())
/*  94 */           .getAic020ByPayBaseControl(dto.getAaz289(), aae035);
/*  95 */         if (ruledto != null) {
/*  96 */           dto.setAae180_lower(ruledto.getAae180_lower());
/*  97 */           dto.setAae180_upper(ruledto.getAae180_upper());
/*     */         } else {
/*  99 */           dto.setAae180_lower(Double.valueOf(0.0D));
/* 100 */           dto.setAae180_upper(Double.valueOf(0.0D));
/*     */         } 
/* 102 */         newAb02Lst.add(dto);
/*     */       } 
/* 104 */       return newAb02Lst;
/*     */     } 
/* 106 */     throw new AppException("璇ュ崟浣嶆病鏈夎鍙傚姞鐨勫伐浼や繚闄╋紒");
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
/*     */   public Boolean checkInsure(Long aac001, Long aaz001) throws AppException {
/* 119 */     HBSession sess = HBUtil.getHBSession();
/* 120 */     String eac145 = "0";
/* 121 */     Query query = sess.createQuery("from Ac10 a where a.aac001=:aac001 and a.aac155='EAC145' and a.aac001=:aac001").setLong("aac001", aac001.longValue());
/* 122 */     if (query.list().size() == 1) {
/* 123 */       Ac10 ac10 = query.list().get(0);
/* 124 */       eac145 = ac10.getAac156();
/*     */     } 
/* 126 */     if (eac145.equals("1")) {
/* 127 */       return Boolean.valueOf(true);
/*     */     }
/* 129 */     query = sess
/* 130 */       .createQuery("from Ac20 a where a.aac001=:aac001 and a.aaz001=:aaz001 and a.aae140 in ('10','11','20')");
/* 131 */     query.setLong("aac001", aac001.longValue());
/* 132 */     query.setLong("aaz001", aaz001.longValue());
/* 133 */     if (query.list().size() > 0) {
/* 134 */       return Boolean.valueOf(false);
/*     */     }
/* 136 */     query = sess
/* 137 */       .createQuery("from Ac22 a where a.aac001=:aac001 and a.aaz001=:aaz001 and a.aae140 in ('10','11','20')");
/* 138 */     query.setLong("aac001", aac001.longValue());
/* 139 */     query.setLong("aaz001", aaz001.longValue());
/* 140 */     if (query.list().size() > 0) {
/* 141 */       return Boolean.valueOf(false);
/*     */     }
/* 143 */     return Boolean.valueOf(true);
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
/*     */   public Boolean checkInjureInsure(Long aac001, Long aaz001) throws AppException {
/* 157 */     HBSession sess = HBUtil.getHBSession();
/* 158 */     Query query = sess
/* 159 */       .createQuery("from Ac20 a where a.aac001=:aac001 and a.aaz001=:aaz001 and a.aae140='30' and a.aac031='1'");
/* 160 */     query.setLong("aac001", aac001.longValue());
/* 161 */     query.setLong("aaz001", aaz001.longValue());
/* 162 */     if (query.list().size() > 0) {
/* 163 */       return Boolean.valueOf(false);
/*     */     }
/* 165 */     return Boolean.valueOf(true);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save(PersonBatchInsureDTO dto) throws AppException {
/* 176 */     ShuXingAlterBS sxAlter = new ShuXingAlterBS();
/* 177 */     UnitsPublicBS payBs = new UnitsPublicBS();
/* 178 */     PersonPublicBS pbs = new PersonPublicBS();
/* 179 */     IdCardManageBS idCardManageBS = new IdCardManageBS();
/* 180 */     CheckInsureBS checkbs = new CheckInsureBS();
/* 181 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/* 182 */     HBSession sess = HBUtil.getHBSession();
/* 183 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 184 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 185 */     eventDto.setAaz002(dto.getAaz002());
/* 186 */     List<AC01DTO> ac01Lst = dto.getAc01List();
/* 187 */     for (int i = 0; i < ac01Lst.size(); i++) {
/* 188 */       String aac013 = ((AC01DTO)dto.getAc01List().get(i)).getAac013();
/* 189 */       String aae135 = ((AC01DTO)dto.getAc01List().get(i)).getAae135();
/* 190 */       List<Ac01> ac01InfoList = bs.findAc01(aae135);
/*     */       
/* 192 */       if (ac01InfoList == null) {
/* 193 */         eventDto.setAaz309("AC17");
/* 194 */         Long aaz308_ac17 = null;
/*     */         try {
/* 196 */           aaz308_ac17 = BusinessLogBS.initializeBusEvent(eventDto);
/* 197 */         } catch (Exception e) {
/* 198 */           throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */         } 
/* 200 */         Ac17 ac17 = new Ac17();
/* 201 */         ac17.setAac003(((AC01DTO)ac01Lst.get(i)).getAac003());
/* 202 */         ac17.setAae135(((AC01DTO)ac01Lst.get(i)).getAae135());
/* 203 */         Long aac001 = Long.valueOf(HBUtil.getSequence("SQ_AAC001"));
/* 204 */         ac17.setAaa084("1");
/* 205 */         ac17.setAac001(aac001);
/* 206 */         ac17.setAaz308(aaz308_ac17);
/* 207 */         ac17.setAaa029("1");
/* 208 */         ac17.setAac009(((AC01DTO)ac01Lst.get(i)).getAac009());
/* 209 */         ac17.setAac005("01");
/* 210 */         String sysdate = DateUtil.sysDateToNum().toString().substring(
/* 211 */             6, 8);
/* 212 */         ac17.setAac007(
/* 213 */             Long.valueOf(((AC01DTO)ac01Lst.get(i)).getAlerttime() + sysdate));
/* 214 */         ac17.setEac001(HBUtil.getSequence("SQ_AAC001"));
/* 215 */         ac17.setAac004(String.valueOf(
/* 216 */               idCardManageBS.getSexFromIdCard(((AC01DTO)ac01Lst.get(i)).getAae135())));
/* 217 */         String time = idCardManageBS.getBirthdayFromIdCard((
/* 218 */             (AC01DTO)ac01Lst.get(i)).getAae135());
/* 219 */         String time2 = String.valueOf(time.substring(0, 4)) + time.substring(5, 7) + 
/* 220 */           time.substring(8, 10);
/* 221 */         ac17.setAac006(Long.valueOf(time2));
/* 222 */         ac17.setAac012(dto.getAac012());
/* 223 */         ac17.setAae147("1");
/* 224 */         ac17.setAac028("1");
/*     */         
/* 226 */         if (pbs.getProvisionalPersonnel(ac17.getAac004(), 
/* 227 */             ac17.getAac009(), ac17.getAac006().toString()) == '1') {
/* 228 */           if (ac17.getAac009().equalsIgnoreCase("31") || 
/* 229 */             ac17.getAac009().equalsIgnoreCase("32") || 
/* 230 */             ac17.getAac009().equalsIgnoreCase("40")) {
/* 231 */             ac17.setEac165("1");
/*     */           } else {
/* 233 */             ac17.setEac165("0");
/*     */           } 
/*     */         } else {
/* 236 */           ac17.setEac165("0");
/*     */         } 
/*     */         
/* 239 */         sess.save(ac17);
/*     */         
/* 241 */         List<Ac02DTO> list = new ArrayList<Ac02DTO>();
/* 242 */         List<AB02DTO> ab02Lst = dto.getAb02List();
/* 243 */         InsuranceRelationDTO relationdto = new InsuranceRelationDTO();
/* 244 */         for (int j = 0; j < ab02Lst.size(); j++) {
/* 245 */           String aae140 = ((AB02DTO)ab02Lst.get(j)).getAae140();
/* 246 */           String aaz289 = ((AB02DTO)ab02Lst.get(j)).getAaz289();
/* 247 */           Ac02DTO ac02dto = new Ac02DTO();
/* 248 */           ac02dto.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/* 249 */           ac02dto.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/* 250 */           ac02dto.setAac001(aac001);
/* 251 */           ac02dto.setEac086(((AB02DTO)ab02Lst.get(j)).getEac086());
/* 252 */           list.add(ac02dto);
/* 253 */           relationdto.setAc02(list);
/* 254 */           eventDto.setAaz309("AC21");
/* 255 */           Long aaz308 = null;
/*     */           try {
/* 257 */             aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 258 */           } catch (Exception e) {
/* 259 */             throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */           } 
/* 261 */           Ac21 ac21 = new Ac21();
/* 262 */           ac21.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/* 263 */           ac21.setAac001(aac001);
/* 264 */           ac21.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/* 265 */           ac21.setAac050(dto.getAac050());
/* 266 */           ac21.setAic001(Long.valueOf(0L));
/*     */           
/* 268 */           ac21.setAac033(Long.valueOf(dto.getAae030()));
/* 269 */           ac21.setAae030(Long.valueOf(dto.getAae030()));
/* 270 */           ac21.setAab050(Long.valueOf(dto.getAae030()));
/* 271 */           ac21.setAac033(Long.valueOf(dto.getAae030()));
/* 272 */           ac21.setAae206(
/* 273 */               Long.valueOf(dto.getAae030().substring(0, 6)));
/* 274 */           ac21.setEac086("0");
/* 275 */           Long aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/* 276 */           ac21.setAaz159(aaz159);
/* 277 */           ac21.setAaz308(aaz308);
/* 278 */           ac21.setAae036(HBUtil.getSysdate());
/* 279 */           ac21.setAae011(name);
/* 280 */           if (Long.valueOf(dto.getAae030()).longValue() > DateUtil.sysDateToNum().longValue()) {
/* 281 */             throw new AppException("鍙樺姩鏃堕棿澶т簬缁忓姙鏃堕棿锛?);
/*     */           }
/* 283 */           ac21.setEac070(dto.getEac070());
/* 284 */           sess.save(ac21);
/*     */           
/* 286 */           eventDto.setAaz309("AC22");
/* 287 */           Long aaz308_ac22 = null;
/*     */           try {
/* 289 */             aaz308_ac22 = 
/* 290 */               BusinessLogBS.initializeBusEvent(eventDto);
/* 291 */           } catch (Exception e) {
/* 292 */             throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */           } 
/* 294 */           Ac22 ac22 = new Ac22();
/* 295 */           ac22.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/* 296 */           ac22.setAaz001(dto.getAaz001());
/* 297 */           ac22.setAac001(aac001);
/* 298 */           ac22.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/* 299 */           ac22.setEzd001(((AB02DTO)ab02Lst.get(j)).getEzd001());
/* 300 */           ac22.setEac066(dto.getEac066());
/* 301 */           ac22.setAac050(dto.getAac050());
/* 302 */           ac22.setAac013(((AC01DTO)ac01Lst.get(i)).getAac013());
/* 303 */           ac22.setAaz289(Long.valueOf(((AB02DTO)ab02Lst.get(j)).getAaz289()));
/* 304 */           ac22.setAab033(((AB02DTO)ab02Lst.get(j)).getAab033());
/*     */           
/* 306 */           ac22.setAae030(Long.valueOf(dto.getAae030()));
/*     */           
/* 308 */           Double aic020 = Double.valueOf(((AC01DTO)ac01Lst.get(i)).getAic020().doubleValue());
/* 309 */           if (((AB02DTO)dto.getAb02List().get(j)).getAae180_lower()
/* 310 */             .doubleValue() < aic020.doubleValue() && 
/* 311 */             aic020.doubleValue() < (
/* 312 */             (AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue()) {
/* 313 */             ac22.setAic020(aic020);
/* 314 */           } else if (((AB02DTO)dto.getAb02List().get(j)).getAae180_lower()
/* 315 */             .doubleValue() > aic020.doubleValue() || (
/* 316 */             (AB02DTO)dto.getAb02List().get(j)).getAae180_lower()
/* 317 */             .doubleValue() == aic020.doubleValue()) {
/* 318 */             ac22.setAic020((
/* 319 */                 (AB02DTO)dto.getAb02List().get(j)).getAae180_lower());
/* 320 */           } else if (((AB02DTO)dto.getAb02List().get(j)).getAae180_upper()
/* 321 */             .doubleValue() < aic020.doubleValue() || (
/* 322 */             (AB02DTO)dto.getAb02List().get(j)).getAae180_upper()
/* 323 */             .doubleValue() == aic020.doubleValue()) {
/* 324 */             ac22.setAic020((
/* 325 */                 (AB02DTO)dto.getAb02List().get(j)).getAae180_upper());
/*     */           } 
/* 327 */           ac22.setAaz308(aaz308_ac22);
/* 328 */           ac22.setAaz159(aaz159);
/* 329 */           ac22.setAaz157(
/* 330 */               Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/* 331 */           ac22.setAae036(HBUtil.getSysdate());
/* 332 */           ac22.setAae011(name);
/* 333 */           sess.save(ac22);
/*     */         }
/*     */       
/*     */       } else {
/*     */         
/* 338 */         InsuranceRelationDTO relationdto = new InsuranceRelationDTO();
/* 339 */         List<AB02DTO> ab02Lst = dto.getAb02List();
/*     */         
/* 341 */         for (int j = 0; j < dto.getAb02List().size(); j++) {
/* 342 */           List<Ac02> ac02InfoList = bs.findAc02((
/* 343 */               (Ac01)ac01InfoList.get(0)).getAac001(), ((AB02DTO)dto.getAb02List().get(j)).getAae140());
/* 344 */           List<Ac02DTO> list = new ArrayList<Ac02DTO>();
/* 345 */           List<Ac20DTO> list1 = new ArrayList<Ac20DTO>();
/*     */           
/* 347 */           if (ac02InfoList == null) {
/* 348 */             String aae140 = ((AB02DTO)ab02Lst.get(j)).getAae140();
/* 349 */             String aaz289 = ((AB02DTO)ab02Lst.get(j)).getAaz289();
/* 350 */             Ac02DTO ac02dto = new Ac02DTO();
/* 351 */             ac02dto.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/* 352 */             ac02dto.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/* 353 */             ac02dto.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/* 354 */             ac02dto.setEac086(((AB02DTO)ab02Lst.get(j)).getEac086());
/* 355 */             list.add(ac02dto);
/* 356 */             relationdto.setAc02(list);
/*     */             
/* 358 */             eventDto.setAaz309("AC21");
/* 359 */             Long aaz308 = null;
/*     */             try {
/* 361 */               aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 362 */             } catch (Exception e) {
/* 363 */               throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */             } 
/* 365 */             Ac21 ac21 = new Ac21();
/* 366 */             ac21.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/* 367 */             ac21.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/* 368 */             ac21.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/* 369 */             ac21.setAac050(dto.getAac050());
/*     */             
/* 371 */             ac21.setAae030(Long.valueOf(dto.getAae030()));
/* 372 */             ac21.setAab050(Long.valueOf(dto.getAae030()));
/* 373 */             ac21.setAac033(Long.valueOf(dto.getAae030()));
/* 374 */             ac21.setAae206(
/* 375 */                 Long.valueOf(dto.getAae030().substring(0, 6)));
/*     */             
/* 377 */             ac21.setAic001(Long.valueOf(0L));
/* 378 */             ac21.setEac086("0");
/* 379 */             Long aaz159 = Long.valueOf(
/* 380 */                 HBUtil.getSequence("SQ_AAZ159"));
/* 381 */             ac21.setAaz159(aaz159);
/* 382 */             ac21.setAaz308(aaz308);
/* 383 */             ac21.setAae036(HBUtil.getSysdate());
/* 384 */             ac21.setAae011(name);
/* 385 */             if (Long.valueOf(dto.getAae030()).longValue() > 
/* 386 */               DateUtil.sysDateToNum().longValue()) {
/* 387 */               throw new AppException("鍙樺姩鏃堕棿澶т簬缁忓姙鏃堕棿锛?);
/*     */             }
/* 389 */             ac21.setEac070(dto.getEac070());
/* 390 */             sess.save(ac21);
/*     */             
/* 392 */             eventDto.setAaz309("AC22");
/* 393 */             Long aaz308_ac22 = null;
/*     */             try {
/* 395 */               aaz308_ac22 = 
/* 396 */                 BusinessLogBS.initializeBusEvent(eventDto);
/* 397 */             } catch (Exception e) {
/* 398 */               throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */             } 
/* 400 */             Ac22 ac22 = new Ac22();
/* 401 */             ac22.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/* 402 */             ac22.setAaz001(dto.getAaz001());
/* 403 */             ac22.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/* 404 */             ac22.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/* 405 */             ac22.setEzd001(((AB02DTO)ab02Lst.get(j)).getEzd001());
/* 406 */             ac22.setEac066(dto.getEac066());
/* 407 */             ac22.setAac050(dto.getAac050());
/* 408 */             ac22.setAac013(((AC01DTO)ac01Lst.get(i)).getAac013());
/* 409 */             ac22
/* 410 */               .setAaz289(Long.valueOf(((AB02DTO)ab02Lst.get(j))
/* 411 */                   .getAaz289()));
/* 412 */             ac22.setAab033(((AB02DTO)ab02Lst.get(j)).getAab033());
/*     */             
/* 414 */             ac22.setAae030(Long.valueOf(dto.getAae030()));
/*     */             
/* 416 */             Double aic020 = Double.valueOf(((AC01DTO)ac01Lst.get(i))
/* 417 */                 .getAic020().doubleValue());
/* 418 */             if (((AB02DTO)dto.getAb02List().get(j)).getAae180_lower()
/* 419 */               .doubleValue() < aic020.doubleValue() && 
/* 420 */               aic020.doubleValue() < (
/* 421 */               (AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue()) {
/* 422 */               ac22.setAic020(aic020);
/* 423 */             } else if (((AB02DTO)dto.getAb02List().get(j)).getAae180_lower()
/* 424 */               .doubleValue() > aic020.doubleValue() || (
/* 425 */               (AB02DTO)dto.getAb02List().get(j)).getAae180_lower()
/* 426 */               .doubleValue() == aic020.doubleValue()) {
/* 427 */               ac22.setAic020((
/* 428 */                   (AB02DTO)dto.getAb02List().get(j)).getAae180_lower());
/* 429 */             } else if (((AB02DTO)dto.getAb02List().get(j)).getAae180_upper()
/* 430 */               .doubleValue() < aic020.doubleValue() || (
/* 431 */               (AB02DTO)dto.getAb02List().get(j)).getAae180_upper()
/* 432 */               .doubleValue() == aic020.doubleValue()) {
/* 433 */               ac22.setAic020((
/* 434 */                   (AB02DTO)dto.getAb02List().get(j)).getAae180_upper());
/*     */             } 
/* 436 */             ac22.setAaz308(aaz308_ac22);
/* 437 */             ac22.setAaz159(aaz159);
/* 438 */             ac22.setAaz157(Long.valueOf(
/* 439 */                   HBUtil.getSequence("SQ_AAZ157")));
/* 440 */             ac22.setAae036(HBUtil.getSysdate());
/* 441 */             ac22.setAae011(name);
/* 442 */             sess.save(ac22);
/*     */           }
/*     */           else {
/*     */             
/* 446 */             Long aaz159_old = ((Ac02)ac02InfoList.get(0)).getAaz159();
/* 447 */             int flag = checkbs.checkPersonInsure((
/* 448 */                 (AB02DTO)ab02Lst.get(j)).getAae140(), ((Ac02)ac02InfoList.get(0)).getAac001(), 
/* 449 */                 dto.getAaz001(), dto.getEac066(), (
/* 450 */                 (AB02DTO)ab02Lst.get(j)).getEac086());
/* 451 */             String aae140 = ((AB02DTO)ab02Lst.get(j)).getAae140();
/* 452 */             String aaz289 = ((AB02DTO)ab02Lst.get(j)).getAaz289();
/*     */             
/* 454 */             Long aac001 = ((Ac01)ac01InfoList.get(0)).getAac001();
/* 455 */             List<Ac02> acLst = bs.findAc02(aac001, aae140);
/* 456 */             Ac02DTO ac02dto = new Ac02DTO();
/* 457 */             ac02dto.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/* 458 */             ac02dto.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/* 459 */             ac02dto.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/* 460 */             if (acLst == null || acLst.isEmpty()) {
/* 461 */               ac02dto.setAic001(Long.valueOf(0L));
/*     */             } else {
/* 463 */               ac02dto.setAic001(((Ac02)acLst.get(0)).getAic001());
/*     */             } 
/* 465 */             ac02dto.setEac086(((AB02DTO)ab02Lst.get(j)).getEac086());
/* 466 */             list.add(ac02dto);
/* 467 */             relationdto.setAc02(list);
/*     */ 
/*     */             
/* 470 */             eventDto.setAaz309("AC22");
/* 471 */             Long aaz308_ac22 = null;
/*     */             try {
/* 473 */               aaz308_ac22 = 
/* 474 */                 BusinessLogBS.initializeBusEvent(eventDto);
/* 475 */             } catch (Exception e) {
/* 476 */               throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */             } 
/* 478 */             Ac22 ac22 = new Ac22();
/* 479 */             ac22.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/* 480 */             ac22.setAaz001(dto.getAaz001());
/* 481 */             ac22.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/* 482 */             ac22.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/* 483 */             ac22.setEzd001(((AB02DTO)ab02Lst.get(j)).getEzd001());
/* 484 */             ac22.setEac066(dto.getEac066());
/* 485 */             ac22.setAac050(dto.getAac050());
/* 486 */             ac22.setAac013(((AC01DTO)ac01Lst.get(i)).getAac013());
/* 487 */             ac22
/* 488 */               .setAaz289(Long.valueOf(((AB02DTO)ab02Lst.get(j))
/* 489 */                   .getAaz289()));
/* 490 */             ac22.setAab033(((AB02DTO)ab02Lst.get(j)).getAab033());
/*     */             
/* 492 */             ac22.setAae030(Long.valueOf(dto.getAae030()));
/*     */             
/* 494 */             Double aic020 = Double.valueOf(((AC01DTO)ac01Lst.get(i))
/* 495 */                 .getAic020().doubleValue());
/* 496 */             if (((AB02DTO)dto.getAb02List().get(j)).getAae180_lower()
/* 497 */               .doubleValue() < aic020.doubleValue() && 
/* 498 */               aic020.doubleValue() < (
/* 499 */               (AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue()) {
/* 500 */               ac22.setAic020(aic020);
/* 501 */             } else if (((AB02DTO)dto.getAb02List().get(j)).getAae180_lower()
/* 502 */               .doubleValue() > aic020.doubleValue() || (
/* 503 */               (AB02DTO)dto.getAb02List().get(j)).getAae180_lower()
/* 504 */               .doubleValue() == aic020.doubleValue()) {
/* 505 */               ac22.setAic020((
/* 506 */                   (AB02DTO)dto.getAb02List().get(j)).getAae180_lower());
/* 507 */             } else if (((AB02DTO)dto.getAb02List().get(j)).getAae180_upper()
/* 508 */               .doubleValue() < aic020.doubleValue() || (
/* 509 */               (AB02DTO)dto.getAb02List().get(j)).getAae180_upper()
/* 510 */               .doubleValue() == aic020.doubleValue()) {
/* 511 */               ac22.setAic020((
/* 512 */                   (AB02DTO)dto.getAb02List().get(j)).getAae180_upper());
/*     */             } 
/* 514 */             ac22.setAaz308(aaz308_ac22);
/* 515 */             ac22.setAaz159(aaz159_old);
/* 516 */             ac22.setAaz157(Long.valueOf(
/* 517 */                   HBUtil.getSequence("SQ_AAZ157")));
/* 518 */             ac22.setAae036(HBUtil.getSysdate());
/* 519 */             ac22.setAae011(name);
/* 520 */             sess.save(ac22);
/*     */           } 
/*     */         } 
/*     */ 
/*     */         
/* 525 */         if (relationdto.getAc20() != null) {
/*     */           
/* 527 */           PeopertyDTO dto_old = sxAlter.getPeopertyDTO((
/* 528 */               (Ac01)ac01InfoList.get(0)).getAac001());
/* 529 */           int s = 1;
/* 530 */           for (int k = 0; k < relationdto.getAc20().size(); k++) {
/* 531 */             if (((AB02DTO)dto.getAb02List().get(k)).getAae140().equals("22")) {
/* 532 */               s = 0;
/*     */               break;
/*     */             } 
/*     */           } 
/* 536 */           if (s == 0 && (
/* 537 */             dto_old.getEac075() == null || 
/* 538 */             dto_old.getEac075().equals("0"))) {
/* 539 */             s = 3;
/*     */           }
/*     */ 
/*     */           
/* 543 */           if (!dto.getAac012().equals(dto_old.getAac012()) || s == 3) {
/* 544 */             eventDto.setAaz309("AC30");
/* 545 */             Long aaz308_ac30 = null;
/*     */             try {
/* 547 */               aaz308_ac30 = 
/* 548 */                 BusinessLogBS.initializeBusEvent(eventDto);
/* 549 */             } catch (Exception e) {
/* 550 */               throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */             } 
/* 552 */             Ac30 ac30 = new Ac30();
/* 553 */             ac30.setAaz308(aaz308_ac30);
/* 554 */             ac30.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/* 555 */             ac30.setAae035(Long.valueOf(dto.getAae030()));
/* 556 */             ac30.setAae160(dto.getAae160());
/* 557 */             ac30.setAae036(HBUtil.getSysdate());
/* 558 */             ac30.setAae011(
/* 559 */                 SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 560 */             sess.save(ac30);
/*     */             
/* 562 */             if (!dto.getAac012().equals(dto_old.getAac012())) {
/* 563 */               Ac31 ac31 = new Ac31();
/* 564 */               ac31.setAaz308(aaz308_ac30);
/* 565 */               ac31.setAae122("AAC012");
/* 566 */               ac31.setAae123(dto_old.getAac012());
/* 567 */               ac31.setAae124(dto.getAac012());
/* 568 */               ac31.setAae121("涓汉韬唤");
/* 569 */               ac31.setAaz205(Long.valueOf(
/* 570 */                     HBUtil.getSequence("SQ_AAZ205")));
/* 571 */               sess.save(ac31);
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 578 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public void auditAC17(Long aaz308) throws AppException {
/* 583 */     HBSession session = HBUtil.getHBSession();
/* 584 */     Ac17 ac17 = (Ac17)session.load(Ac17.class, aaz308);
/* 585 */     Ac01 ac01 = new Ac01();
/* 586 */     CopyEventBeanExtends.copy(ac17, ac01);
/* 587 */     session.save(ac01);
/*     */   }
/*     */   
/*     */   public void auditAC21(Long aaz308) throws AppException {
/* 591 */     HBSession session = HBUtil.getHBSession();
/* 592 */     Ac21 ac21 = (Ac21)session.load(Ac21.class, aaz308);
/* 593 */     Query query_ac02 = session.createQuery(" from Ac02 a where a.aac001=:aac001 and a.aae140='30' and a.aac008='4'");
/* 594 */     query_ac02.setLong("aac001", ac21.getAac001().longValue());
/* 595 */     List<Ac02> ac01List = query_ac02.list();
/* 596 */     if (ac01List.size() > 0) {
/* 597 */       session.delete(query_ac02.list().get(0));
/* 598 */       session.flush();
/*     */     } 
/*     */     
/* 601 */     Ac02 ac02 = new Ac02();
/* 602 */     CopyEventBeanExtends.copy(ac21, ac02);
/* 603 */     ac02.setEaz132("1");
/* 604 */     ac02.setEac070("0");
/* 605 */     ac02.setAac008("1");
/* 606 */     session.save(ac02);
/*     */   }
/*     */ 
/*     */   
/*     */   public void auditAC22(Long aaz308) throws AppException {
/* 611 */     HBSession session = HBUtil.getHBSession();
/* 612 */     Ac22 ac22 = (Ac22)session.load(Ac22.class, aaz308);
/* 613 */     String eaz132 = "1";
/* 614 */     Ac20 ac20 = new Ac20();
/* 615 */     CopyEventBeanExtends.copy(ac22, ac20);
/* 616 */     ac20.setEaz132(eaz132);
/* 617 */     ac20.setAac031("1");
/* 618 */     session.save(ac20);
/*     */   }
/*     */   
/*     */   public void auditAC22new(Long aaz308, Long aaz002) throws AppException {
/* 622 */     HBSession session = HBUtil.getHBSession();
/* 623 */     Ac22 ac22 = (Ac22)session.load(Ac22.class, aaz308);
/* 624 */     String eaz132 = "1";
/* 625 */     Ac20 ac20 = new Ac20();
/* 626 */     CopyEventBeanExtends.copy(ac22, ac20);
/* 627 */     ac20.setEaz132(eaz132);
/* 628 */     ac20.setAac031("1");
/* 629 */     session.save(ac20);
/*     */     
/* 631 */     session.flush();
/* 632 */     SysCal syscal = new SysCal();
/* 633 */     DeferredContrApplyBS dcbs = new DeferredContrApplyBS();
/* 634 */     Long maxmonth = Long.valueOf(DateUtil.addMonths(Integer.parseInt(syscal.getOpym().toString()), -1));
/* 635 */     SubsequentCollectionDTO scdto = new SubsequentCollectionDTO();
/* 636 */     ShuXingAlterBS ppbs = new ShuXingAlterBS();
/* 637 */     PropertyAlterDTO propertydto = ppbs.getPersonInfotoo(ac20.getAac001(), ac20.getAaz001());
/* 638 */     if (propertydto.getEab014().equals("0") && 
/* 639 */       ac20.getAae140().equals("30") && (
/* 640 */       ac20.getAae030().longValue() < maxmonth.longValue() || ac20.getAae030().longValue() == maxmonth.longValue())) {
/*     */       
/* 642 */       scdto.setEaa035("1");
/*     */ 
/*     */ 
/*     */       
/* 646 */       scdto.setAaa115("8");
/* 647 */       scdto.setAab033("2");
/* 648 */       scdto.setAaa121("A20065");
/* 649 */       if (propertydto.getEab014().equals("0")) {
/* 650 */         scdto.setEaz133("1");
/*     */       } else {
/* 652 */         scdto.setEaz133("2");
/*     */       } 
/* 654 */       scdto.setSno(aaz002);
/* 655 */       scdto.setParameters(ac20.getAaz159(), ac20.getAaz157(), ac20.getAaz001(), ac20.getAac001(), propertydto.getAac003(), ac20.getAae140(), ac20.getEzd001(), ac20.getAic020().doubleValue(), ac20.getAic020().doubleValue(), "7", ac20.getAae030(), maxmonth);
/*     */     } 
/*     */ 
/*     */     
/* 659 */     dcbs.save(aaz002, scdto);
/* 660 */     List<Ac45> ac45Lst = (new DeferredContrApplyBS(aaz002)).audit((SubsequentCollectionCalculateIntFace)new StaffSubsequentCollectionBS());
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesbuild\bs\AloneInjuryBatchBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
