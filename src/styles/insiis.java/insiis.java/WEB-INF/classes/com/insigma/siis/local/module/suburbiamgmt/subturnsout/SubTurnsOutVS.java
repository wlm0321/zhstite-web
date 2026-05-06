/*     */ package WEB.com.insigma.siis.local.module.suburbiamgmt.subturnsout;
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
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ArchiveQueryDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ArchiveregDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.AuditingBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.common.bs.YearCal;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitCalculateDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitOncePayBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.OldAgeElementBS;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.SubTurnsOutDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.SubTurnsOutEventBS;
/*     */ import com.insigma.siis.local.module.accoutmgmt.oldagetransoutapply.Ac43AccoutmgmtDTO;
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
/*     */ public class SubTurnsOutVS
/*     */   extends VSSupport
/*     */ {
/*     */   public SubTurnsOutDTO getTransinformation(String aac078) throws AppException {
/*  49 */     SubTurnsOutEventBS bsout = new SubTurnsOutEventBS();
/*  50 */     SubTurnsOutDTO retdto = new SubTurnsOutDTO();
/*  51 */     retdto = bsout.getTransinformation(aac078);
/*     */     
/*  53 */     return retdto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public SubTurnsOutDTO getSIInfo(String aac079) throws AppException {
/*  63 */     SubTurnsOutEventBS bsout = new SubTurnsOutEventBS();
/*  64 */     SubTurnsOutDTO retdto = new SubTurnsOutDTO();
/*  65 */     retdto = bsout.getSIInfo(aac079);
/*     */     
/*  67 */     return retdto;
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
/*  79 */     Query query = HBUtil.getHBSession().createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140 ='12' and a.aac008='4'");
/*  80 */     query.setLong("aac001", aac001.longValue());
/*  81 */     List<Ac02> list = query.list();
/*  82 */     if (list != null && !list.isEmpty()) {
/*  83 */       SubTurnsOutEventBS bs = new SubTurnsOutEventBS();
/*  84 */       for (int i = 0; i < list.size(); i++) {
/*  85 */         Long aaz159 = ((Ac02)list.get(i)).getAaz159();
/*  86 */         Long aae030 = Long.valueOf(((Ac02)list.get(i)).getAae030().toString().substring(0, 6));
/*  87 */         bs.OldAccountCalculate(aaz159, aae030, eac040);
/*     */       } 
/*  89 */       return true;
/*     */     } 
/*  91 */     return false;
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
/* 102 */     PersonnelInsuranceBS insureBs = new PersonnelInsuranceBS();
/* 103 */     insureBs.deleteAc43(aaz159);
/* 104 */     if (eac040.equalsIgnoreCase("6")) {
/* 105 */       Ac43AccoutmgmtDTO dto = insureBs.DBaccoutAlert(aac001);
/* 106 */       if (dto != null) {
/* 107 */         (new OldAgeElementBS()).newElementInfo(aac001, dto.getAaz159(), dto.getAae030());
/*     */       }
/*     */     } 
/*     */     
/* 111 */     (new SubTurnsOutEventBS()).OldAccountCalculate(aaz159, (new SysCal()).getOpym(), eac040);
/* 112 */     return true;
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
/* 126 */     BenefitCalculateDTO benefitCalculateDTO = new BenefitCalculateDTO();
/* 127 */     benefitCalculateDTO.setAac001(aac001);
/* 128 */     benefitCalculateDTO.setAaz159(aaz159);
/*     */     
/* 130 */     BenefitOncePayBS benefitOncePayBS = new BenefitOncePayBS();
/* 131 */     benefitOncePayBS.checkAlreadyConfirm(benefitCalculateDTO);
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
/*     */   public Boolean checkPersonIsOldageTransferOrNot(Long aac001, String aae140) throws AppException {
/* 147 */     HBSession sess = HBUtil.getHBSession();
/* 148 */     Query query_ac02 = sess
/* 149 */       .createQuery("from Ac02 a where a.aac001=:aac001  and a.aae140=:aae140 and aac008='4' ");
/* 150 */     query_ac02.setLong("aac001", aac001.longValue());
/* 151 */     query_ac02.setString("aae140", aae140);
/* 152 */     List<Ac02> ac021Lst = query_ac02.list();
/* 153 */     if (ac021Lst.size() > 0) {
/* 154 */       Long aaz159 = ((Ac02)ac021Lst.get(0)).getAaz159();
/* 155 */       checkAlreadyConfirm(aac001, aaz159);
/*     */     } 
/*     */     
/* 158 */     Query query_ac02s = sess.createQuery("from Ac02 a where a.aac001=:aac001 and a.aac008='4' and a.aae140='12'");
/* 159 */     query_ac02s.setLong("aac001", aac001.longValue());
/* 160 */     List<Ac02> list_ac02 = query_ac02.list();
/* 161 */     if (list_ac02.size() == 0)
/*     */     {
/* 163 */       throw new AppException("璇ヤ汉鍛樺眳淇濇湭缁堟锛屾棤娉曞仛灞呬繚杞嚭锛?);
/*     */     }
/* 165 */     PersonnelInsuranceBS insureBs = new PersonnelInsuranceBS();
/* 166 */     List<ArchiveregDTO.ArchiveInsurePara> ac02Lst = insureBs.getPersonnelInsuranceInfo(aac001, "4", "3", aae140);
/*     */ 
/*     */ 
/*     */     
/* 170 */     String aaa121 = null;
/* 171 */     for (int i = 0; i < ac02Lst.size(); i++) {
/* 172 */       aaa121 = "A20047";
/*     */     }
/* 174 */     if (!AuditingBS.checkPersonAuditingIsDoneOrNot(aac001, "ic18", aaa121).booleanValue()) {
/* 175 */       throw new AppException("璇ヤ汉鍛樺凡缁忓仛杩囧吇鑰佸紓鍦拌浆鍑虹敵璇凤紝浣嗘湭瀹℃牳锛岃鍘诲鏍哥獥鍙ｏ紒");
/*     */     }
/* 177 */     AccoutPublicBS bs = new AccoutPublicBS();
/* 178 */     return bs.checkPersonIsOldageTransferOrNotjb(aac001, "4", "3", "out", aae140);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public SubTurnsOutDTO checkPersonOldAgeInsureState(Long aac001, String aae140) throws AppException {
/* 188 */     AccoutPublicBS accoutBs = new AccoutPublicBS();
/* 189 */     Long aaz159 = accoutBs.getPersonOldAgeInsureId(aac001, aae140);
/* 190 */     if (aaz159 != null) {
/* 191 */       String aae160 = null;
/*     */       try {
/* 193 */         aae160 = accoutBs.getOrgTransoutApplyReason(aac001, aaz159);
/* 194 */       } catch (Exception exception) {}
/*     */ 
/*     */       
/* 197 */       if (aae160 == null) {
/* 198 */         aae160 = "0";
/*     */       }
/* 200 */       ArchiveregDTO archiveregDTO = accoutBs.getPersonOldAgeCollectionRelation(aaz159);
/* 201 */       String aac013 = accoutBs.getPersonJobForm(aaz159, "3");
/* 202 */       SubTurnsOutDTO dto = new SubTurnsOutDTO();
/* 203 */       dto.getClass(); SubTurnsOutDTO.OldageTransoutApplyPara oldageTransoutApplyPara = new SubTurnsOutDTO.OldageTransoutApplyPara(dto);
/* 204 */       oldageTransoutApplyPara.setAae160(aae160);
/* 205 */       oldageTransoutApplyPara.setAaz159(aaz159);
/* 206 */       oldageTransoutApplyPara.setAac013(aac013);
/* 207 */       oldageTransoutApplyPara.setAae140(archiveregDTO.getAae140());
/* 208 */       oldageTransoutApplyPara.setAaz001(Long.valueOf(archiveregDTO.getAaz001()));
/* 209 */       dto.setOldageTransoutApplyPara(oldageTransoutApplyPara);
/* 210 */       return dto;
/*     */     } 
/* 212 */     throw new AppException("璇ヤ汉鍛樺吇鑰侀櫓绉嶄笉鏄粓姝㈢姸鎬佹垨鑰匒C02鍏昏€佸弬淇濊〃鐨勭粓姝㈠勾鏈堜负绌猴紝鏃犳硶鍋氬熀閲戠殑寮傚湴杞嚭锛?);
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
/* 226 */     SysCal syscal = new SysCal();
/* 227 */     PersonPublicBS bs = new PersonPublicBS();
/* 228 */     UnitsPublicBS upbs = new UnitsPublicBS();
/* 229 */     String aae140 = bs.getAae140ByAaz159(aaz159);
/* 230 */     YearCal yearBs = new YearCal();
/* 231 */     SysCal sysCal = new SysCal();
/* 232 */     Long year = yearBs.getYear(aae140, sysCal.getOpym());
/* 233 */     ArchiveQueryDTO dto = OldageAccountBS.getAccountBalanceacCrual(aaz159, year, aae140, syscal.getOpym(), "3", aac001);
/*     */     
/* 235 */     Long aaz159_2 = Long.valueOf(0L);
/* 236 */     HBSession sess = HBUtil.getHBSession();
/* 237 */     Query queryAc02 = sess.createQuery("from Ac02 where aae140='17' and aac001=:aac001");
/* 238 */     queryAc02.setLong("aac001", aac001.longValue());
/* 239 */     List<Ac02> ac02List = queryAc02.list();
/* 240 */     if (ac02List.size() > 0) {
/* 241 */       aaz159_2 = ((Ac02)ac02List.get(0)).getAaz159();
/*     */     }
/* 243 */     ArchiveQueryDTO dto1 = OldageAccountBS.getAccountBalanceacCrual(aaz159_2, year, "17", syscal.getOpym(), "3", aac001);
/*     */     
/* 245 */     OldageAccountBS accountBs = new OldageAccountBS();
/* 246 */     if (aae140.equalsIgnoreCase("11")) {
/* 247 */       dto.getArchiveQueryOrgAccountPara2().setAic042(dto.getArchiveQueryOrgAccountPara2().getAic042());
/*     */     } else {
/* 249 */       dto.getArchiveQueryOrgAccountPara2().setAic042(Long.valueOf(dto.getArchiveQueryOrgAccountPara2().getAic042().longValue() + accountBs.getEac003FromIc13(aac001).longValue() - accountBs.getIc02Query(aac001, aaz159).longValue()));
/*     */     } 
/* 251 */     Double Lateryearmoney_12 = Double.valueOf(Arith.add(dto.getArchiveQueryOrgAccountPara2().getLastyearpersonmoney().doubleValue(), dto.getArchiveQueryOrgAccountPara2().getLastyearpersonaccrual().doubleValue()));
/* 252 */     Lateryearmoney_12 = Double.valueOf(Arith.add(Lateryearmoney_12.doubleValue(), dto.getArchiveQueryOrgAccountPara2().getThisyearpersonaccrual().doubleValue()));
/* 253 */     Double Lateryearmoney_17 = Double.valueOf(Arith.add(dto1.getArchiveQueryOrgAccountPara2().getLastyearpersonmoney().doubleValue(), dto1.getArchiveQueryOrgAccountPara2().getLastyearpersonaccrual().doubleValue()));
/* 254 */     Lateryearmoney_17 = Double.valueOf(Arith.add(Lateryearmoney_17.doubleValue(), dto1.getArchiveQueryOrgAccountPara2().getThisyearpersonaccrual().doubleValue()));
/*     */     
/* 256 */     dto.getArchiveQueryOrgAccountPara2().setLateryearmoney(Double.valueOf(Arith.add(Lateryearmoney_12.doubleValue(), Lateryearmoney_17.doubleValue())));
/*     */     
/* 258 */     dto.getArchiveQueryOrgAccountPara2().setLateryearpersonmoney(Double.valueOf(Arith.sub(dto.getArchiveQueryOrgAccountPara2().getLateryearpersonmoney().doubleValue(), dto.getArchiveQueryOrgAccountPara2().getThisyearpersonaccrual().doubleValue())));
/* 259 */     dto.getArchiveQueryOrgAccountPara2().setLasttime(upbs.getLastTime(aaz159, aac001));
/* 260 */     return dto;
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
/* 272 */     AccoutPublicBS bs = new AccoutPublicBS();
/* 273 */     return bs.getAccounttcbf(aaz159, eac165);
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
/* 285 */     AccoutPublicBS bs = new AccoutPublicBS();
/* 286 */     return bs.getOldAgePayBaseInfo(aac001);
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
/*     */   public Long save(SubTurnsOutDTO dto) throws AppException {
/* 307 */     Long aaz002 = null;
/* 308 */     Long aac001 = dto.getAac001();
/* 309 */     Long aaz159 = dto.getAaz159();
/* 310 */     String aaa121 = "A20047";
/*     */     try {
/* 312 */       aaz002 = BusinessLogBS.initializeBusLog(aaa121, "1");
/* 313 */     } catch (Exception e) {
/* 314 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 316 */     SubTurnsOutEventBS bs = new SubTurnsOutEventBS();
/* 317 */     dto.setAaz002(aaz002);
/*     */     
/* 319 */     bs.setSubTurnsOutDTO(dto);
/* 320 */     bs.save();
/* 321 */     AuditManager.addAudit(aaz002);
/* 322 */     PrintManager.addBillPrint("JX01011201", "", "aac001 " + aac001 + " aaz159 " + aaz159, true, 1);
/* 323 */     PrintManager.addBillPrint("JX01011202", "", "aac001 " + aac001 + " aaz159 " + aaz159, true, 1);
/* 324 */     return aaz002;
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
/* 336 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 354 */       BusinessLogBS.auditBusLog(aaz002, "1", "1");
/* 355 */     } catch (Exception e) {
/* 356 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\suburbiamgmt\subturnsout\SubTurnsOutVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
