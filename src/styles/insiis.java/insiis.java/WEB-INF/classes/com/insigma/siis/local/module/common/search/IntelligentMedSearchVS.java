/*     */ package WEB.com.insigma.siis.local.module.common.search;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.siis.local.business.common.search.CorpInfoDTO;
/*     */ import com.insigma.siis.local.business.common.search.DiseaseInfoDTO;
/*     */ import com.insigma.siis.local.business.common.search.HospitalInfoDTO;
/*     */ import com.insigma.siis.local.business.common.search.HospitalInfoSearchBS;
/*     */ import com.insigma.siis.local.business.common.search.IntelligentMedSearchBS;
/*     */ import com.insigma.siis.local.business.common.search.IntelligentSearchBS;
/*     */ import com.insigma.siis.local.business.common.search.PersonBrief;
/*     */ import com.insigma.siis.local.business.common.search.PersonDetailsDTO;
/*     */ import com.insigma.siis.local.business.common.search.PersonSearchCandidateDTO;
/*     */ import com.insigma.siis.local.business.common.search.SearchDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.InjuryBenefitBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedInfoDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedInfotBS;
/*     */ import java.util.ArrayList;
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
/*     */ 
/*     */ public class IntelligentMedSearchVS
/*     */   extends VSSupport
/*     */ {
/*     */   protected static final int MIN_SEARCH_LEN = 2;
/*     */   
/*     */   public PersonSearchCandidateDTO searchPerson(String searchText, int start, int limit) throws AppException {
/*  39 */     SearchDTO searchDTO = new SearchDTO();
/*  40 */     searchDTO.setSearchText((searchText == null) ? "" : searchText.trim());
/*  41 */     searchDTO.setStart(start);
/*  42 */     searchDTO.setLimit(limit);
/*     */ 
/*     */     
/*  45 */     if ((searchText.getBytes()).length < 2) {
/*  46 */       return makeEmptyCandidateDTO();
/*     */     }
/*     */ 
/*     */     
/*  50 */     if (containsChinese(searchText)) {
/*     */       
/*  52 */       searchDTO.setMode(1);
/*     */ 
/*     */ 
/*     */     
/*     */     }
/*  57 */     else if (searchText.length() <= 10) {
/*  58 */       searchDTO.setMode(0);
/*     */     } else {
/*  60 */       searchDTO.setMode(2);
/*     */     } 
/*     */     
/*  63 */     return (new IntelligentMedSearchBS()).searchPerson(searchDTO);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PersonDetailsDTO getPersonById(String personId) throws AppException {
/*  73 */     return (new IntelligentSearchBS()).getPersonById(personId);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PersonDetailsDTO getPersonByCardId(String cardId) throws AppException {
/*  83 */     return (new IntelligentSearchBS()).getPersonByCardId(cardId);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List retrieveInjuryRegInfo(Long aac001) throws AppException {
/*  93 */     return InjuryBenefitBS.retrieveInjuryRegInfo(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MedInfoDTO retrieveMedInfo(Long aac001, String cnbflag, String aae031) throws AppException {
/* 103 */     return MedInfotBS.retrieveMedInfo(aac001, cnbflag, aae031);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public CorpInfoDTO getCorpInfoByCode(String eab001) throws AppException {
/* 113 */     return (new IntelligentSearchBS()).getCorpInfoByCode(eab001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public DiseaseInfoDTO getDiseaseInfoByCode(String aka120) throws AppException {
/* 123 */     return (new IntelligentSearchBS()).getDiseaseInfoByCode(aka120);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public HospitalInfoDTO getHospitalInfoByCode(HospitalInfoDTO dto) throws AppException {
/* 133 */     return (new HospitalInfoSearchBS()).getHospitalInfoByCode(dto);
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
/*     */   private boolean containsChinese(String str) {
/* 145 */     for (int i = 0; i < str.length(); i++) {
/*     */       
/* 147 */       if (str.substring(i, i + 1).matches("[\\u4e00-\\u9fa5]+"))
/* 148 */         return true; 
/*     */     } 
/* 150 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private PersonSearchCandidateDTO makeEmptyCandidateDTO() {
/* 159 */     PersonSearchCandidateDTO dto = new PersonSearchCandidateDTO();
/* 160 */     dto.setCount(0L);
/* 161 */     dto.setCandidates(new ArrayList());
/* 162 */     return dto;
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
/*     */   private PersonSearchCandidateDTO makeCandidateDTO(List<PersonBrief> candidates) {
/* 176 */     PersonSearchCandidateDTO dto = new PersonSearchCandidateDTO();
/* 177 */     dto.setCount(candidates.size());
/* 178 */     dto.setCandidates(candidates);
/* 179 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private PersonBrief getTestPersonBreif() {
/* 188 */     PersonBrief pb = new PersonBrief();
/* 189 */     pb.setAac001("0");
/* 190 */     pb.setEac001("1312312313");
/* 191 */     pb.setAac003("娴嬭瘯浜哄憳");
/* 192 */     pb.setAac004("鐢?);
/* 193 */     pb.setAac006("2008-08-09");
/* 194 */     pb.setAae135("3029388928882928382932");
/* 195 */     return pb;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\common\search\IntelligentMedSearchVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
