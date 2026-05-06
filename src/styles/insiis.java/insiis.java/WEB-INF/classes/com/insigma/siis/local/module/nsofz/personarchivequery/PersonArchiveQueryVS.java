/*     */ package WEB.com.insigma.siis.local.module.nsofz.personarchivequery;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.AccoutPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ArchiveQueryDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelPropertyDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.PersonInfoDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.bs.CardInfoBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.bs.CardRegDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesCommonBS;
/*     */ import com.insigma.siis.local.business.common.bs.YearCal;
/*     */ import com.insigma.siis.local.business.medicalmgmt.blacklistmgmt.bs.BlackListMgmtBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.entity.Kc41;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class PersonArchiveQueryVS
/*     */   extends VSSupport
/*     */ {
/*     */   public PersonInfoDTO getPersonnelBasicInfo(String eac001) throws AppException {
/*  39 */     PersonPublicBS bs = new PersonPublicBS();
/*  40 */     PersonInfoDTO dto = bs.getPersonInfo(eac001);
/*  41 */     String sql = "select aic162 from ic10 where aac001=(select aac001 from ac01 where eac001='" + eac001 + "') and aae140 in ('10','11','20')";
/*  42 */     List<HashMap> hpLst = ArchivesCommonBS.getQueryInfoByManulSQL(sql);
/*  43 */     String aic162 = null;
/*  44 */     if (hpLst.size() > 0) {
/*  45 */       HashMap hp = hpLst.get(0);
/*  46 */       aic162 = (String)hp.get("aic162");
/*  47 */       dto.setAic162(DateUtil.stringToDate(aic162.substring(0, 10), "yyyy-MM-dd"));
/*     */     } 
/*  49 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PersonnelPropertyDTO getPersonnelProperty(Long aac001) throws AppException {
/*  58 */     PersonPublicBS bs = new PersonPublicBS();
/*  59 */     return bs.getPersonnelProperty(aac001);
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
/*     */   public List<PersonnelInsuranceDTO> getPersonnelInsuranceInfo(Long aac001, String eac070, String queryFlag) throws AppException {
/*  72 */     PersonnelInsuranceBS bs = new PersonnelInsuranceBS();
/*  73 */     return bs.getPersonnelInsuranceInfoFromAc02AndAc20(aac001, eac070, queryFlag);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<PersonnelInsuranceDTO> getPersonnelHistoryInsuranceInfo(Long aac001) throws AppException {
/*  84 */     PersonnelInsuranceBS bs = new PersonnelInsuranceBS();
/*  85 */     return bs.getPersonnelHistoryInsuranceInfo(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<PersonnelInsuranceDTO> getPersonnelNaturalInsuranceInfo(Long aac001) throws AppException {
/*  96 */     return (new PersonnelInsuranceBS()).getPersonnelNaturalInsuranceInfo(aac001);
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
/*     */   public ArchiveQueryDTO getMedicalAccumulativeInfo(Long aac001, Long year, String medicalAccountState) throws AppException {
/* 108 */     PersonPublicBS bs = new PersonPublicBS();
/* 109 */     return bs.getMedicalAccumulativeInfo(aac001, year, medicalAccountState);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<KeyAndValueDTO> getAae140KeyAndValue(Long aac001) throws AppException {
/* 119 */     PersonPublicBS bs = new PersonPublicBS();
/* 120 */     return bs.getAae140KeyAndValue(aac001);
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
/*     */   public List<KeyAndValueDTO> getMedicalInsureKeyAndValue(Long aac001, String medicalAccountState) throws AppException {
/* 132 */     PersonPublicBS bs = new PersonPublicBS();
/* 133 */     return bs.getMedicalInsureKeyAndValue(aac001, medicalAccountState);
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ArchiveQueryDTO getPersonChangeInfo(Long aaz002, Boolean changeFlag, Boolean archiveFlag, Boolean propertyFlag) throws AppException {
/* 167 */     PersonPublicBS bs = new PersonPublicBS();
/* 168 */     return bs.getPersonChangeInfo(aaz002, changeFlag, archiveFlag, propertyFlag);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ArchiveQueryDTO getPersonArchiveQuery(Long aac001) throws AppException {
/* 178 */     PersonPublicBS bs = new PersonPublicBS();
/* 179 */     return bs.getPersonArchiveQuery(aac001, "change");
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
/*     */   public ArchiveQueryDTO getMedicalAccountInfo(Long aac001, String aae140) throws AppException {
/* 200 */     AccoutPublicBS bs = new AccoutPublicBS();
/* 201 */     return bs.getMedicalAccountInfo(aac001, aae140);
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
/*     */   public ArchiveQueryDTO getMedicalDeskAccountInfo(Long aac001, String eke054, String ake010beg, String ake010end, String aka078, String aka030, String medicalAccountState) throws AppException {
/* 217 */     AccoutPublicBS bs = new AccoutPublicBS();
/* 218 */     return bs.getMedicalDeskAccountInfo(aac001, eke054, ake010beg, ake010end, aka078, aka030, medicalAccountState);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ArchiveQueryDTO getMedicalBlackList(Long aac001) throws AppException {
/* 228 */     PersonPublicBS bs = new PersonPublicBS();
/* 229 */     return bs.getPersonArchiveQuery(aac001, "black");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Kc41> getSpecialMedicalBlackList(Long aac001) throws AppException {
/* 239 */     BlackListMgmtBS bs = new BlackListMgmtBS();
/* 240 */     List<Kc41> kc41Lst = bs.getDYHMD(aac001);
/* 241 */     return kc41Lst;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long getMedicalYearPara() throws AppException {
/* 250 */     YearCal bs = new YearCal();
/* 251 */     SysCal sysCal = new SysCal();
/* 252 */     Long year = bs.getYear("20", sysCal.getOpym());
/* 253 */     return year;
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
/*     */   public ArchiveQueryDTO getMedicalAccountListInfo(Long aac001, Long aae001, String aae036beg, String aae036end, String medicalAccountState) throws AppException {
/* 267 */     AccoutPublicBS bs = new AccoutPublicBS();
/* 268 */     return bs.getMedicalAccountInfo(aac001, aae001, aae036beg, aae036end, medicalAccountState);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Double getMedicalAccountByAccountState(Long aac001, String medicalAccountState) throws AppException {
/* 279 */     AccoutPublicBS bs = new AccoutPublicBS();
/* 280 */     return bs.getMedicalAccountByAccountState(aac001, medicalAccountState);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ArchiveQueryDTO getArchivePersonMedicalBase(Long aac001) throws AppException {
/* 291 */     PersonPublicBS bs = new PersonPublicBS();
/* 292 */     return bs.getArchivePersonMedicalBase(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public CardRegDTO getReceiveCardInfo(Long aac001) throws AppException {
/* 303 */     CardInfoBS bs = new CardInfoBS();
/* 304 */     return bs.getReceiveCardInfo(aac001);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\nsofz\personarchivequery\PersonArchiveQueryVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
