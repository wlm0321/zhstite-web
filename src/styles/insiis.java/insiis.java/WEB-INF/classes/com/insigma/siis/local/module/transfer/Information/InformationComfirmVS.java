/*     */ package WEB.com.insigma.siis.local.module.transfer.Information;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.AccoutPublicBS;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.OldageTransinApplyDTO;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.OldageTransinApplyEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ArchiveregDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OldageTransinApplysBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.AuditingBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.finance.bs.FundTransInDetailDTO;
/*     */ import com.insigma.siis.local.business.finance.bs.FundTransInRegEventBS;
/*     */ import com.insigma.siis.local.business.transfer.bs.InfomationTableDTO;
/*     */ import com.insigma.siis.local.business.transfer.bs.InformationTableDownBS;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONObject;
/*     */ 
/*     */ 
/*     */ public class InformationComfirmVS
/*     */   extends VSSupport
/*     */ {
/*     */   public InfomationTableDTO getInfo(String aae135, String aae270) throws AppException {
/*  32 */     return (new InformationTableDownBS()).getInfo(aae135, aae270);
/*     */   }
/*     */   
/*     */   public List<KeyAndValueDTO<String, String>> aae140check(Long aac001) throws AppException {
/*  36 */     return (new InformationTableDownBS()).getPersonnelInsuranceInfo(aac001, "1");
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean checkPersonAae140(Long aac001) throws AppException {
/*  41 */     return (new InformationTableDownBS()).checkPersonAae140(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public OldageTransinApplyDTO getSIInfo(String aac079) throws AppException {
/*  48 */     return (new InformationTableDownBS()).getSIInfo(aac079);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean checkPersonIsOldageTransferOrNot(Long aac001, String aae140) throws AppException {
/*  58 */     String aaa121 = null;
/*  59 */     if (aae140.equalsIgnoreCase("10")) {
/*  60 */       aaa121 = "A20025";
/*  61 */     } else if (aae140.equalsIgnoreCase("11")) {
/*  62 */       aaa121 = "A20026";
/*     */     } 
/*  64 */     if (!AuditingBS.checkPersonAuditingIsDoneOrNot(aac001, "ic03", aaa121).booleanValue()) {
/*  65 */       throw new AppException("璇ヤ汉鍛樺凡缁忓仛杩囧吇鑰佸紓鍦拌浆鍏ョ敵璇凤紝浣嗘湭瀹℃牳锛岃鍘诲鏍哥獥鍙ｏ紒");
/*     */     }
/*  67 */     return Boolean.valueOf(false);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public OldageTransinApplyDTO checkPersonOldAgeInsureState(Long aac001, String aae140) throws AppException {
/*  78 */     InformationTableDownBS bs = new InformationTableDownBS();
/*  79 */     List<ArchiveregDTO.ArchiveInsurePara> lst = new ArrayList<ArchiveregDTO.ArchiveInsurePara>();
/*  80 */     if (aae140.equalsIgnoreCase("10")) {
/*  81 */       lst = bs.getInsuranceInfo(aac001, aae140);
/*  82 */     } else if (aae140.equalsIgnoreCase("11")) {
/*  83 */       lst = bs.getInsuranceInfo(aac001, aae140);
/*     */     } 
/*  85 */     if (lst != null && !lst.isEmpty()) {
/*  86 */       ArchiveregDTO.ArchiveInsurePara p = lst.get(0);
/*  87 */       AccoutPublicBS accoutBs = new AccoutPublicBS();
/*  88 */       String aae160 = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  95 */       OldageTransinApplyDTO dto = new OldageTransinApplyDTO();
/*  96 */       dto.getClass(); OldageTransinApplyDTO.OldageTransinApplyPara oldageTransinApplyPara = new OldageTransinApplyDTO.OldageTransinApplyPara(dto);
/*  97 */       oldageTransinApplyPara.setAae160(aae160);
/*  98 */       oldageTransinApplyPara.setAaz159(p.getAaz159());
/*  99 */       oldageTransinApplyPara.setAae140(p.getAae140());
/* 100 */       oldageTransinApplyPara.setAae200(accoutBs.getLikePayForMonths(p.getAaz159()));
/* 101 */       oldageTransinApplyPara.setAaz001(p.getAaz001());
/* 102 */       dto.setOldageTransinApplyPara(oldageTransinApplyPara);
/* 103 */       return dto;
/*     */     } 
/* 105 */     throw new AppException("璇ヤ汉鍛樺吇鑰侀櫓绉嶄笉鏄甯哥姸鎬侊紝鏃犳硶鍋氬熀閲戠殑寮傚湴杞叆锛?);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public OldageTransinApplyDTO computeOldAgeAccount(String accountData) throws Exception, AppException {
/* 116 */     JSONObject jObj = JSONObject.fromObject(accountData);
/* 117 */     JSONObject jObj2 = jObj.getJSONObject("data");
/* 118 */     Double lastyearmoney = Double.valueOf(jObj2.get("lastyearmoney").toString());
/* 119 */     Double lastyearpersonmoney = Double.valueOf(jObj2.get("lastyearpersonmoney").toString());
/* 120 */     Double lastyearunitsmoney = Double.valueOf(jObj2.get("lastyearunitsmoney").toString());
/* 121 */     Double lastyearaccrual = Double.valueOf(jObj2.get("lastyearaccrual").toString());
/* 122 */     Double lastyearpersonaccrual = Double.valueOf(jObj2.get("lastyearpersonaccrual").toString());
/* 123 */     Double lastyearunitsaccrual = Double.valueOf(jObj2.get("lastyearunitsaccrual").toString());
/* 124 */     Double thisyearmoney = Double.valueOf(jObj2.get("thisyearmoney").toString());
/* 125 */     Double thisyearpersonmoney = Double.valueOf(jObj2.get("thisyearpersonmoney").toString());
/* 126 */     Double thisyearunitsmoney = Double.valueOf(jObj2.get("thisyearunitsmoney").toString());
/*     */     
/* 128 */     Double aic099 = Double.valueOf(Arith.add(Arith.add(lastyearpersonmoney.doubleValue(), lastyearpersonaccrual.doubleValue()), thisyearpersonmoney.doubleValue()));
/* 129 */     Double aic102 = Double.valueOf(Arith.add(Arith.add(lastyearmoney.doubleValue(), lastyearaccrual.doubleValue()), thisyearmoney.doubleValue()));
/* 130 */     Double aae020 = Double.valueOf(Arith.add(Arith.add(lastyearunitsmoney.doubleValue(), lastyearunitsaccrual.doubleValue()), thisyearunitsmoney.doubleValue()));
/* 131 */     OldageTransinApplyDTO dto = new OldageTransinApplyDTO();
/* 132 */     dto.getClass(); OldageTransinApplyDTO.OldageTransinApplyPara oldageTransinApplyPara = new OldageTransinApplyDTO.OldageTransinApplyPara(dto);
/* 133 */     oldageTransinApplyPara.setAic099(aic099);
/* 134 */     oldageTransinApplyPara.setAic102(aic102);
/* 135 */     oldageTransinApplyPara.setAic100(aae020);
/* 136 */     dto.setOldageTransinApplyPara(oldageTransinApplyPara);
/* 137 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Double getAverageOldAgePayBase(Double aae058, Long eac003) throws AppException {
/* 148 */     return Double.valueOf(Arith.div(aae058.doubleValue(), eac003.longValue(), 2));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public OldageTransinApplyDTO computeOldAgePayBaseExponent(Double aae180, Double eae026, Long eac003) throws AppException {
/* 159 */     OldageTransinApplyDTO dto = new OldageTransinApplyDTO();
/* 160 */     dto.getClass(); OldageTransinApplyDTO.OldAgePayBaseExponentPara p = new OldageTransinApplyDTO.OldAgePayBaseExponentPara(dto);
/* 161 */     p.setEic004(Double.valueOf(Arith.div(Arith.mul(aae180.doubleValue(), eac003.longValue()), Arith.mul(eae026.doubleValue(), 12.0D), 2)));
/* 162 */     dto.setOldAgePayBaseExponentPara(p);
/* 163 */     return dto;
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
/*     */   public List<FundTransInDetailDTO> fundTransInDetail(String ead134, String aaa121, String ead164, String aac003) throws AppException {
/* 176 */     FundTransInRegEventBS bs = new FundTransInRegEventBS();
/* 177 */     return bs.fundTransInDetail(ead134, aaa121, ead164, aac003);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Double getProvinceAveragePayBase(Long year) throws AppException {
/* 187 */     AccoutPublicBS bs = new AccoutPublicBS();
/* 188 */     return bs.getProvinceAveragePayBase(year);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long save1(OldageTransinApplyDTO oldageTransinApplyDTO) throws AppException {
/* 198 */     Long aaz002 = null;
/*     */     try {
/* 200 */       String aaa121 = null;
/* 201 */       if (oldageTransinApplyDTO.getAae140().equalsIgnoreCase("10")) {
/* 202 */         aaa121 = "A20025";
/*     */       } else {
/* 204 */         aaa121 = "A20026";
/*     */       } 
/* 206 */       aaz002 = BusinessLogBS.initializeBusLog(aaa121, "1");
/* 207 */     } catch (Exception e) {
/* 208 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 210 */     OldageTransinApplyEventBS oldageTransinApplyEventBS = new OldageTransinApplyEventBS();
/* 211 */     oldageTransinApplyDTO.setAaz002(aaz002);
/* 212 */     oldageTransinApplyEventBS.setOldageTransinApplyDTO(oldageTransinApplyDTO);
/* 213 */     oldageTransinApplyEventBS.save();
/*     */ 
/*     */ 
/*     */     
/* 217 */     AuditManager.addAudit(aaz002);
/* 218 */     PrintManager.addBillPrint("JX04210014", "", "aaz002 " + aaz002, true, 2);
/* 219 */     return aaz002;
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
/* 231 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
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
/* 264 */       BusinessLogBS.auditBusLog(aaz002, "1", "1");
/* 265 */     } catch (Exception e) {
/* 266 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*     */     } 
/* 268 */     PrintManager.addBillPrint("JX04210014", "", "aaz002 " + aaz002, true, 2);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String cheakAc43(Long aae041, Long aae042, String aae140, Long aac001) throws AppException {
/* 274 */     FundTransInRegEventBS bs = new FundTransInRegEventBS();
/* 275 */     return bs.checkAc43(aae041, aae042, aae140, aac001);
/*     */   }
/*     */   
/*     */   public void saveSIInfo(OldageTransinApplyDTO dto) throws AppException {
/* 279 */     OldageTransinApplysBS bs = new OldageTransinApplysBS();
/* 280 */     bs.saveSIInfo(dto);
/*     */   }
/*     */   public String getAaa027(String aaa027) {
/* 283 */     HBSession sess = HBUtil.getHBSession();
/* 284 */     List<String> li = sess.createSQLQuery("select aaa103 from aa10 where aaa100='AAA027' and aaa102='" + aaa027 + "'").list();
/* 285 */     if (li.size() > 0)
/* 286 */       return li.get(0); 
/* 287 */     return aaa027;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\transfer\Information\InformationComfirmVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
