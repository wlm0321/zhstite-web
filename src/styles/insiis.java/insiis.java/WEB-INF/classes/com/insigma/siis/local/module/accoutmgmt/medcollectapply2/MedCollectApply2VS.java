/*     */ package WEB.com.insigma.siis.local.module.accoutmgmt.medcollectapply2;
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
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalAccountBS;
/*     */ import com.insigma.siis.local.common.BankAccount.BankAccountDTO;
/*     */ import com.insigma.siis.local.common.BankAccount.BankAccountPublic;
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
/*     */ public class MedCollectApply2VS
/*     */   extends VSSupport
/*     */ {
/*     */   public InsureEventDTO getInsureEventInfoFromAc05(Long aac001) throws AppException {
/*  48 */     if (!AuditingBS.checkPersonAuditingIsDoneOrNot2(aac001, "ac94", "A20068", "25").booleanValue()) {
/*  49 */       throw new AppException("璇ヤ汉鍛樺凡缁忓仛杩囧尰淇濅釜浜鸿处鎴锋彁鐜扮敵璇凤紝浣嗘湭瀹℃牳锛岃鍘诲鏍哥獥鍙ｏ紒");
/*     */     }
/*  51 */     AccoutPublicBS accountBs = new AccoutPublicBS();
/*  52 */     if (accountBs.checkPersonIsMedicalTransferOrNot2(aac001, "4", "3", "out2").booleanValue()) {
/*  53 */       throw new AppException("璇ヤ汉鍛樺凡缁忓仛杩囧尰淇濇彁鐜帮紒");
/*     */     }
/*  55 */     PersonPublicBS bs = new PersonPublicBS();
/*  56 */     return bs.getInsureEventInfoFromAc052(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BankAccountDTO getBankAcc(String aae136) throws AppException {
/*  67 */     return BankAccountPublic.getBankAcc(aae136);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<KeyAndValueDTO> getAae140KeyAndValue(Long aac001) throws AppException {
/*  77 */     PersonPublicBS bs = new PersonPublicBS();
/*  78 */     AccoutPublicBS accoutBs = new AccoutPublicBS();
/*  79 */     List<KeyAndValueDTO> keyLst = new ArrayList<KeyAndValueDTO>();
/*  80 */     List<KeyAndValueDTO> keyLst1 = new ArrayList<KeyAndValueDTO>();
/*  81 */     List<KeyAndValueDTO> keyLst2 = new ArrayList<KeyAndValueDTO>();
/*  82 */     List<KeyAndValueDTO> keyLst3 = new ArrayList<KeyAndValueDTO>();
/*  83 */     Long aaz159 = accoutBs.getPersonMedicalInsureId2(aac001, "25");
/*  84 */     if (aaz159 != null) {
/*  85 */       keyLst1 = bs.getAae140KeyAndValueOther(aaz159);
/*     */     }
/*  87 */     aaz159 = accoutBs.getPersonMedicalInsureId2(aac001, "20");
/*  88 */     if (aaz159 != null) {
/*  89 */       keyLst2 = bs.getAae140KeyAndValueOther(aaz159);
/*     */     }
/*  91 */     aaz159 = accoutBs.getPersonMedicalInsureId2(aac001, "26");
/*  92 */     if (aaz159 != null) {
/*  93 */       keyLst3 = bs.getAae140KeyAndValueOther(aaz159);
/*     */     }
/*  95 */     if (keyLst1.size() > 0) {
/*  96 */       KeyAndValueDTO dto = keyLst1.get(0);
/*  97 */       keyLst.add(dto);
/*     */     } 
/*  99 */     if (keyLst2.size() > 0) {
/* 100 */       KeyAndValueDTO dto = keyLst2.get(0);
/* 101 */       keyLst.add(dto);
/*     */     } 
/* 103 */     if (keyLst3.size() > 0) {
/* 104 */       KeyAndValueDTO dto = keyLst3.get(0);
/* 105 */       keyLst.add(dto);
/*     */     } 
/* 107 */     return keyLst;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long getAaz159(Long aac001, String aae140) throws AppException {
/* 117 */     PersonnelInsuranceBS bs = new PersonnelInsuranceBS();
/* 118 */     List<ArchiveregDTO.ArchiveInsurePara> lst = bs.getPersonnelInsuranceInfo(aac001, "4", "3", aae140);
/* 119 */     Long aaz159 = null;
/* 120 */     if (lst.size() == 0 && aae140.equalsIgnoreCase("25")) {
/* 121 */       AccoutPublicBS accoutBs = new AccoutPublicBS();
/* 122 */       aaz159 = accoutBs.getPersonMedicalInsureId2(aac001, "25");
/*     */     } 
/* 124 */     if (lst.size() == 0 && aae140.equalsIgnoreCase("26")) {
/* 125 */       AccoutPublicBS accoutBs = new AccoutPublicBS();
/* 126 */       aaz159 = accoutBs.getPersonMedicalInsureId2(aac001, "26");
/*     */     } 
/* 128 */     if (lst.size() > 0) {
/* 129 */       aaz159 = ((ArchiveregDTO.ArchiveInsurePara)lst.get(0)).getAaz159();
/*     */     }
/* 131 */     if (aaz159 == null) {
/* 132 */       throw new AppException("璇ラ櫓绉嶆病鏈夌粓姝紝鏃犳硶鎻愮幇锛?);
/*     */     }
/* 134 */     return aaz159;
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
/* 147 */     HashMap hp = MedicalAccountBS.computeMedAccount(aac001, eae020);
/* 148 */     Double principal_d = (Double)hp.get("principal_d");
/* 149 */     Double principal_l = (Double)hp.get("principal_l");
/* 150 */     Double principal = Double.valueOf(principal_d.doubleValue() + principal_l.doubleValue());
/* 151 */     Double interest = (Double)hp.get("interest");
/* 152 */     Double money = Double.valueOf(Arith.add(principal.doubleValue(), interest.doubleValue()));
/* 153 */     MedCollectApplyDTO medDto = new MedCollectApplyDTO();
/* 154 */     medDto.setAae019(principal);
/* 155 */     medDto.setAae239(interest);
/* 156 */     money = Double.valueOf(Arith.sub(money.doubleValue(), aae241.doubleValue()));
/* 157 */     medDto.setMoney(money);
/*     */     
/* 159 */     return medDto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long save(MedCollectApplyDTO medCollectApplyDTO) throws AppException {
/* 168 */     Long aaz002 = null;
/*     */     try {
/* 170 */       aaz002 = BusinessLogBS.initializeBusLog("A20068", "1");
/* 171 */     } catch (Exception e) {
/* 172 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 174 */     MedCollectApplyEventBS medCollectApplyEventBS = new MedCollectApplyEventBS();
/* 175 */     medCollectApplyDTO.setAaz002(aaz002);
/* 176 */     medCollectApplyDTO.setAaa097("011");
/* 177 */     medCollectApplyEventBS.setMedCollectApplyDTO(medCollectApplyDTO);
/* 178 */     medCollectApplyEventBS.save();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 186 */     AuditManager.addAudit(aaz002);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 193 */     PrintManager.addBillPrint("JX01010941", "", "aaz002 " + aaz002, true, 1);
/* 194 */     PrintManager.addBillPrint("JX01010942", "", "aaz002 " + aaz002, true, 2);
/* 195 */     PrintManager.addBillPrint("JX01010943", "", "aaz002 " + aaz002, true, 3);
/* 196 */     PrintManager.addBillPrint("JX01010944", "", "aaz002 " + aaz002, true, 4);
/* 197 */     return aaz002;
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
/*     */   public Long save2(MedCollectApplyDTO medCollectApplyDTO, Long aaz002) throws AppException {
/* 213 */     MedCollectApplyEventBS medCollectApplyEventBS = new MedCollectApplyEventBS();
/* 214 */     medCollectApplyDTO.setAaz002(aaz002);
/* 215 */     medCollectApplyDTO.setEae020("20");
/* 216 */     medCollectApplyDTO.setAaa097("011");
/* 217 */     medCollectApplyEventBS.setMedCollectApplyDTO(medCollectApplyDTO);
/*     */     
/* 219 */     HBSession sess = HBUtil.getHBSession();
/* 220 */     Query queryAc20Ac25 = sess.createQuery(" from Ac20ac25 where aaz159=:aaz159 ");
/* 221 */     queryAc20Ac25.setLong("aaz159", medCollectApplyDTO.getAaz159().longValue());
/* 222 */     List<Ac20ac25> ac20ac25list = queryAc20Ac25.list();
/* 223 */     if (ac20ac25list.size() > 0) {
/* 224 */       medCollectApplyDTO.setAaz001(((Ac20ac25)ac20ac25list.get(0)).getAaz001());
/*     */     } else {
/* 226 */       throw new AppException("鑾峰彇鍗曚綅缂栫爜鍑洪敊");
/*     */     } 
/*     */     
/* 229 */     medCollectApplyEventBS.save();
/*     */     
/* 231 */     return aaz002;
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
/* 243 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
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
/* 261 */       BusinessLogBS.auditBusLog(aaz002, "1", "1");
/* 262 */     } catch (Exception e) {
/* 263 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\accoutmgmt\medcollectapply2\MedCollectApply2VS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
