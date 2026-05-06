/*     */ package WEB.com.insigma.siis.local.module.accoutmgmt.medcollectapply;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.AccoutPublicBS;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.MedCollectApplyDTO;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.MedCollectApplyEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ArchiveregDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.InsureEventDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20ac25;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.AuditingBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.dependant.bs.BenefitOncePayDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalAccountBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitOncePayBS;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgBS;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgDTO;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ public class MedCollectApplyVS
/*     */   extends VSSupport
/*     */ {
/*     */   public InsureEventDTO getInsureEventInfoFromAc05(Long aac001) throws AppException {
/*  50 */     if (!AuditingBS.checkPersonAuditingIsDoneOrNot(aac001, "ac94", "A20043").booleanValue()) {
/*  51 */       throw new AppException("璇ヤ汉鍛樺凡缁忓仛杩囧尰淇濅釜浜鸿处鎴锋彁鐜扮敵璇凤紝浣嗘湭瀹℃牳锛岃鍘诲鏍哥獥鍙ｏ紒");
/*     */     }
/*  53 */     AccoutPublicBS accountBs = new AccoutPublicBS();
/*  54 */     if (accountBs.checkPersonIsMedicalTransferOrNot(aac001, "4", "3", "out2").booleanValue()) {
/*  55 */       throw new AppException("璇ヤ汉鍛樺凡缁忓仛杩囧尰淇濇彁鐜帮紒");
/*     */     }
/*  57 */     PersonPublicBS bs = new PersonPublicBS();
/*  58 */     return bs.getInsureEventInfoFromAc05(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<KeyAndValueDTO> getAae140KeyAndValue(Long aac001) throws AppException {
/*  69 */     PersonPublicBS bs = new PersonPublicBS();
/*  70 */     AccoutPublicBS accoutBs = new AccoutPublicBS();
/*  71 */     List<KeyAndValueDTO> keyLst = new ArrayList<KeyAndValueDTO>();
/*  72 */     Long aaz159 = accoutBs.getPersonMedicalInsureId2(aac001, "20");
/*  73 */     List<KeyAndValueDTO> keyLst1 = new ArrayList<KeyAndValueDTO>();
/*  74 */     List<KeyAndValueDTO> keyLst2 = new ArrayList<KeyAndValueDTO>();
/*  75 */     List<KeyAndValueDTO> keyLst3 = new ArrayList<KeyAndValueDTO>();
/*  76 */     if (aaz159 != null) {
/*  77 */       keyLst1 = bs.getAae140KeyAndValueOther(aaz159);
/*     */     }
/*  79 */     aaz159 = accoutBs.getPersonMedicalInsureId2(aac001, "25");
/*  80 */     if (aaz159 != null) {
/*  81 */       keyLst2 = bs.getAae140KeyAndValueOther(aaz159);
/*     */     }
/*  83 */     aaz159 = accoutBs.getPersonMedicalInsureId2(aac001, "26");
/*  84 */     if (aaz159 != null) {
/*  85 */       keyLst3 = bs.getAae140KeyAndValueOther(aaz159);
/*     */     }
/*  87 */     if (keyLst1.size() > 0) {
/*  88 */       KeyAndValueDTO dto = keyLst1.get(0);
/*  89 */       keyLst.add(dto);
/*     */     } 
/*  91 */     if (keyLst2.size() > 0) {
/*  92 */       KeyAndValueDTO dto = keyLst2.get(0);
/*  93 */       keyLst.add(dto);
/*     */     } 
/*  95 */     if (keyLst3.size() > 0) {
/*  96 */       KeyAndValueDTO dto = keyLst3.get(0);
/*  97 */       keyLst.add(dto);
/*     */     } 
/*  99 */     return keyLst;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long getAaz159(Long aac001, String aae140) throws AppException {
/* 109 */     PersonnelInsuranceBS bs = new PersonnelInsuranceBS();
/* 110 */     List<ArchiveregDTO.ArchiveInsurePara> lst = bs.getPersonnelInsuranceInfo(aac001, "4", "3", aae140);
/* 111 */     Long aaz159 = null;
/* 112 */     if (lst.size() == 0 && aae140.equalsIgnoreCase("25")) {
/* 113 */       AccoutPublicBS accoutBs = new AccoutPublicBS();
/* 114 */       aaz159 = accoutBs.getPersonMedicalInsureId2(aac001, "25");
/*     */     } 
/* 116 */     if (lst.size() == 0 && aae140.equalsIgnoreCase("26")) {
/* 117 */       AccoutPublicBS accoutBs = new AccoutPublicBS();
/* 118 */       aaz159 = accoutBs.getPersonMedicalInsureId2(aac001, "26");
/*     */     } 
/* 120 */     if (lst.size() > 0) {
/* 121 */       aaz159 = ((ArchiveregDTO.ArchiveInsurePara)lst.get(0)).getAaz159();
/*     */     }
/* 123 */     if (aaz159 == null) {
/* 124 */       throw new AppException("璇ラ櫓绉嶆病鏈夌粓姝紝鏃犳硶鎻愮幇锛?);
/*     */     }
/* 126 */     return aaz159;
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
/*     */   public MedCollectApplyDTO computeMedAccount(Long aac001, String eae020, Double aae241) throws Exception, AppException {
/* 139 */     HashMap hp = MedicalAccountBS.computeMedAccount(aac001, eae020);
/* 140 */     Double principal_d = (Double)hp.get("principal_d");
/* 141 */     Double principal_l = (Double)hp.get("principal_l");
/* 142 */     Double principal = Double.valueOf(principal_d.doubleValue() + principal_l.doubleValue());
/* 143 */     Double interest = (Double)hp.get("interest");
/* 144 */     Double money = Double.valueOf(Arith.add(principal.doubleValue(), interest.doubleValue()));
/* 145 */     MedCollectApplyDTO medDto = new MedCollectApplyDTO();
/* 146 */     medDto.setAae019(principal);
/* 147 */     medDto.setAae239(interest);
/* 148 */     money = Double.valueOf(Arith.sub(money.doubleValue(), aae241.doubleValue()));
/* 149 */     medDto.setMoney(money);
/* 150 */     return medDto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long save(MedCollectApplyDTO medCollectApplyDTO) throws Exception {
/* 159 */     Long aaz002 = null;
/*     */     try {
/* 161 */       aaz002 = BusinessLogBS.initializeBusLog("A20043", "1");
/* 162 */     } catch (Exception e) {
/* 163 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 165 */     MedCollectApplyEventBS medCollectApplyEventBS = new MedCollectApplyEventBS();
/* 166 */     medCollectApplyDTO.setAaz002(aaz002);
/* 167 */     medCollectApplyDTO.setAaa097("011");
/* 168 */     medCollectApplyEventBS.setMedCollectApplyDTO(medCollectApplyDTO);
/* 169 */     medCollectApplyEventBS.save();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 179 */     YgDTO dto1 = new YgDTO();
/* 180 */     dto1.setAaa121("A2501");
/* 181 */     dto1.setAac001(medCollectApplyDTO.getAac001().toString());
/* 182 */     dto1.setFunctionid("A2501");
/* 183 */     dto1.setSyncStatus("I");
/* 184 */     dto1.setSystemid("003");
/* 185 */     dto1.setFromdata("0");
/* 186 */     dto1.setEae024("0");
/* 187 */     YgBS ygbs = new YgBS();
/* 188 */     ygbs.jfjlshenbao(dto1);
/*     */     
/* 190 */     Thread.sleep(2000L);
/*     */ 
/*     */     
/* 193 */     YgDTO dto2 = new YgDTO();
/* 194 */     dto2.setAaa121("A2502");
/* 195 */     dto2.setAac001(medCollectApplyDTO.getAac001().toString());
/* 196 */     dto2.setFunctionid("A2502");
/* 197 */     dto2.setSyncStatus("I");
/* 198 */     dto2.setSystemid("003");
/* 199 */     dto2.setFromdata("0");
/* 200 */     dto2.setEae024("0");
/* 201 */     YgBS ygbs2 = new YgBS();
/* 202 */     ygbs2.jfjlshouli(dto2);
/*     */ 
/*     */     
/* 205 */     AuditManager.addAudit(aaz002);
/* 206 */     PrintManager.addBillPrint("JX01010001", "", "aaz002 " + aaz002, true, 1);
/* 207 */     PrintManager.addBillPrint("JX01010011", "", "aaz002 " + aaz002, true, 2);
/* 208 */     PrintManager.addBillPrint("JX01010012", "", "aaz002 " + aaz002, true, 3);
/* 209 */     return aaz002;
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
/*     */   public Long save2(MedCollectApplyDTO medCollectApplyDTO, Long aaz002) throws AppException {
/* 224 */     MedCollectApplyEventBS medCollectApplyEventBS = new MedCollectApplyEventBS();
/* 225 */     medCollectApplyDTO.setAaz002(aaz002);
/* 226 */     medCollectApplyDTO.setEae020("20");
/* 227 */     medCollectApplyDTO.setAaa097("011");
/* 228 */     medCollectApplyEventBS.setMedCollectApplyDTO(medCollectApplyDTO);
/*     */     
/* 230 */     HBSession sess = HBUtil.getHBSession();
/* 231 */     Query queryAc20Ac25 = sess.createQuery(" from Ac20ac25 where aaz159=:aaz159 ");
/* 232 */     queryAc20Ac25.setLong("aaz159", medCollectApplyDTO.getAaz159().longValue());
/* 233 */     List<Ac20ac25> ac20ac25list = queryAc20Ac25.list();
/* 234 */     if (ac20ac25list.size() > 0) {
/* 235 */       medCollectApplyDTO.setAaz001(((Ac20ac25)ac20ac25list.get(0)).getAaz001());
/*     */     } else {
/* 237 */       throw new AppException("鑾峰彇鍗曚綅缂栫爜鍑洪敊");
/*     */     } 
/*     */     
/* 240 */     medCollectApplyEventBS.save();
/*     */ 
/*     */ 
/*     */     
/* 244 */     return aaz002;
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
/* 256 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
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
/* 337 */       BusinessLogBS.auditBusLog(aaz002, "1", "1");
/* 338 */     } catch (Exception e) {
/* 339 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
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
/*     */   public BenefitOncePayDTO getReciAcc(String aae136) throws AppException {
/* 353 */     return (new BenefitOncePayBS()).takeBindingBankCard(aae136);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\accoutmgmt\medcollectapply\MedCollectApplyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
