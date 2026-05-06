/*     */ package WEB.com.insigma.siis.local.module.accoutmgmt.oldagetransoutapply;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.AccoutPublicBS;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.OldageAccountBS;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.OldageTransoutApplyDTO;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.OldageTransoutApplyEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ArchiveQueryDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ArchiveregDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonInsureCheckBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PropertyAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.AuditingBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.common.bs.YearCal;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitCalculateDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitOncePayBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.OldAgeElementBS;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgBS;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgDTO;
/*     */ import com.insigma.siis.local.module.accoutmgmt.oldagetransoutapply.Ac43AccoutmgmtDTO;
/*     */ import com.insigma.siis.local.module.accoutmgmt.oldagetransoutapply.AccountInfoDTO;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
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
/*     */ 
/*     */ public class OldageTransoutApplyVS
/*     */   extends VSSupport
/*     */ {
/*     */   public String getPersonJbInfo(Long aac001) throws AppException {
/*  53 */     PropertyAlterBS bs = new PropertyAlterBS();
/*  54 */     return bs.checkEac165(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public OldageTransoutApplyDTO getTransinformation(String aac078) throws AppException {
/*  65 */     OldageTransoutApplyEventBS bsout = new OldageTransoutApplyEventBS();
/*  66 */     OldageTransoutApplyDTO retdto = new OldageTransoutApplyDTO();
/*  67 */     retdto = bsout.getTransinformation(aac078);
/*     */     
/*  69 */     return retdto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public OldageTransoutApplyDTO getSIInfo(String aac079) throws AppException {
/*  79 */     OldageTransoutApplyEventBS bsout = new OldageTransoutApplyEventBS();
/*  80 */     OldageTransoutApplyDTO retdto = new OldageTransoutApplyDTO();
/*  81 */     retdto = bsout.getSIInfo(aac079);
/*     */     
/*  83 */     return retdto;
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
/*     */   public boolean OldAccountCalculate(Long aac001, String eac040) throws AppException {
/*  95 */     Query query = HBUtil.getHBSession().createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140 in ('10','11') and a.aac008='4'");
/*  96 */     query.setLong("aac001", aac001.longValue());
/*  97 */     List<Ac02> list = query.list();
/*  98 */     if (list != null && !list.isEmpty()) {
/*  99 */       OldageTransoutApplyEventBS bs = new OldageTransoutApplyEventBS();
/* 100 */       for (int i = 0; i < list.size(); i++) {
/* 101 */         Long aaz159 = ((Ac02)list.get(i)).getAaz159();
/* 102 */         Long aae030 = Long.valueOf(((Ac02)list.get(i)).getAae030().toString().substring(0, 6));
/* 103 */         bs.OldAccountCalculate(aaz159, aae030, eac040);
/*     */       } 
/* 105 */       return true;
/*     */     } 
/* 107 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean DBaccoutAlert(Long aac001, String eac040, Long aaz159) throws AppException {
/* 118 */     PersonnelInsuranceBS insureBs = new PersonnelInsuranceBS();
/* 119 */     insureBs.deleteAc43(aaz159);
/* 120 */     if (eac040.equalsIgnoreCase("6")) {
/* 121 */       Ac43AccoutmgmtDTO dto = insureBs.DBaccoutAlert(aac001);
/* 122 */       if (dto != null) {
/* 123 */         (new OldAgeElementBS()).newElementInfo(aac001, dto.getAaz159(), dto.getAae030());
/*     */       }
/*     */     } 
/*     */     
/* 127 */     (new OldageTransoutApplyEventBS()).OldAccountCalculate(aaz159, (new SysCal()).getOpym(), eac040);
/* 128 */     return true;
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
/*     */   public void checkAlreadyConfirm(Long aac001, Long aaz159) throws AppException {
/* 142 */     BenefitCalculateDTO benefitCalculateDTO = new BenefitCalculateDTO();
/* 143 */     benefitCalculateDTO.setAac001(aac001);
/* 144 */     benefitCalculateDTO.setAaz159(aaz159);
/*     */     
/* 146 */     BenefitOncePayBS benefitOncePayBS = new BenefitOncePayBS();
/* 147 */     benefitOncePayBS.checkAlreadyConfirm(benefitCalculateDTO);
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
/*     */   public Boolean checkPersonIsOldageTransferOrNot(Long aac001, String aae140) throws AppException {
/* 162 */     HBSession sess = HBUtil.getHBSession();
/* 163 */     Query query_ac02 = sess
/* 164 */       .createQuery("from Ac02 a where a.aac001=:aac001  and a.aae140=:aae140 and aac008='4' ");
/* 165 */     query_ac02.setLong("aac001", aac001.longValue());
/* 166 */     query_ac02.setString("aae140", aae140);
/* 167 */     List<Ac02> ac021Lst = query_ac02.list();
/* 168 */     if (ac021Lst.size() > 0) {
/* 169 */       Long aaz159 = ((Ac02)ac021Lst.get(0)).getAaz159();
/* 170 */       checkAlreadyConfirm(aac001, aaz159);
/*     */     } 
/*     */ 
/*     */     
/* 174 */     PersonInsureCheckBS checkBs = new PersonInsureCheckBS();
/* 175 */     if (!checkBs.checkOldInsureIsTerminateOrNot(aac001)) {
/* 176 */       throw new AppException("璇ヤ汉鍛樺吇鑰佹湭缁堟锛屾棤娉曞仛鍏昏€佽浆鍑猴紒");
/*     */     }
/* 178 */     PersonnelInsuranceBS insureBs = new PersonnelInsuranceBS();
/* 179 */     List<ArchiveregDTO.ArchiveInsurePara> ac02Lst = insureBs.getPersonnelInsuranceInfo(aac001, "4", "3", aae140);
/*     */ 
/*     */ 
/*     */     
/* 183 */     String aaa121 = null;
/* 184 */     for (int i = 0; i < ac02Lst.size(); i++) {
/* 185 */       ArchiveregDTO.ArchiveInsurePara p = ac02Lst.get(i);
/* 186 */       if (p.getAae140().equalsIgnoreCase("10")) {
/* 187 */         aaa121 = "A20027";
/*     */         break;
/*     */       } 
/* 190 */       if (p.getAae140().equalsIgnoreCase("11")) {
/* 191 */         aaa121 = "A20028";
/*     */         break;
/*     */       } 
/*     */     } 
/* 195 */     if (!AuditingBS.checkPersonAuditingIsDoneOrNot(aac001, "ic03", aaa121).booleanValue()) {
/* 196 */       throw new AppException("璇ヤ汉鍛樺凡缁忓仛杩囧吇鑰佸紓鍦拌浆鍑虹敵璇凤紝浣嗘湭瀹℃牳锛岃鍘诲鏍哥獥鍙ｏ紒");
/*     */     }
/* 198 */     AccoutPublicBS bs = new AccoutPublicBS();
/* 199 */     return bs.checkPersonIsOldageTransferOrNot(aac001, "4", "3", "out", aae140);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public OldageTransoutApplyDTO checkPersonOldAgeInsureState(Long aac001, String aae140) throws AppException {
/* 209 */     AccoutPublicBS accoutBs = new AccoutPublicBS();
/* 210 */     Long aaz159 = accoutBs.getPersonOldAgeInsureId(aac001, aae140);
/* 211 */     if (aaz159 != null) {
/* 212 */       String aae160 = null;
/*     */       try {
/* 214 */         aae160 = accoutBs.getOrgTransoutApplyReason(aac001, aaz159);
/* 215 */       } catch (Exception exception) {}
/*     */ 
/*     */       
/* 218 */       if (aae160 == null) {
/* 219 */         aae160 = "0";
/*     */       }
/*     */ 
/*     */ 
/*     */       
/* 224 */       ArchiveregDTO archiveregDTO = accoutBs.getPersonOldAgeCollectionRelation(aaz159);
/*     */       
/* 226 */       String aac013 = accoutBs.getPersonJobForm(aaz159, "3");
/* 227 */       OldageTransoutApplyDTO dto = new OldageTransoutApplyDTO();
/* 228 */       dto.getClass(); OldageTransoutApplyDTO.OldageTransoutApplyPara oldageTransoutApplyPara = new OldageTransoutApplyDTO.OldageTransoutApplyPara(dto);
/* 229 */       oldageTransoutApplyPara.setAae160(aae160);
/* 230 */       oldageTransoutApplyPara.setAaz159(aaz159);
/* 231 */       oldageTransoutApplyPara.setAac013(aac013);
/* 232 */       oldageTransoutApplyPara.setAae140(archiveregDTO.getAae140());
/* 233 */       oldageTransoutApplyPara.setAaz001(Long.valueOf(archiveregDTO.getAaz001()));
/*     */       
/* 235 */       dto.setOldageTransoutApplyPara(oldageTransoutApplyPara);
/* 236 */       return dto;
/*     */     } 
/* 238 */     throw new AppException("璇ヤ汉鍛樺吇鑰侀櫓绉嶄笉鏄粓姝㈢姸鎬佹垨鑰匒C02鍏昏€佸弬淇濊〃鐨勭粓姝㈠勾鏈堜负绌猴紝鏃犳硶鍋氬熀閲戠殑寮傚湴杞嚭锛?);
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
/*     */   public ArchiveQueryDTO getAccountBalanceacCrual(Long aac001, Long aaz159) throws Exception, AppException {
/* 252 */     SysCal syscal = new SysCal();
/* 253 */     PersonPublicBS bs = new PersonPublicBS();
/* 254 */     UnitsPublicBS upbs = new UnitsPublicBS();
/* 255 */     String aae140 = bs.getAae140ByAaz159(aaz159);
/* 256 */     YearCal yearBs = new YearCal();
/* 257 */     SysCal sysCal = new SysCal();
/* 258 */     Long year = yearBs.getYear(aae140, sysCal.getOpym());
/* 259 */     ArchiveQueryDTO dto = OldageAccountBS.getAccountBalanceacCrual(aaz159, year, aae140, syscal.getOpym(), "3", aac001);
/* 260 */     OldageAccountBS accountBs = new OldageAccountBS();
/*     */     
/* 262 */     if (aae140.equalsIgnoreCase("11")) {
/* 263 */       dto.getArchiveQueryOrgAccountPara2().setAic042(dto.getArchiveQueryOrgAccountPara2().getAic042());
/*     */     } else {
/* 265 */       dto.getArchiveQueryOrgAccountPara2().setAic042(Long.valueOf(dto.getArchiveQueryOrgAccountPara2().getAic042().longValue() + accountBs.getEac003FromIc13(aac001).longValue() - accountBs.getIc02Query(aac001, aaz159).longValue()));
/*     */     } 
/* 267 */     dto.getArchiveQueryOrgAccountPara2().setLateryearmoney(Double.valueOf(Arith.sub(dto.getArchiveQueryOrgAccountPara2().getLateryearmoney().doubleValue(), dto.getArchiveQueryOrgAccountPara2().getThisyearaccrual().doubleValue())));
/* 268 */     dto.getArchiveQueryOrgAccountPara2().setLateryearpersonmoney(Double.valueOf(Arith.sub(dto.getArchiveQueryOrgAccountPara2().getLateryearpersonmoney().doubleValue(), dto.getArchiveQueryOrgAccountPara2().getThisyearpersonaccrual().doubleValue())));
/* 269 */     dto.getArchiveQueryOrgAccountPara2().setLasttime(upbs.getLastTime(aaz159, aac001));
/* 270 */     return dto;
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
/*     */   public KeyAndValueDTO<Double, Double> getAccounttcbf(Long aaz159, String eac165) throws AppException {
/* 282 */     AccoutPublicBS bs = new AccoutPublicBS();
/* 283 */     return bs.getAccounttcbf(aaz159, eac165);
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
/*     */   public OldageTransoutApplyDTO getOldAgePayBaseInfo(Long aac001) throws AppException {
/* 295 */     AccoutPublicBS bs = new AccoutPublicBS();
/* 296 */     return bs.getOldAgePayBaseInfo(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<AccountInfoDTO> getAccInfo(Long aac001, Long aaz159) throws AppException {
/* 306 */     OldageTransoutApplyEventBS bs = new OldageTransoutApplyEventBS();
/* 307 */     return bs.getAccountInfo(aac001, aaz159);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long save(OldageTransoutApplyDTO oldageTransoutApplyDTO) throws Exception {
/* 317 */     Long aaz002 = null;
/* 318 */     Long aac001 = oldageTransoutApplyDTO.getAac001();
/*     */     try {
/* 320 */       String aaa121 = null;
/* 321 */       if (oldageTransoutApplyDTO.getAae140().equalsIgnoreCase("10")) {
/* 322 */         if (oldageTransoutApplyDTO.getEac071().equalsIgnoreCase("2")) {
/* 323 */           aaa121 = "A20027";
/* 324 */         } else if (oldageTransoutApplyDTO.getEac071().equalsIgnoreCase("3")) {
/* 325 */           aaa121 = "A20029";
/*     */         }
/*     */       
/* 328 */       } else if (oldageTransoutApplyDTO.getAae140().equalsIgnoreCase("11")) {
/* 329 */         if (oldageTransoutApplyDTO.getEac071().equalsIgnoreCase("2")) {
/* 330 */           aaa121 = "A20028";
/* 331 */         } else if (oldageTransoutApplyDTO.getEac071().equalsIgnoreCase("3")) {
/* 332 */           aaa121 = "A20120";
/*     */         } 
/*     */       } else {
/* 335 */         throw new AppException("闄╃涓嶆纭?");
/*     */       } 
/*     */ 
/*     */       
/* 339 */       aaz002 = BusinessLogBS.initializeBusLog(aaa121, "1");
/* 340 */     } catch (Exception e) {
/* 341 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 343 */     OldageTransoutApplyEventBS oldageTransoutApplyEventBS = new OldageTransoutApplyEventBS();
/* 344 */     oldageTransoutApplyDTO.setAaz002(aaz002);
/* 345 */     oldageTransoutApplyDTO.setAic079(String.valueOf(Integer.parseInt(oldageTransoutApplyDTO.getAic079()) + Integer.parseInt(oldageTransoutApplyDTO.getEac020())));
/* 346 */     oldageTransoutApplyEventBS.setOldageTransoutApplyDTO(oldageTransoutApplyDTO);
/* 347 */     oldageTransoutApplyEventBS.save();
/* 348 */     AuditManager.addAudit(aaz002);
/* 349 */     String eac165 = oldageTransoutApplyDTO.getEac165();
/* 350 */     PrintManager.addBillPrint("JX01010129", "", "aaz002 " + aaz002, true, 1);
/* 351 */     if ("2".equalsIgnoreCase(oldageTransoutApplyDTO.getEac071())) {
/* 352 */       PrintManager.addBillPrint("JX04210001", "", "aaz002 " + aaz002, true, 1);
/*     */       
/* 354 */       PrintManager.addBillPrint("JX04210015", "", "aaz002 " + aaz002 + " aac001 " + aac001 + " eac165 " + eac165, true, 2);
/*     */ 
/*     */ 
/*     */     
/*     */     }
/*     */     else {
/*     */ 
/*     */ 
/*     */       
/* 363 */       PrintManager.addBillPrint("JX04210008", "", "aaz002 " + aaz002 + " aac001 " + aac001, true, 1);
/* 364 */       PrintManager.addBillPrint("JX04210015", "", "aaz002 " + aaz002 + " aac001 " + aac001 + " eac165 " + eac165, true, 2);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 369 */     YgDTO dto1 = new YgDTO();
/* 370 */     dto1.setAaa121("A2601");
/* 371 */     dto1.setAac001(oldageTransoutApplyDTO.getAac001().toString());
/* 372 */     dto1.setFunctionid("A2601");
/* 373 */     dto1.setSyncStatus("I");
/* 374 */     dto1.setSystemid("003");
/* 375 */     dto1.setFromdata("0");
/* 376 */     dto1.setEae024("0");
/* 377 */     dto1.setInfotype("鎵胯浠?);
/* 378 */     YgBS ygbs = new YgBS();
/* 379 */     ygbs.shenbao(dto1);
/*     */     
/* 381 */     Thread.sleep(2000L);
/*     */ 
/*     */ 
/*     */     
/* 385 */     YgDTO dto2 = new YgDTO();
/* 386 */     dto2.setAaa121("A2602");
/* 387 */     dto2.setAac001(oldageTransoutApplyDTO.getAac001().toString());
/* 388 */     dto2.setFunctionid("A2602");
/* 389 */     dto2.setSyncStatus("I");
/* 390 */     dto2.setSystemid("003");
/* 391 */     dto2.setFromdata("0");
/* 392 */     dto2.setEae024("0");
/* 393 */     YgBS ygbs2 = new YgBS();
/* 394 */     ygbs2.shouli(dto2);
/*     */     
/* 396 */     return aaz002;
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
/*     */   public void audit(Long aaz002) throws AppException {
/* 408 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/*     */     try {
/* 490 */       BusinessLogBS.auditBusLog(aaz002, "1", "1");
/* 491 */     } catch (Exception e) {
/* 492 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\accoutmgmt\oldagetransoutapply\OldageTransoutApplyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
