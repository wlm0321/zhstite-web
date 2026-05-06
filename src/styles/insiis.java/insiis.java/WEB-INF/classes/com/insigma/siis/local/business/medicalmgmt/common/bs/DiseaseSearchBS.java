/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.common.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.injury.entity.Lc32;
/*     */ import com.insigma.siis.local.business.medicalmgmt.diseasecatalogmgmt.entity.Ka06;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.entity.Kb01;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.MedicineBrief;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.MedicineSearchCandidateDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.SearchDTO;
/*     */ import java.util.ArrayList;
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
/*     */ public class DiseaseSearchBS
/*     */ {
/*     */   protected static final int MAX_RETURN_ROWS = 2147483647;
/*     */   
/*     */   public MedicineSearchCandidateDTO searchDisease(SearchDTO searchDTO) throws AppException {
/*  41 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  43 */     ArrayList<MedicineBrief> returnList = new ArrayList<MedicineBrief>();
/*     */     
/*  45 */     long totalCount = 0L;
/*  46 */     long totalCount1 = 0L;
/*     */ 
/*     */     
/*  49 */     StringBuffer hql = new StringBuffer();
/*  50 */     hql.append("from Ka06 a where ");
/*     */ 
/*     */     
/*  53 */     hql.append(" a.aka020 like :searchtext ");
/*  54 */     hql.append("and rownum < :rn");
/*     */ 
/*     */ 
/*     */     
/*  58 */     Query countQuery = sess.createQuery("select count(*) " + hql.toString());
/*  59 */     countQuery.setString("searchtext", "%" + searchDTO.getSearchText().toUpperCase() + "%");
/*     */     
/*  61 */     countQuery.setInteger("rn", 2147483647);
/*  62 */     totalCount = ((Long)countQuery.uniqueResult()).longValue();
/*     */ 
/*     */     
/*  65 */     Query hqlQuery = sess.createQuery(hql.toString());
/*  66 */     hqlQuery.setString("searchtext", "%" + searchDTO.getSearchText().toUpperCase() + "%");
/*  67 */     hqlQuery.setInteger("rn", 2147483647);
/*  68 */     hqlQuery.setFirstResult(searchDTO.getStart());
/*  69 */     hqlQuery.setMaxResults(searchDTO.getLimit());
/*     */     
/*  71 */     List<?> queryList = hqlQuery.list();
/*  72 */     for (int i = 0; i < queryList.size(); i++) {
/*  73 */       MedicineBrief mb = new MedicineBrief();
/*  74 */       Ka06 ka06 = (Ka06)queryList.get(i);
/*  75 */       mb.setKey(ka06.getAka120());
/*  76 */       mb.setValue(ka06.getAka121());
/*  77 */       returnList.add(mb);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 113 */     MedicineSearchCandidateDTO candidate = new MedicineSearchCandidateDTO();
/* 114 */     candidate.setData(returnList);
/* 115 */     candidate.setTotalCount(totalCount + totalCount1);
/* 116 */     return candidate;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public MedicineSearchCandidateDTO searchHos(SearchDTO searchDTO) throws AppException {
/* 122 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 124 */     ArrayList<MedicineBrief> returnList = new ArrayList<MedicineBrief>();
/*     */     
/* 126 */     long totalCount = 0L;
/*     */ 
/*     */     
/* 129 */     StringBuffer hql = new StringBuffer();
/* 130 */     hql.append("from Kb01 a where   AAE100='1' and  ");
/*     */ 
/*     */     
/* 133 */     hql.append(" a.akb022 in ('1' ,'2', '3', '4', '9','5','6') and a.aka020 like :searchtext ");
/* 134 */     hql.append("and rownum < :rn");
/*     */ 
/*     */ 
/*     */     
/* 138 */     Query countQuery = sess.createQuery("select count(*) " + hql.toString());
/* 139 */     countQuery.setString("searchtext", "%" + searchDTO.getSearchText().toUpperCase() + "%");
/*     */     
/* 141 */     countQuery.setInteger("rn", 2147483647);
/* 142 */     totalCount = ((Long)countQuery.uniqueResult()).longValue();
/*     */ 
/*     */     
/* 145 */     Query hqlQuery = sess.createQuery(String.valueOf(hql.toString()) + " order by akb022");
/* 146 */     hqlQuery.setString("searchtext", "%" + searchDTO.getSearchText().toUpperCase() + "%");
/* 147 */     hqlQuery.setInteger("rn", 2147483647);
/* 148 */     hqlQuery.setFirstResult(searchDTO.getStart());
/* 149 */     hqlQuery.setMaxResults(searchDTO.getLimit());
/*     */     
/* 151 */     List<?> queryList = hqlQuery.list();
/* 152 */     for (int i = 0; i < queryList.size(); i++) {
/* 153 */       MedicineBrief mb = new MedicineBrief();
/* 154 */       Kb01 kb01 = (Kb01)queryList.get(i);
/* 155 */       mb.setKey(kb01.getAaz107().toString());
/* 156 */       mb.setValue(kb01.getAae044());
/* 157 */       returnList.add(mb);
/*     */     } 
/*     */     
/* 160 */     MedicineSearchCandidateDTO candidate = new MedicineSearchCandidateDTO();
/* 161 */     candidate.setData(returnList);
/* 162 */     candidate.setTotalCount(totalCount);
/* 163 */     return candidate;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public MedicineSearchCandidateDTO adis(SearchDTO searchDTO) throws AppException {
/* 169 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 171 */     ArrayList<MedicineBrief> returnList = new ArrayList<MedicineBrief>();
/*     */     
/* 173 */     long totalCount = 0L;
/*     */ 
/*     */     
/* 176 */     StringBuffer hql = new StringBuffer();
/* 177 */     hql.append("from Lc32 a where ");
/*     */ 
/*     */     
/* 180 */     hql.append(" a.aka020 like :searchtext ");
/* 181 */     hql.append("and rownum < :rn");
/*     */ 
/*     */ 
/*     */     
/* 185 */     Query countQuery = sess.createQuery("select count(*) " + hql.toString());
/* 186 */     countQuery.setString("searchtext", "%" + searchDTO.getSearchText().toUpperCase() + "%");
/*     */     
/* 188 */     countQuery.setInteger("rn", 2147483647);
/* 189 */     totalCount = ((Long)countQuery.uniqueResult()).longValue();
/*     */ 
/*     */     
/* 192 */     Query hqlQuery = sess.createQuery(String.valueOf(hql.toString()) + " order by eab032");
/* 193 */     hqlQuery.setString("searchtext", "%" + searchDTO.getSearchText().toUpperCase() + "%");
/* 194 */     hqlQuery.setInteger("rn", 2147483647);
/* 195 */     hqlQuery.setFirstResult(searchDTO.getStart());
/* 196 */     hqlQuery.setMaxResults(searchDTO.getLimit());
/*     */     
/* 198 */     List<?> queryList = hqlQuery.list();
/* 199 */     for (int i = 0; i < queryList.size(); i++) {
/* 200 */       MedicineBrief mb = new MedicineBrief();
/* 201 */       Lc32 lc32 = (Lc32)queryList.get(i);
/* 202 */       mb.setKey(lc32.getEaz134().toString());
/* 203 */       mb.setValue(lc32.getEab033());
/* 204 */       returnList.add(mb);
/*     */     } 
/*     */     
/* 207 */     MedicineSearchCandidateDTO candidate = new MedicineSearchCandidateDTO();
/* 208 */     candidate.setData(returnList);
/* 209 */     candidate.setTotalCount(totalCount);
/* 210 */     return candidate;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\common\bs\DiseaseSearchBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
