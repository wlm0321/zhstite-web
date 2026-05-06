/*     */ package WEB.com.insigma.siis.local.module.accoutmgmt.medtransoutapply;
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
/*     */ import com.insigma.siis.local.business.accountmanage.bs.MedTransoutApplyDTO;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.MedTransoutApplyEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ArchiveregDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.AuditingBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalAccountBS;
/*     */ import com.insigma.siis.local.business.task.taskdto.ZY7104DTO;
/*     */ import com.insigma.siis.local.business.task.tasktable.TaskTableBS;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import org.hibernate.SQLQuery;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class MedTransoutApplyVS
/*     */   extends VSSupport
/*     */ {
/*     */   public void checkPersonIsMedicalTransferOrNot(Long aac001) throws AppException {
/*  48 */     if (!AuditingBS.checkPersonAuditingIsDoneOrNot(aac001, "kc05", "A20024").booleanValue()) {
/*  49 */       throw new AppException("璇ヤ汉鍛樺凡缁忓仛杩囧尰淇濆紓鍦拌浆鍑虹敵璇凤紝浣嗘湭瀹℃牳锛岃鍘诲鏍哥獥鍙ｏ紒");
/*     */     }
/*  51 */     AccoutPublicBS accountBs = new AccoutPublicBS();
/*  52 */     if (accountBs.checkPersonIsMedicalTransferOrNot(aac001, "4", "3", "out").booleanValue()) {
/*  53 */       throw new AppException("璇ヤ汉鍛樺凡缁忓仛杩囧尰淇濆紓鍦拌浆鍑虹敵璇凤紒");
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MedTransoutApplyDTO checkPersonMedicalInsureState(Long aac001) throws AppException {
/*  64 */     PersonnelInsuranceBS bs = new PersonnelInsuranceBS();
/*     */     
/*  66 */     List<ArchiveregDTO.ArchiveInsurePara> lst = bs.getPersonnelInsuranceInfo(aac001, "4", "3", "20");
/*  67 */     if (lst.size() > 0) {
/*  68 */       MedTransoutApplyDTO dto = new MedTransoutApplyDTO();
/*  69 */       ArchiveregDTO.ArchiveInsurePara p = lst.get(0);
/*  70 */       AccoutPublicBS accoutBs = new AccoutPublicBS();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  77 */       String aac013 = accoutBs.getPersonJobForm(p.getAaz159(), "3");
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  82 */       dto.getClass(); MedTransoutApplyDTO.MedTransoutApplyPara mp = new MedTransoutApplyDTO.MedTransoutApplyPara(dto);
/*     */       
/*  84 */       mp.setAaz159(p.getAaz159());
/*  85 */       mp.setAac013(aac013);
/*  86 */       mp.setAaz001(p.getAaz001());
/*  87 */       dto.setMedTransoutApplyPara(mp);
/*  88 */       return dto;
/*     */     } 
/*  90 */     throw new AppException("璇ヤ汉鍛樺尰鐤楅櫓绉嶄笉鏄粓姝㈢姸鎬侊紝鏃犳硶鍋氬熀閲戠殑寮傚湴杞嚭锛?);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public ZY7104DTO getzy7104(Long aaz308) throws AppException {
/*  96 */     ZY7104DTO dto = new ZY7104DTO();
/*  97 */     HBSession sess = HBUtil.getHBSession();
/*  98 */     ZY7104DTO dto7104 = new ZY7104DTO();
/*  99 */     SQLQuery query = sess.createSQLQuery("select aaz159,aaz308,aga001,aab301,aab299,aac002,aac003,aac004,bkc120,aae005,aac009,aae140,aac010,aae006,aae007,bac200,aae009,aae008,aae010,eab218,bae214,bae007,aae011,aae036 from ZY_7104 where aaz308=:aaz308");
/* 100 */     query.setLong("aaz308", aaz308.longValue());
/* 101 */     Iterator<Object[]> ite = query.list().iterator();
/* 102 */     while (ite.hasNext()) {
/* 103 */       Object[] obj = ite.next();
/* 104 */       dto7104.setAaz159(Long.valueOf(Long.parseLong(obj[0].toString())));
/* 105 */       dto7104.setAaz308(Long.valueOf(Long.parseLong(obj[1].toString())));
/* 106 */       dto7104.setAga001((obj[2] == null) ? "" : obj[2].toString());
/* 107 */       dto7104.setAab301((obj[3] == null) ? "" : obj[3].toString());
/* 108 */       dto7104.setAab299((obj[4] == null) ? "" : obj[4].toString());
/* 109 */       dto7104.setAac002((obj[5] == null) ? "" : obj[5].toString());
/* 110 */       dto7104.setAac003((obj[6] == null) ? "" : obj[6].toString());
/* 111 */       dto7104.setAac004((obj[7] == null) ? "" : obj[7].toString());
/* 112 */       dto7104.setBkc120((obj[8] == null) ? "" : obj[8].toString());
/* 113 */       dto7104.setAae005((obj[9] == null) ? "" : obj[9].toString());
/* 114 */       dto7104.setAac009((obj[10] == null) ? "" : obj[10].toString());
/* 115 */       dto7104.setAae140((obj[11] == null) ? "" : obj[11].toString());
/* 116 */       dto7104.setAac010((obj[12] == null) ? "" : obj[12].toString());
/* 117 */       dto7104.setAae006((obj[13] == null) ? "" : obj[13].toString());
/* 118 */       dto7104.setAae007((obj[14] == null) ? "" : obj[14].toString());
/* 119 */       dto7104.setBac200((obj[15] == null) ? "" : obj[15].toString());
/* 120 */       dto7104.setAae009((obj[16] == null) ? "" : obj[16].toString());
/* 121 */       dto7104.setAae008((obj[17] == null) ? "" : obj[17].toString());
/* 122 */       dto7104.setAae010((obj[18] == null) ? "" : obj[18].toString());
/* 123 */       dto7104.setEab218((obj[19] == null) ? "" : obj[19].toString());
/* 124 */       dto7104.setBae214((obj[20] == null) ? "" : obj[20].toString());
/* 125 */       dto7104.setBae007((obj[21] == null) ? "" : obj[21].toString());
/* 126 */       dto7104.setAae011((obj[22] == null) ? "" : obj[22].toString());
/* 127 */       dto7104.setAae036((obj[23] == null) ? "" : obj[23].toString());
/*     */     } 
/*     */     
/* 130 */     return dto7104;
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
/*     */   public MedCollectApplyDTO computeMedAccount(Long aac001) throws Exception, AppException {
/* 143 */     HashMap hp = MedicalAccountBS.computeMedAccount(aac001, "20");
/* 144 */     Double principal_d = (Double)hp.get("principal_d");
/* 145 */     Double principal_l = (Double)hp.get("principal_l");
/* 146 */     Double principal = Double.valueOf(principal_d.doubleValue() + principal_l.doubleValue());
/* 147 */     Double interest = (Double)hp.get("interest");
/* 148 */     Double money = Double.valueOf(Arith.add(principal.doubleValue(), interest.doubleValue()));
/* 149 */     MedCollectApplyDTO medDto = new MedCollectApplyDTO();
/* 150 */     medDto.setAae019(principal);
/* 151 */     medDto.setAae239(interest);
/* 152 */     medDto.setMoney(money);
/* 153 */     return medDto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long save(MedTransoutApplyDTO medTransoutApplyDTO) throws Exception {
/* 162 */     Long aaz002 = null;
/*     */     try {
/* 164 */       aaz002 = BusinessLogBS.initializeBusLog("A20024", "1");
/* 165 */     } catch (Exception e) {
/* 166 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 168 */     MedTransoutApplyEventBS medTransoutApplyEventBS = new MedTransoutApplyEventBS();
/* 169 */     medTransoutApplyDTO.setAaz002(aaz002);
/* 170 */     medTransoutApplyEventBS.setMedTransoutApplyDTO(medTransoutApplyDTO);
/* 171 */     medTransoutApplyEventBS.save();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 205 */     AuditManager.addAudit(aaz002);
/*     */ 
/*     */     
/* 208 */     PrintManager.addBillPrint("JX0101000B", "", "aaz002 " + aaz002, true, 1);
/* 209 */     PrintManager.addBillPrint("JX1107220A", "", "aaz002 " + aaz002 + " aac001 " + medTransoutApplyDTO.getAac001(), true, 2);
/* 210 */     PrintManager.addBillPrint("JX01010013", "", "aaz002 " + aaz002, true, 3);
/*     */     
/* 212 */     PrintManager.addBillPrint("JX01010129", "", "aaz002 " + aaz002, true, 4);
/*     */     
/* 214 */     if (medTransoutApplyDTO.getAaz308_7104() != null && !medTransoutApplyDTO.getAaz308_7104().equals("") && !medTransoutApplyDTO.getAaz308_7104().equals("null")) {
/* 215 */       (new TaskTableBS()).SaveZy_7105Zhu(Long.valueOf(Long.parseLong(medTransoutApplyDTO.getAaz308_7104())), medTransoutApplyDTO.getAac001().toString(), aaz002);
/*     */     }
/*     */     
/* 218 */     return aaz002;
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
/* 230 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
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
/* 315 */       BusinessLogBS.auditBusLog(aaz002, "1", "1");
/* 316 */     } catch (Exception e) {
/* 317 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MedTransoutApplyDTO getTransinformation(String aac078) throws AppException {
/* 338 */     MedTransoutApplyEventBS bsout = new MedTransoutApplyEventBS();
/* 339 */     MedTransoutApplyDTO retdto = new MedTransoutApplyDTO();
/* 340 */     retdto = bsout.getTransinformation(aac078);
/*     */     
/* 342 */     return retdto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MedTransoutApplyDTO getSIInfo(String aac079) throws AppException {
/* 351 */     MedTransoutApplyEventBS bsout = new MedTransoutApplyEventBS();
/* 352 */     MedTransoutApplyDTO retdto = new MedTransoutApplyDTO();
/* 353 */     retdto = bsout.getSIInfo(aac079);
/*     */     
/* 355 */     return retdto;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\accoutmgmt\medtransoutapply\MedTransoutApplyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
