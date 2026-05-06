/*     */ package WEB.com.insigma.siis.local.module.accoutmgmt.oldagetransinapply;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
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
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgBS;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgDTO;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONObject;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class OldageTransinApplyVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<KeyAndValueDTO<String, String>> aae140check(Long aac001) throws AppException {
/*  42 */     OldageTransinApplysBS bs = new OldageTransinApplysBS();
/*  43 */     return bs.getPersonnelInsuranceInfo(aac001, "1");
/*     */   }
/*     */   
/*     */   public boolean checkPersonAae140(Long aac001) throws AppException {
/*  47 */     OldageTransinApplysBS bs = new OldageTransinApplysBS();
/*  48 */     return bs.checkPersonAae140(aac001);
/*     */   }
/*     */   
/*     */   public OldageTransinApplyDTO getSIInfo(String aac079) throws AppException {
/*  52 */     OldageTransinApplysBS bsout = new OldageTransinApplysBS();
/*  53 */     OldageTransinApplyDTO retdto = new OldageTransinApplyDTO();
/*  54 */     retdto = bsout.getSIInfo(aac079);
/*  55 */     return retdto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean checkPersonIsOldageTransferOrNot(Long aac001, String aae140) throws AppException {
/*  65 */     String aaa121 = null;
/*  66 */     if (aae140.equalsIgnoreCase("10")) {
/*  67 */       aaa121 = "A20025";
/*  68 */     } else if (aae140.equalsIgnoreCase("11")) {
/*  69 */       aaa121 = "A20026";
/*     */     } 
/*  71 */     if (!AuditingBS.checkPersonAuditingIsDoneOrNot(aac001, "ic03", aaa121).booleanValue()) {
/*  72 */       throw new AppException("璇ヤ汉鍛樺凡缁忓仛杩囧吇鑰佸紓鍦拌浆鍏ョ敵璇凤紝浣嗘湭瀹℃牳锛岃鍘诲鏍哥獥鍙ｏ紒");
/*     */     }
/*  74 */     return Boolean.valueOf(false);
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
/*  85 */     OldageTransinApplysBS bs = new OldageTransinApplysBS();
/*  86 */     List<ArchiveregDTO.ArchiveInsurePara> lst = new ArrayList<ArchiveregDTO.ArchiveInsurePara>();
/*  87 */     if (aae140.equalsIgnoreCase("10")) {
/*  88 */       lst = bs.getInsuranceInfo(aac001, aae140);
/*  89 */     } else if (aae140.equalsIgnoreCase("11")) {
/*  90 */       lst = bs.getInsuranceInfo(aac001, aae140);
/*     */     } 
/*  92 */     if (lst != null && !lst.isEmpty()) {
/*  93 */       ArchiveregDTO.ArchiveInsurePara p = lst.get(0);
/*  94 */       AccoutPublicBS accoutBs = new AccoutPublicBS();
/*  95 */       String aae160 = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 102 */       OldageTransinApplyDTO dto = new OldageTransinApplyDTO();
/* 103 */       dto.getClass(); OldageTransinApplyDTO.OldageTransinApplyPara oldageTransinApplyPara = new OldageTransinApplyDTO.OldageTransinApplyPara(dto);
/* 104 */       oldageTransinApplyPara.setAae160(aae160);
/* 105 */       oldageTransinApplyPara.setAaz159(p.getAaz159());
/* 106 */       oldageTransinApplyPara.setAae140(p.getAae140());
/* 107 */       oldageTransinApplyPara.setAae200(accoutBs.getLikePayForMonths(p.getAaz159()));
/* 108 */       oldageTransinApplyPara.setAaz001(p.getAaz001());
/* 109 */       dto.setOldageTransinApplyPara(oldageTransinApplyPara);
/* 110 */       return dto;
/*     */     } 
/* 112 */     throw new AppException("璇ヤ汉鍛樺吇鑰侀櫓绉嶄笉鏄甯哥姸鎬侊紝鏃犳硶鍋氬熀閲戠殑寮傚湴杞叆锛?);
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
/* 123 */     JSONObject jObj = JSONObject.fromObject(accountData);
/* 124 */     JSONObject jObj2 = jObj.getJSONObject("data");
/* 125 */     Double lastyearmoney = Double.valueOf(jObj2.get("lastyearmoney").toString());
/* 126 */     Double lastyearpersonmoney = Double.valueOf(jObj2.get("lastyearpersonmoney").toString());
/* 127 */     Double lastyearunitsmoney = Double.valueOf(jObj2.get("lastyearunitsmoney").toString());
/* 128 */     Double lastyearaccrual = Double.valueOf(jObj2.get("lastyearaccrual").toString());
/* 129 */     Double lastyearpersonaccrual = Double.valueOf(jObj2.get("lastyearpersonaccrual").toString());
/* 130 */     Double lastyearunitsaccrual = Double.valueOf(jObj2.get("lastyearunitsaccrual").toString());
/* 131 */     Double thisyearmoney = Double.valueOf(jObj2.get("thisyearmoney").toString());
/* 132 */     Double thisyearpersonmoney = Double.valueOf(jObj2.get("thisyearpersonmoney").toString());
/* 133 */     Double thisyearunitsmoney = Double.valueOf(jObj2.get("thisyearunitsmoney").toString());
/*     */     
/* 135 */     Double aic099 = Double.valueOf(Arith.add(Arith.add(lastyearpersonmoney.doubleValue(), lastyearpersonaccrual.doubleValue()), thisyearpersonmoney.doubleValue()));
/* 136 */     Double aic102 = Double.valueOf(Arith.add(Arith.add(lastyearmoney.doubleValue(), lastyearaccrual.doubleValue()), thisyearmoney.doubleValue()));
/* 137 */     Double aae020 = Double.valueOf(Arith.add(Arith.add(lastyearunitsmoney.doubleValue(), lastyearunitsaccrual.doubleValue()), thisyearunitsmoney.doubleValue()));
/* 138 */     OldageTransinApplyDTO dto = new OldageTransinApplyDTO();
/* 139 */     dto.getClass(); OldageTransinApplyDTO.OldageTransinApplyPara oldageTransinApplyPara = new OldageTransinApplyDTO.OldageTransinApplyPara(dto);
/* 140 */     oldageTransinApplyPara.setAic099(aic099);
/* 141 */     oldageTransinApplyPara.setAic102(aic102);
/* 142 */     oldageTransinApplyPara.setAic100(aae020);
/* 143 */     dto.setOldageTransinApplyPara(oldageTransinApplyPara);
/* 144 */     return dto;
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
/* 155 */     return Double.valueOf(Arith.div(aae058.doubleValue(), eac003.longValue(), 2));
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
/* 166 */     OldageTransinApplyDTO dto = new OldageTransinApplyDTO();
/* 167 */     dto.getClass(); OldageTransinApplyDTO.OldAgePayBaseExponentPara p = new OldageTransinApplyDTO.OldAgePayBaseExponentPara(dto);
/* 168 */     p.setEic004(Double.valueOf(Arith.div(Arith.mul(aae180.doubleValue(), eac003.longValue()), Arith.mul(eae026.doubleValue(), 12.0D), 2)));
/* 169 */     dto.setOldAgePayBaseExponentPara(p);
/* 170 */     return dto;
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
/* 183 */     FundTransInRegEventBS bs = new FundTransInRegEventBS();
/* 184 */     return bs.fundTransInDetail(ead134, aaa121, ead164, aac003);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Double getProvinceAveragePayBase(Long year) throws AppException {
/* 194 */     AccoutPublicBS bs = new AccoutPublicBS();
/* 195 */     return bs.getProvinceAveragePayBase(year);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long save(OldageTransinApplyDTO oldageTransinApplyDTO) throws Exception {
/* 205 */     Long aaz002 = null;
/*     */     try {
/* 207 */       String aaa121 = null;
/* 208 */       if (oldageTransinApplyDTO.getAae140().equalsIgnoreCase("10")) {
/* 209 */         aaa121 = "A20025";
/*     */       } else {
/* 211 */         aaa121 = "A20026";
/*     */       } 
/* 213 */       aaz002 = BusinessLogBS.initializeBusLog(aaa121, "1");
/* 214 */     } catch (Exception e) {
/* 215 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 217 */     OldageTransinApplyEventBS oldageTransinApplyEventBS = new OldageTransinApplyEventBS();
/* 218 */     oldageTransinApplyDTO.setAaz002(aaz002);
/* 219 */     oldageTransinApplyEventBS.setOldageTransinApplyDTO(oldageTransinApplyDTO);
/* 220 */     oldageTransinApplyEventBS.save();
/*     */ 
/*     */     
/* 223 */     YgDTO dto1 = new YgDTO();
/* 224 */     dto1.setAaa121("A2701");
/* 225 */     dto1.setAac001(oldageTransinApplyDTO.getAac001().toString());
/* 226 */     dto1.setFunctionid("A2701");
/* 227 */     dto1.setSyncStatus("I");
/* 228 */     dto1.setSystemid("003");
/* 229 */     dto1.setFromdata("0");
/* 230 */     dto1.setEae024("0");
/* 231 */     dto1.setInfotype("鎵胯浠?);
/* 232 */     YgBS ygbs = new YgBS();
/* 233 */     ygbs.shenbao(dto1);
/*     */ 
/*     */     
/* 236 */     Thread.sleep(2000L);
/*     */ 
/*     */     
/* 239 */     YgDTO dto2 = new YgDTO();
/* 240 */     dto2.setAaa121("A2702");
/* 241 */     dto2.setAac001(oldageTransinApplyDTO.getAac001().toString());
/* 242 */     dto2.setFunctionid("A2702");
/* 243 */     dto2.setSyncStatus("I");
/* 244 */     dto2.setSystemid("003");
/* 245 */     dto2.setFromdata("0");
/* 246 */     dto2.setEae024("0");
/* 247 */     YgBS ygbs2 = new YgBS();
/* 248 */     ygbs2.shouli(dto2);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 254 */     AuditManager.addAudit(aaz002);
/* 255 */     PrintManager.addBillPrint("JX04210014", "", "aaz002 " + aaz002, true, 2);
/* 256 */     return aaz002;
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
/* 268 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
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
/* 368 */       BusinessLogBS.auditBusLog(aaz002, "1", "1");
/* 369 */     } catch (Exception e) {
/* 370 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*     */     } 
/* 372 */     PrintManager.addBillPrint("JX04210014", "", "aaz002 " + aaz002, true, 2);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String cheakAc43(Long aae041, Long aae042, String aae140, Long aac001) throws AppException {
/* 378 */     FundTransInRegEventBS bs = new FundTransInRegEventBS();
/* 379 */     return bs.checkAc43(aae041, aae042, aae140, aac001);
/*     */   }
/*     */   
/*     */   public void saveSIInfo(OldageTransinApplyDTO dto) throws AppException {
/* 383 */     OldageTransinApplysBS bs = new OldageTransinApplysBS();
/* 384 */     bs.saveSIInfo(dto);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\accoutmgmt\oldagetransinapply\OldageTransinApplyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
