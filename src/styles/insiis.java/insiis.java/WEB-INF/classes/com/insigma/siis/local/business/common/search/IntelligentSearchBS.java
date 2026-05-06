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
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class IntelligentSearchBS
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
/*  73 */     hql.append("from Ac01 where ");
/*  74 */     hql.append(getSearchFieldByName(searchDTO.getMode()));
/*  75 */     hql.append(" like :searchtext ");
/*  76 */     hql.append("and rownum < :rn order by eac001");
/*     */ 
/*     */     
/*  79 */     Query countQuery = sess.createQuery("select count(*) " + hql.toString());
/*  80 */     countQuery.setString("searchtext", String.valueOf(searchDTO.getSearchText()) + "%");
/*  81 */     countQuery.setInteger("rn", 2147483647);
/*  82 */     count = ((Long)countQuery.uniqueResult()).longValue();
/*     */ 
/*     */     
/*  85 */     Query hqlQuery = sess.createQuery(hql.toString());
/*  86 */     hqlQuery.setString("searchtext", String.valueOf(searchDTO.getSearchText()) + "%");
/*  87 */     hqlQuery.setInteger("rn", 2147483647);
/*  88 */     hqlQuery.setFirstResult(searchDTO.getStart());
/*  89 */     hqlQuery.setMaxResults(searchDTO.getLimit());
/*     */     
/*  91 */     List<?> queryList = hqlQuery.list();
/*  92 */     for (int i = 0; i < queryList.size(); i++) {
/*  93 */       PersonBrief pb = new PersonBrief();
/*  94 */       Ac01 ac01 = (Ac01)queryList.get(i);
/*  95 */       pb.setAac001(ac01.getAac001().toString());
/*  96 */       pb.setAac003(ac01.getAac003());
/*  97 */       pb.setAac004(CodeManager.getValueByCode("AAC004", ac01.getAac004()));
/*  98 */       pb.setAac006(DateUtil.compactStringDateToNormal(ac01.getAac006().toString()));
/*  99 */       pb.setAae135(ac01.getAae135());
/* 100 */       pb.setEac001(ac01.getEac001());
/* 101 */       returnList.add(pb);
/*     */     } 
/*     */ 
/*     */     
/* 105 */     PersonSearchCandidateDTO candidate = new PersonSearchCandidateDTO();
/* 106 */     candidate.setCandidates(returnList);
/* 107 */     candidate.setCount(count);
/* 108 */     return candidate;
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
/* 119 */     PersonDetailsDTO detailsDTO = new PersonDetailsDTO();
/*     */ 
/*     */     
/* 122 */     HBSession sess = HBUtil.getHBSession();
/* 123 */     personId = (personId == null) ? "" : personId;
/*     */ 
/*     */     
/* 126 */     Ac01 ac01 = (Ac01)sess.get(Ac01.class, Long.valueOf(personId));
/* 127 */     if (ac01 == null) {
/* 128 */       throw new AppException("鏃犳硶鎵惧埌瀵瑰簲鐨勪汉鍛樹俊鎭?);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 134 */     BeanUtil.propertyCopy(ac01, detailsDTO);
/*     */ 
/*     */ 
/*     */     
/* 138 */     detailsDTO.setAac004Name(CodeManager.getValueByCode("AAC004", ac01.getAac004()));
/*     */     
/* 140 */     detailsDTO.setAaa029Name(CodeManager.getValueByCode("AAA029", ac01.getAaa029()));
/* 141 */     detailsDTO.setAac006s(DateUtil.compactStringDateToNormal(ac01.getAac006().toString()));
/* 142 */     detailsDTO.setAac007s((ac01.getAac007() == null) ? null : DateUtil.compactStringDateToNormal(ac01.getAac007().toString()));
/*     */     
/* 144 */     detailsDTO.setAac012Name(CodeManager.getValueByCode("AAC012", ac01.getAac012()));
/*     */ 
/*     */ 
/*     */     
/* 148 */     List<Ac02> list = sess.createQuery("from Ac02 a where a.aac001=:aac001 and a.aac008='1' order by a.aae140")
/* 149 */       .setLong("aac001", ac01.getAac001().longValue()).list();
/* 150 */     ArrayList<PersonInsuranceDTO> insurances = new ArrayList<PersonInsuranceDTO>();
/* 151 */     for (int i = 0; i < list.size(); i++) {
/* 152 */       PersonInsuranceDTO insurance = new PersonInsuranceDTO();
/* 153 */       Ac02 ac02 = list.get(i);
/* 154 */       insurance.setAae140(ac02.getAae140());
/* 155 */       insurance.setAae140_value(CodeManager.getValueByCode("AAE140", ac02.getAae140()));
/* 156 */       insurances.add(insurance);
/*     */     } 
/* 158 */     detailsDTO.setInsurances(insurances);
/*     */ 
/*     */ 
/*     */     
/* 162 */     List<JoinCorpDTO> corps = new ArrayList<JoinCorpDTO>();
/*     */     
/* 164 */     SQLQuery query = sess.createSQLQuery("select distinct a.aaz001,a.aab004,b.aab001 from Ae10 a,Ab01 b,(select * from ac20 union all select * from ac25) c where c.aaz001 = b.aaz001 and b.aaz001 = a.aaz001 and c.aac031 in ('1','2') and c.aac001=:aac001");
/* 165 */     query.setLong("aac001", ac01.getAac001().longValue());
/* 166 */     Iterator<?> iterator = query.list().iterator();
/* 167 */     while (iterator.hasNext()) {
/* 168 */       Object[] obj = (Object[])iterator.next();
/* 169 */       JoinCorpDTO corp = new JoinCorpDTO();
/* 170 */       if (obj[0] != null)
/* 171 */         corp.setAaz001(Long.valueOf(obj[0].toString())); 
/* 172 */       if (obj[1] != null)
/* 173 */         corp.setAab004(obj[1].toString()); 
/* 174 */       if (obj[2] != null)
/* 175 */         corp.setAab001(obj[2].toString()); 
/* 176 */       corps.add(corp);
/*     */     } 
/* 178 */     detailsDTO.setCorps(corps);
/* 179 */     return detailsDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */
<odin:gridColumn  header="单位编码" dataIndex="aab001" width="70"/>
<odin:gridColumn  header="单位名称" dataIndex="aab004" width="150"/>
<odin:gridColumn  header="单位类型" dataIndex="aab019" editor="select" codeType="AAB019" width="100"/>
<odin:gridColumn  header="经济类型" dataIndex="aab020" editor="select" codeType="AAB020" width="60"/>
<odin:gridColumn  header="隶属关系" dataIndex="aab021" editor="select" codeType="AAB021" width="60"/>
<odin:gridColumn  header="所属行业" dataIndex="aab022" editor="select" codeType="AAB022" width="60"/>
<odin:gridColumn  header="主管部门" dataIndex="aab023" editor="select" codeType="AAB023" width="60"/>
<odin:gridColumn  header="税号税号" dataIndex="aab030" width="100"/>
<odin:gridColumn  header="联系人税" dataIndex="aae004" width="60"/>
<odin:gridColumn  header="联系电话" dataIndex="aae005" width="80"/>
<odin:gridColumn  header="地址税号" dataIndex="aae006" width="150" isLast="true"/>
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PersonDetailsDTO getPersonByCode(String eac001) throws AppException {
/* 190 */     HBSession sess = HBUtil.getHBSession();
/* 191 */     List<Ac01> ac01List = sess.createQuery("from Ac01 a where a.eac001=:eac001").setString("eac001", eac001).list();
/* 192 */     if (ac01List.size() <= 0) {
/* 193 */       throw new AppException("绀句繚缂栫爜涓嶅瓨鍦?);
/*     */     }
/*     */     
/* 196 */     return getPersonById(((Ac01)ac01List.get(0)).getAac001().toString());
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
/* 207 */     CorpInfoDTO dto = new CorpInfoDTO();
/* 208 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 227 */     List<Ab01> ab01List = sess.createQuery("from Ab01 a where a.aab001='" + aab001 + "'").list();
/* 228 */     if (ab01List.size() <= 0) {
/* 229 */       throw new AppException("鍗曚綅缂栫爜涓嶅瓨鍦?);
/*     */     }
/* 231 */     Ab01 ab01 = ab01List.get(0);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 251 */     BeanUtil.propertyCopy(ab01, dto);
/* 252 */     Ae10 ae10 = (Ae10)sess.load(Ae10.class, ab01.getAaz001());
/* 253 */     dto.setAab004(ae10.getAab004());
/* 254 */     return dto;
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
/* 266 */     HBSession sess = HBUtil.getHBSession();
/* 267 */     List<Ac90> list = sess.createQuery("from Ac90 where eac051=:eac051")
/* 268 */       .setString("eac051", cardid).list();
/* 269 */     if (list.size() <= 0)
/* 270 */       throw new AppException("绀句繚鍗″彿涓嶅瓨鍦?); 
/* 271 */     if (list.size() > 1) {
/* 272 */       throw new AppException("绀句繚鍗″彿閲嶅");
/*     */     }
/* 274 */     Ac90 ac90 = list.get(0);
/* 275 */     if (!ac90.getEac054().equals("2"))
/* 276 */       throw new AppException("绀句繚鍗＄姸鎬佷笉姝ｅ父锛? + CodeManager.getValueByCode("EAC054", ac90.getEac054())); 
/* 277 */     return getPersonById(ac90.getId().getAac001().toString());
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
/* 289 */     DiseaseInfoDTO dto = new DiseaseInfoDTO();
/* 290 */     HBSession sess = HBUtil.getHBSession();
/* 291 */     List<Ka06> ka06List = sess.createQuery("from Ka06 a where a.aka120='" + aka120 + "'").list();
/* 292 */     if (ka06List.size() <= 0) {
/* 293 */       throw new AppException("鐤剧梾缂栫爜涓嶅瓨鍦?);
/*     */     }
/* 295 */     Ka06 ka06 = ka06List.get(0);
/* 296 */     BeanUtil.propertyCopy(ka06, dto);
/* 297 */     return dto;
/*     */   }
/*     */ 
/*     */   
/*     */   private String getSearchFieldByName(int mode) throws AppException {
/* 302 */     switch (mode) {
/*     */       
/*     */       case 0:
/* 305 */         return "eac001";
/*     */       
/*     */       case 1:
/* 308 */         return "aac003";
/*     */       
/*     */       case 2:
/* 311 */         return "AAE135";
/*     */     } 
/* 313 */     throw new AppException("涓嶆敮鎸佺殑鎼滅储妯″紡");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\common\search\IntelligentSearchBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
