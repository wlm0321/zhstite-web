/*     */ package WEB.com.insigma.siis.local.business.common.search;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.comm.CodeManager;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.entity.Ac90;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.common.entity.Ae10;
/*     */ import com.insigma.siis.local.business.common.search.CorpInfoDTO;
/*     */ import com.insigma.siis.local.business.common.search.DiseaseInfoDTO;
/*     */ import com.insigma.siis.local.business.common.search.JoinCorpDTO;
/*     */ import com.insigma.siis.local.business.common.search.PersonBrief;
/*     */ import com.insigma.siis.local.business.common.search.PersonDetailsDTO;
/*     */ import com.insigma.siis.local.business.common.search.PersonInsuranceDTO;
/*     */ import com.insigma.siis.local.business.common.search.PersonSearchCandidateDTO;
/*     */ import com.insigma.siis.local.business.common.search.SearchDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.diseasecatalogmgmt.entity.Ka06;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class IntelligentMedSearchBS
/*     */ {
/*     */   protected static final int MAX_RETURN_ROWS = 2147483647;
/*     */   public static final int MODE_PERSON_ISCODE = 0;
/*     */   public static final int MODE_PERSON_NAME = 1;
/*     */   public static final int MODE_PERSON_IDCARDNO = 2;
/*     */   protected static final String NORMAL_CARD_STATUS = "2";
/*     */   
/*     */   public PersonSearchCandidateDTO searchPerson(SearchDTO searchDTO) throws AppException {
/*  65 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  67 */     ArrayList<PersonBrief> returnList = new ArrayList<PersonBrief>();
/*     */     
/*  69 */     long count = 0L;
/*     */ 
/*     */     
/*  72 */     StringBuffer hql = new StringBuffer();
/*  73 */     hql.append("from Ac01 a ,Kc51 b where ");
/*  74 */     hql.append(getSearchFieldByName(searchDTO.getMode()));
/*  75 */     hql.append(" like :searchtext ");
/*  76 */     hql.append("and a.aac001=b.aac001");
/*  77 */     hql.append("and b.aae100='1'");
/*  78 */     hql.append("and rownum < :rn order by eac001");
/*     */ 
/*     */     
/*  81 */     Query countQuery = sess.createQuery("select count(*) " + hql.toString());
/*  82 */     countQuery.setString("searchtext", String.valueOf(searchDTO.getSearchText()) + "%");
/*  83 */     countQuery.setInteger("rn", 2147483647);
/*  84 */     count = ((Long)countQuery.uniqueResult()).longValue();
/*     */ 
/*     */     
/*  87 */     Query hqlQuery = sess.createQuery(hql.toString());
/*  88 */     hqlQuery.setString("searchtext", String.valueOf(searchDTO.getSearchText()) + "%");
/*  89 */     hqlQuery.setInteger("rn", 2147483647);
/*  90 */     hqlQuery.setFirstResult(searchDTO.getStart());
/*  91 */     hqlQuery.setMaxResults(searchDTO.getLimit());
/*     */     
/*  93 */     List<?> queryList = hqlQuery.list();
/*  94 */     for (int i = 0; i < queryList.size(); i++) {
/*  95 */       PersonBrief pb = new PersonBrief();
/*  96 */       Ac01 ac01 = (Ac01)queryList.get(i);
/*  97 */       pb.setAac001(ac01.getAac001().toString());
/*  98 */       pb.setAac003(ac01.getAac003());
/*  99 */       pb.setAac004(CodeManager.getValueByCode("AAC004", ac01.getAac004()));
/* 100 */       pb.setAac006(DateUtil.compactStringDateToNormal(ac01.getAac006().toString()));
/* 101 */       pb.setAae135(ac01.getAae135());
/* 102 */       pb.setEac001(ac01.getEac001());
/* 103 */       returnList.add(pb);
/*     */     } 
/*     */ 
/*     */     
/* 107 */     PersonSearchCandidateDTO candidate = new PersonSearchCandidateDTO();
/* 108 */     candidate.setCandidates(returnList);
/* 109 */     candidate.setCount(count);
/* 110 */     return candidate;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PersonDetailsDTO getPersonById(String personId) throws AppException {
/* 121 */     PersonDetailsDTO detailsDTO = new PersonDetailsDTO();
/*     */ 
/*     */     
/* 124 */     HBSession sess = HBUtil.getHBSession();
/* 125 */     personId = (personId == null) ? "" : personId;
/*     */ 
/*     */     
/* 128 */     Ac01 ac01 = (Ac01)sess.get(Ac01.class, Long.valueOf(personId));
/* 129 */     if (ac01 == null) {
/* 130 */       throw new AppException("鏃犳硶鎵惧埌瀵瑰簲鐨勪汉鍛樹俊鎭?);
/*     */     }
/* 132 */     String dept = SysUtil.getCacheCurrentUser().getUser().getDept();
/* 133 */     if (dept != null)
/*     */     {
/* 135 */       if (!"".equalsIgnoreCase(dept))
/*     */       {
/*     */         
/* 138 */         if (ac01.getEab009() != null)
/*     */         {
/* 140 */           if (!"".equalsIgnoreCase(ac01.getEab009()))
/*     */           {
/*     */             
/* 143 */             if (!ac01.getEab009().equalsIgnoreCase(dept)) {
/* 144 */               throw new AppException("璇ヤ汉鍛樻墍浠ュ湪闀?琛楅亾锛? + CodeManager.getValueByCode("EAB009", ac01.getEab009()) + "鎮ㄦ病鏈夋搷浣滄潈闄愶紒");
/*     */             }
/*     */           }
/*     */         }
/*     */       }
/*     */     }
/*     */ 
/*     */     
/* 152 */     BeanUtil.propertyCopy(ac01, detailsDTO);
/*     */ 
/*     */ 
/*     */     
/* 156 */     detailsDTO.setAac004Name(CodeManager.getValueByCode("AAC004", ac01.getAac004()));
/*     */     
/* 158 */     detailsDTO.setAaa029Name(CodeManager.getValueByCode("AAA029", ac01.getAaa029()));
/* 159 */     detailsDTO.setAac006s(DateUtil.compactStringDateToNormal(ac01.getAac006().toString()));
/* 160 */     detailsDTO.setAac007s((ac01.getAac007() == null) ? null : DateUtil.compactStringDateToNormal(ac01.getAac007().toString()));
/*     */     
/* 162 */     detailsDTO.setAac012Name(CodeManager.getValueByCode("AAC012", ac01.getAac012()));
/*     */ 
/*     */ 
/*     */     
/* 166 */     List<Ac02> list = sess.createQuery("from Ac02 a where a.aac001=:aac001 and a.aac008='1' order by a.aae140")
/* 167 */       .setLong("aac001", ac01.getAac001().longValue()).list();
/* 168 */     ArrayList<PersonInsuranceDTO> insurances = new ArrayList<PersonInsuranceDTO>();
/* 169 */     for (int i = 0; i < list.size(); i++) {
/* 170 */       PersonInsuranceDTO insurance = new PersonInsuranceDTO();
/* 171 */       Ac02 ac02 = list.get(i);
/* 172 */       insurance.setAae140(ac02.getAae140());
/* 173 */       insurance.setAae140_value(CodeManager.getValueByCode("AAE140", ac02.getAae140()));
/* 174 */       insurances.add(insurance);
/*     */     } 
/* 176 */     detailsDTO.setInsurances(insurances);
/*     */ 
/*     */ 
/*     */     
/* 180 */     List<JoinCorpDTO> corps = new ArrayList<JoinCorpDTO>();
/*     */     
/* 182 */     Query query = sess.createQuery("select a.aaz001,a.aab004,b.aab001 from Ae10 a,Ab01 b where a.aaz001=b.aaz001 and a.aaz001 in (select b.aaz001 from Ac20 b,Ac02 c where c.aaz159=b.aaz159 and c.aac001=:aac001 and b.aac031='1')");
/* 183 */     query.setLong("aac001", ac01.getAac001().longValue());
/* 184 */     Iterator<?> iterator = query.iterate();
/*     */     
/* 186 */     while (iterator.hasNext()) {
/* 187 */       Object[] obj = (Object[])iterator.next();
/* 188 */       JoinCorpDTO corp = new JoinCorpDTO();
/* 189 */       corp.setAaz001((Long)obj[0]);
/* 190 */       corp.setAab004((String)obj[1]);
/* 191 */       corp.setAab001((String)obj[2]);
/* 192 */       corps.add(corp);
/*     */     } 
/* 194 */     detailsDTO.setCorps(corps);
/*     */     
/* 196 */     return detailsDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PersonDetailsDTO getPersonByCode(String eac001) throws AppException {
/* 207 */     HBSession sess = HBUtil.getHBSession();
/* 208 */     List<Ac01> ac01List = sess.createQuery("from Ac01 a where a.eac001=:eac001").setString("eac001", eac001).list();
/* 209 */     if (ac01List.size() <= 0) {
/* 210 */       throw new AppException("绀句繚缂栫爜涓嶅瓨鍦?);
/*     */     }
/*     */     
/* 213 */     return getPersonById(((Ac01)ac01List.get(0)).getAac001().toString());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public CorpInfoDTO getCorpInfoByCode(String aab001) throws AppException {
/* 224 */     CorpInfoDTO dto = new CorpInfoDTO();
/* 225 */     HBSession sess = HBUtil.getHBSession();
/* 226 */     List<Ab01> ab01List = sess.createQuery("from Ab01 a where a.aab001='" + aab001 + "'").list();
/* 227 */     if (ab01List.size() <= 0) {
/* 228 */       throw new AppException("鍗曚綅缂栫爜涓嶅瓨鍦?);
/*     */     }
/* 230 */     Ab01 ab01 = ab01List.get(0);
/* 231 */     String dept = SysUtil.getCacheCurrentUser().getUser().getDept();
/* 232 */     if (dept != null)
/*     */     {
/* 234 */       if (!"".equalsIgnoreCase(dept))
/*     */       {
/*     */         
/* 237 */         if (ab01.getEab009() != null)
/*     */         {
/* 239 */           if (!"".equalsIgnoreCase(ab01.getEab009()))
/*     */           {
/*     */             
/* 242 */             if (!ab01.getEab009().equalsIgnoreCase(dept))
/* 243 */               throw new AppException("璇ュ崟浣嶆墍浠ュ湪闀?琛楅亾锛? + CodeManager.getValueByCode("EAB009", ab01.getEab009()) + "鎮ㄦ病鏈夋搷浣滄潈闄愶紒"); 
/*     */           }
/*     */         }
/*     */       }
/*     */     }
/* 248 */     BeanUtil.propertyCopy(ab01, dto);
/* 249 */     Ae10 ae10 = (Ae10)sess.load(Ae10.class, ab01.getAaz001());
/* 250 */     dto.setAab004(ae10.getAab004());
/* 251 */     return dto;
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
/*     */   public PersonDetailsDTO getPersonByCardId(String cardid) throws AppException {
/* 263 */     HBSession sess = HBUtil.getHBSession();
/* 264 */     List<Ac90> list = sess.createQuery("from Ac90 where eac051=:eac051")
/* 265 */       .setString("eac051", cardid).list();
/* 266 */     if (list.size() <= 0)
/* 267 */       throw new AppException("绀句繚鍗″彿涓嶅瓨鍦?); 
/* 268 */     if (list.size() > 1) {
/* 269 */       throw new AppException("绀句繚鍗″彿閲嶅");
/*     */     }
/* 271 */     Ac90 ac90 = list.get(0);
/* 272 */     if (!ac90.getEac054().equals("2"))
/* 273 */       throw new AppException("绀句繚鍗＄姸鎬佷笉姝ｅ父锛? + CodeManager.getValueByCode("EAC054", ac90.getEac054())); 
/* 274 */     return getPersonById(ac90.getId().getAac001().toString());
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
/*     */   public DiseaseInfoDTO getDiseaseInfoByCode(String aka120) throws AppException {
/* 286 */     DiseaseInfoDTO dto = new DiseaseInfoDTO();
/* 287 */     HBSession sess = HBUtil.getHBSession();
/* 288 */     List<Ka06> ka06List = sess.createQuery("from Ka06 a where a.aka120='" + aka120 + "'").list();
/* 289 */     if (ka06List.size() <= 0) {
/* 290 */       throw new AppException("鐤剧梾缂栫爜涓嶅瓨鍦?);
/*     */     }
/* 292 */     Ka06 ka06 = ka06List.get(0);
/* 293 */     BeanUtil.propertyCopy(ka06, dto);
/* 294 */     return dto;
/*     */   }
/*     */ 
/*     */   
/*     */   private String getSearchFieldByName(int mode) throws AppException {
/* 299 */     switch (mode) {
/*     */       
/*     */       case 0:
/* 302 */         return "a.eac001";
/*     */       
/*     */       case 1:
/* 305 */         return "a.aac003";
/*     */       
/*     */       case 2:
/* 308 */         return "a.AAE135";
/*     */     } 
/* 310 */     throw new AppException("涓嶆敮鎸佺殑鎼滅储妯″紡");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\common\search\IntelligentMedSearchBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
