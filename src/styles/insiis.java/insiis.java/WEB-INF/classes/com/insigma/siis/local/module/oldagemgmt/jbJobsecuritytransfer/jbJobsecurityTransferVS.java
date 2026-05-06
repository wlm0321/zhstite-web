/*     */ package WEB.com.insigma.siis.local.module.oldagemgmt.jbJobsecuritytransfer;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.comm.CodeManager;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.CollectRuleDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.Ac43DTO;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.jbJobsecurityTransferBS;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ac69;
/*     */ import com.insigma.siis.local.module.oldagemgmt.jbJobsecuritytransfer.jbJobsecuritytransferDTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class jbJobsecurityTransferVS
/*     */   extends VSSupport {
/*     */   public CollectRuleDTO Countyearm(Long eac061) throws AppException {
/*  31 */     UnitsPublicBS ubs = new UnitsPublicBS();
/*  32 */     Long aaz289 = Long.valueOf(1203L);
/*  33 */     Long aae035 = Long.valueOf(0L);
/*     */     
/*  35 */     return ubs.getAic020ByPayBaseControl(aaz289, aae035);
/*     */   }
/*     */   public jbJobsecuritytransferDTO calculateBenefit(Long aac001, Long eac061, Long aac006) throws AppException {
/*  38 */     jbJobsecuritytransferDTO dto = new jbJobsecuritytransferDTO();
/*  39 */     jbJobsecurityTransferBS bs = new jbJobsecurityTransferBS();
/*  40 */     PersonnelInsuranceDTO personnelInsuranceDTO = new PersonnelInsuranceDTO();
/*  41 */     personnelInsuranceDTO = getAaz159ByAae140(aac001);
/*  42 */     dto.setAac001(aac001);
/*  43 */     dto.setEac061(eac061);
/*  44 */     dto.setAaz159(personnelInsuranceDTO.getAaz159());
/*  45 */     String eac044 = "03";
/*  46 */     List<BenefitDTO> list_aaz159 = bs.calculateBenefitOnline(aac001, "10");
/*     */     
/*  48 */     bs.OldAccountAccrual(list_aaz159, "2", eac061);
/*     */     
/*  50 */     Long aae041 = bs.getAae041(list_aaz159, aac001, "2");
/*  51 */     dto.setAae041(aae041);
/*     */     
/*  53 */     Double eic014 = (Double)bs.getCalcAvgWageIndex(list_aaz159, aac001, aac006, eac044).getKey();
/*  54 */     dto.setEic014(eic014);
/*     */     
/*  56 */     Double aac180 = bs.getAac180(eac061);
/*     */     
/*  58 */     dto.setAac180(aac180);
/*     */     
/*  60 */     KeyAndValueDTO<Double, Double> dto1 = bs.getIncumbencyPersonnelAccount(list_aaz159);
/*  61 */     dto.setEic005((Double)dto1.getKey());
/*  62 */     dto.setEic006((Double)dto1.getValue());
/*  63 */     if ("01".equals(eac044)) {
/*  64 */       dto.setEic007((Double)dto1.getValue());
/*     */     } else {
/*  66 */       dto.setEic007((Double)dto1.getKey());
/*  67 */     }  return dto;
/*     */   }
/*     */ 
/*     */   
/*     */   public Long save(jbJobsecuritytransferDTO JBCalcDTO) throws AppException {
/*  72 */     jbJobsecurityTransferBS bs = new jbJobsecurityTransferBS();
/*  73 */     Long aaz002 = null;
/*     */     try {
/*  75 */       aaz002 = BusinessLogBS.initializeBusLog("T20013", "1");
/*  76 */     } catch (Exception e) {
/*  77 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/*  79 */     JBCalcDTO.setAaz002(aaz002);
/*  80 */     bs.save(JBCalcDTO);
/*  81 */     AuditManager.addAudit(aaz002);
/*  82 */     PrintManager.addBillPrint("JX01010119", "", "aaz002 " + aaz002, true, 1);
/*  83 */     System.out.println(aaz002);
/*  84 */     return aaz002;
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
/*     */   public void audit(Long aaz002) throws AppException {
/* 100 */     jbJobsecurityTransferBS jbbs = new jbJobsecurityTransferBS(aaz002);
/* 101 */     HBSession session = HBUtil.getHBSession();
/* 102 */     Query query1 = session.createQuery("from Ac69 i where i.aaz002=:aaz002");
/* 103 */     query1.setLong("aaz002", aaz002.longValue());
/* 104 */     List<Ac69> ac69List = query1.list();
/* 105 */     Ac43 ac43 = new Ac43();
/* 106 */     Ac43DTO dto = new Ac43DTO();
/* 107 */     dto.setAaz223(Long.valueOf(HBUtil.getSequence("SQ_AAZ223")));
/* 108 */     dto.setAae079(DateUtil.compactStringToDate(DateUtil.sysDateToNum().toString()));
/* 109 */     dto.setEaz058(Long.valueOf(0L));
/* 110 */     dto.setEaz035(Long.valueOf(0L));
/* 111 */     dto.setAaa027("330400");
/* 112 */     dto.setAae002(((Ac69)ac69List.get(0)).getAac177());
/* 113 */     dto.setAae003(((Ac69)ac69List.get(0)).getAac177());
/* 114 */     dto.setAaa115("1");
/* 115 */     dto.setAab033("0");
/* 116 */     dto.setAac001(((Ac69)ac69List.get(0)).getAac001());
/* 117 */     dto.setAaz001(Long.valueOf(17207L));
/* 118 */     dto.setAae140("12");
/* 119 */     dto.setEac002("0");
/* 120 */     dto.setEac003(Long.valueOf(((Ac69)ac69List.get(0)).getAac179().longValue() * 12L));
/* 121 */     dto.setAic020(((Ac69)ac69List.get(0)).getAac180());
/* 122 */     dto.setAae020(Double.valueOf(0.0D));
/* 123 */     dto.setAae022(((Ac69)ac69List.get(0)).getEac046());
/* 124 */     dto.setAae023(((Ac69)ac69List.get(0)).getEac046());
/* 125 */     dto.setAae058(((Ac69)ac69List.get(0)).getEac046());
/* 126 */     dto.setAae021(Double.valueOf(0.0D));
/* 127 */     dto.setAae024(Double.valueOf(0.0D));
/* 128 */     dto.setAae025(Double.valueOf(0.0D));
/* 129 */     dto.setAae026(Double.valueOf(0.0D));
/* 130 */     dto.setAae027(Double.valueOf(0.0D));
/* 131 */     dto.setAae028(Double.valueOf(0.0D));
/* 132 */     dto.setAae029(Double.valueOf(0.0D));
/* 133 */     dto.setAac013("2");
/* 134 */     dto.setAaz289(Long.valueOf(1002L));
/* 135 */     dto.setAae017("0");
/* 136 */     dto.setEzd001("00");
/* 137 */     dto.setAaz308(Long.valueOf(0L));
/* 138 */     dto.setAae078("1");
/* 139 */     dto.setAaa121("T20013");
/* 140 */     dto.setAaz157(((Ac69)ac69List.get(0)).getAaz157());
/* 141 */     dto.setAaz159(((Ac69)ac69List.get(0)).getAaz159());
/* 142 */     dto.setEac066("70");
/* 143 */     dto.setAae300("9");
/* 144 */     CopyEventBeanExtends.copy(dto, ac43);
/* 145 */     session.save(ac43);
/* 146 */     jbbs.audit();
/* 147 */     session.flush();
/*     */     
/* 149 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */   public int findpeople(Long aac001) throws AppException {
/*     */     int i;
/* 153 */     jbJobsecurityTransferBS bs = new jbJobsecurityTransferBS();
/*     */     
/* 155 */     List<Ac01> list = jbJobsecurityTransferBS.getAc01info(aac001);
/* 156 */     if (list.size() > 0) {
/* 157 */       i = 1;
/*     */     } else {
/* 159 */       i = 0;
/*     */     } 
/* 161 */     return i;
/*     */   }
/*     */   
/*     */   public int checkpeople(Long aac001) {
/*     */     int i;
/* 166 */     jbJobsecurityTransferBS bs = new jbJobsecurityTransferBS();
/*     */     
/* 168 */     List<Ac02> list = jbJobsecurityTransferBS.getAc02info(aac001);
/* 169 */     if (list.size() > 0) {
/* 170 */       i = 1;
/*     */     } else {
/* 172 */       i = 0;
/*     */     } 
/* 174 */     return i;
/*     */   }
/*     */   
/*     */   public int checkAc69(Long aac001) {
/*     */     int i;
/* 179 */     jbJobsecurityTransferBS bs = new jbJobsecurityTransferBS();
/*     */     
/* 181 */     List<Ac69> list = jbJobsecurityTransferBS.getAc69info(aac001);
/* 182 */     if (list.size() > 0) {
/* 183 */       i = 1;
/*     */     } else {
/* 185 */       i = 0;
/*     */     } 
/* 187 */     return i;
/*     */   }
/*     */   public int jbcheckpeople(Long aac001) {
/*     */     int i;
/* 191 */     jbJobsecurityTransferBS bs = new jbJobsecurityTransferBS();
/*     */     
/* 193 */     List<Ac02> list = jbJobsecurityTransferBS.getAc02(aac001);
/* 194 */     if (list.size() > 0) {
/* 195 */       i = 1;
/*     */     } else {
/* 197 */       i = 0;
/*     */     } 
/* 199 */     return i;
/*     */   }
/*     */   
/*     */   public PersonnelInsuranceDTO getAaz159ByAae140(Long aac001) throws AppException {
/* 203 */     HBSession session = HBUtil.getHBSession();
/* 204 */     PersonnelInsuranceDTO insuranceDTO = new PersonnelInsuranceDTO();
/* 205 */     Query query = session
/* 206 */       .createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140 =:aae140 and a.aac008='4'");
/* 207 */     query.setLong("aac001", aac001.longValue());
/* 208 */     query.setString("aae140", "10");
/* 209 */     List<Ac02> list = query.list();
/* 210 */     if (list.size() < 0) {
/* 211 */       throw new AppException("璇ヤ汉鍛樻病鏈夋甯稿弬淇? + 
/* 212 */           CodeManager.getValueByCode("AAE140", "10") + "闄╃!");
/*     */     }
/* 214 */     Ac02 ac02 = list.get(0);
/* 215 */     insuranceDTO.setAaz159(ac02.getAaz159());
/* 216 */     return insuranceDTO;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\jbJobsecuritytransfer\jbJobsecurityTransferVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
