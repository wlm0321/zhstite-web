/*     */ package WEB.com.insigma.siis.local.module.oldagemgmt.tradeStop;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.AccoutPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ArchiveregDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.InsureEventDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopleInsuranceDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonInsureCheckBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20ac25;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.AuditingBS;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ic30;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.PersonnelCollectBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.ArchiveInsureDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitOncePayBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.TerminationPaymentBS;
/*     */ import com.insigma.siis.local.business.oldage.tradeStop.TradeStopBS;
/*     */ import com.insigma.siis.local.module.oldagemgmt.tradeStop.TradeStopFrom;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class TradeStopVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<KeyAndValueDTO<String, String>> findEac044() throws AppException {
/*  39 */     return (new BenefitOncePayBS()).getEac044();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void selectIc30(String aac001) throws AppException {
/*  45 */     (new TerminationPaymentBS()).selectIc30(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean checkPersonIsOldageTransferOrNot(Long aac001) throws AppException {
/*  54 */     PersonInsureCheckBS checkBs = new PersonInsureCheckBS();
/*  55 */     if (!checkBs.checkOldInsureIsTerminateOrNot(aac001)) {
/*  56 */       throw new AppException("璇ヤ汉鍛樺吇鑰佹湭缁堟锛屾棤娉曞仛涓€娆℃€ф敮浠橈紒");
/*     */     }
/*  58 */     PersonnelInsuranceBS insureBs = new PersonnelInsuranceBS();
/*  59 */     List<ArchiveregDTO.ArchiveInsurePara> ac02Lst = insureBs.getPersonnelInsuranceInfo(aac001, "4", "3", "10");
/*  60 */     if (ac02Lst.size() == 0) {
/*  61 */       ac02Lst = insureBs.getPersonnelInsuranceInfo(aac001, "4", "3", "11");
/*     */     }
/*  63 */     String aaa121 = null;
/*  64 */     for (int i = 0; i < ac02Lst.size(); i++) {
/*  65 */       ArchiveregDTO.ArchiveInsurePara p = ac02Lst.get(i);
/*  66 */       if (p.getAae140().equalsIgnoreCase("10")) {
/*  67 */         aaa121 = "A20027";
/*     */         break;
/*     */       } 
/*  70 */       if (p.getAae140().equalsIgnoreCase("11")) {
/*  71 */         aaa121 = "A20028";
/*     */         break;
/*     */       } 
/*     */     } 
/*  75 */     if (!AuditingBS.checkPersonAuditingIsDoneOrNot(aac001, "ic03", aaa121).booleanValue()) {
/*  76 */       throw new AppException("璇ヤ汉鍛樺凡缁忓仛杩囧吇鑰佸紓鍦拌浆鍑虹敵璇凤紝浣嗘湭瀹℃牳锛岃鍘诲鏍哥獥鍙ｏ紒");
/*     */     }
/*  78 */     AccoutPublicBS bs = new AccoutPublicBS();
/*  79 */     return bs.checkPersonIsOldageTransferOrNot(aac001, "4", "3", "out");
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
/*     */   public ArchiveInsureDTO checkJoinInsurance(Long aac001, String param1) throws AppException {
/*  92 */     ArchiveInsureDTO archiveInsureDTO = new ArchiveInsureDTO();
/*  93 */     PersonnelCollectBS personnelCollectBS = new PersonnelCollectBS();
/*  94 */     PeopleInsuranceDTO personelDto = null;
/*     */     
/*  96 */     personelDto = personnelCollectBS.getPersonInsureInfoByStatus1(aac001, "11");
/*     */ 
/*     */     
/*  99 */     if (!personelDto.getEac070().equals("2") && !personelDto.getEac070().equals("4")) {
/* 100 */       throw new AppException("璇ヤ汉鍛樼殑浜彈寰呴亣鐘舵€佷笉鏄€€浼戞垨閫€鑱岀姸鎬侊紒");
/*     */     }
/* 102 */     if ((personelDto.getEac070().equals("2") || personelDto.getEac070().equals("4")) && personelDto.getAac008().equals("4")) {
/* 103 */       throw new AppException("璇ヤ汉鍛樺凡缁忕粓姝紒");
/*     */     }
/* 105 */     (new BenefitOncePayBS()).checkNewRetire(aac001);
/*     */ 
/*     */     
/* 108 */     BeanUtil.propertyCopy(personelDto, archiveInsureDTO);
/* 109 */     archiveInsureDTO.setAaz001(((Ac20ac25)personelDto.getAc20List().get(0)).getAaz001());
/* 110 */     archiveInsureDTO.setAac001(aac001);
/*     */     
/* 112 */     if (archiveInsureDTO.getEac070().equals("2") || personelDto.getEac070().equals("4")) {
/* 113 */       archiveInsureDTO = (new BenefitOncePayBS()).getAic161(archiveInsureDTO);
/*     */     }
/*     */ 
/*     */     
/* 117 */     String aae140 = "11";
/*     */     
/* 119 */     HBSession sess = HBUtil.getHBSession();
/* 120 */     CommonQueryBS query = new CommonQueryBS();
/* 121 */     query.setConnection(sess.connection());
/* 122 */     String sql = "select to_char(eic022) eic022 from ic10 where aac001=" + aac001 + " and aae140='" + aae140 + "'";
/* 123 */     query.setQuerySQL(sql);
/* 124 */     Vector<?> vector = query.query();
/* 125 */     Iterator<?> iterator = vector.iterator();
/* 126 */     if (iterator != null)
/*     */     {
/* 128 */       while (iterator.hasNext()) {
/*     */         
/* 130 */         HashMap tmp = (HashMap)iterator.next();
/* 131 */         Long eic022 = Long.valueOf(Long.parseLong(tmp.get("eic022").toString()));
/* 132 */         archiveInsureDTO.setEic022(eic022);
/*     */       } 
/*     */     }
/* 135 */     List<Ic30> li_ic30 = sess.createQuery("from Ic30 where aac001=" + aac001).list();
/* 136 */     if (li_ic30.size() > 0) {
/* 137 */       archiveInsureDTO.setErr("0");
/*     */     }
/* 139 */     return archiveInsureDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long save(TradeStopFrom from) throws AppException {
/* 147 */     TradeStopBS bs = new TradeStopBS();
/* 148 */     Long aaz002 = null;
/* 149 */     aaz002 = BusinessLogBS.initializeBusLog("I10051", "2");
/* 150 */     from.setAaz002(aaz002);
/* 151 */     bs.save(from);
/*     */     
/* 153 */     AuditManager.addAudit(aaz002);
/* 154 */     return aaz002;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 160 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean checkUnemploy(Long aac001) throws AppException {
/* 171 */     BenefitOncePayBS benefitOncePayBS = new BenefitOncePayBS();
/* 172 */     return benefitOncePayBS.checkUnemploy(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public InsureEventDTO getInsureEventInfoFromAc05(Long aac001) throws AppException {
/* 183 */     if (!AuditingBS.checkPersonAuditingIsDoneOrNot(aac001, "ac94", "A20043").booleanValue()) {
/* 184 */       throw new AppException("璇ヤ汉鍛樺凡缁忓仛杩囧尰淇濅釜浜鸿处鎴锋彁鐜扮敵璇凤紝浣嗘湭瀹℃牳锛岃鍘诲鏍哥獥鍙ｏ紒");
/*     */     }
/* 186 */     AccoutPublicBS accountBs = new AccoutPublicBS();
/* 187 */     if (accountBs.checkPersonIsMedicalTransferOrNot(aac001, "4", "3", "out2").booleanValue()) {
/* 188 */       throw new AppException("璇ヤ汉鍛樺凡缁忓仛杩囧尰淇濇彁鐜帮紒");
/*     */     }
/* 190 */     PersonPublicBS bs = new PersonPublicBS();
/* 191 */     return bs.getInsureEventInfoFromAc05_2(aac001);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\tradeStop\TradeStopVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
