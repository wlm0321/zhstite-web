/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.comm.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.comm.CommQueryBS;
/*     */ import com.insigma.odin.framework.comm.query.PageQueryData;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.OrgIntelligentSearchDTO;
/*     */ import com.insigma.siis.local.business.common.search.SearchDTO;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.Iterator;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class OrgIntelligentSearchBS
/*     */   extends BSSupport
/*     */ {
/*     */   protected static final int MAX_RETURN_ROWS = 2147483647;
/*     */   public static final int MODE_ORG_ISCODE = 0;
/*     */   public static final int MODE_ORG_NAME = 1;
/*     */   public static final int MODE_ORG_TAXNO = 2;
/*     */   
/*     */   public PageQueryData intelligentSearchOrgInfo(SearchDTO searchDTO) throws AppException {
/*  58 */     StringBuffer hql = new StringBuffer();
/*  59 */     hql.append("select b.aab019,b.aab030,e.aab004,b.aaz001,b.aab001,b.eab009 from Ab01 b,Ae10 e where b.aaz001=e.aaz001 and ");
/*  60 */     String SearchField = getSearchFieldByName(searchDTO.getMode());
/*  61 */     if (SearchField.equalsIgnoreCase("aab004")) {
/*  62 */       hql.append("e." + SearchField);
/*     */     } else {
/*  64 */       hql.append("b." + SearchField);
/*     */     } 
/*  66 */     hql.append(" like '%" + searchDTO.getSearchText() + "%' ");
/*  67 */     hql.append(" and rownum < 2147483647");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  82 */     CommQueryBS bs = new CommQueryBS();
/*  83 */     return bs.query(hql.toString(), "SQL", (Integer.valueOf(searchDTO.getStart()) == null) ? 0 : searchDTO.getStart(), searchDTO.getLimit());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public OrgIntelligentSearchDTO checkTheInfoNumberIsOne(SearchDTO searchDTO) throws AppException {
/*  94 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  96 */     StringBuffer hql = new StringBuffer();
/*  97 */     hql.append("select b.aab019,b.aab030,e.aab004,b.aaz001,b.aab001,b.eab009  from Ab01 b,Ae10 e where b.aaz001=e.aaz001 and ");
/*  98 */     String SearchField = getSearchFieldByName(searchDTO.getMode());
/*  99 */     if (SearchField.equalsIgnoreCase("aab004")) {
/* 100 */       hql.append("e." + SearchField);
/*     */     } else {
/* 102 */       hql.append("b." + SearchField);
/*     */     } 
/* 104 */     hql.append(" like '%" + searchDTO.getSearchText() + "%' ");
/* 105 */     hql.append(" and rownum < 2147483647");
/*     */ 
/*     */     
/* 108 */     Query hqlQuery = sess.createQuery(hql.toString());
/* 109 */     Iterator<?> iterator = hqlQuery.iterate();
/* 110 */     int count = 0;
/* 111 */     while (iterator.hasNext()) {
/* 112 */       count++;
/* 113 */       iterator.next();
/*     */     } 
/* 115 */     OrgIntelligentSearchDTO dto = new OrgIntelligentSearchDTO();
/* 116 */     dto.getClass(); OrgIntelligentSearchDTO.OrgIntelligentSearchPara p = new OrgIntelligentSearchDTO.OrgIntelligentSearchPara(dto);
/* 117 */     if (count > 1) {
/* 118 */       p.setNumFalg(Boolean.valueOf(true));
/* 119 */       p.setDoFalg(SearchField);
/* 120 */       dto.setOrgIntelligentSearchPara(p);
/*     */     } else {
/* 122 */       p.setNumFalg(Boolean.valueOf(false));
/* 123 */       p.setDoFalg(SearchField);
/* 124 */       dto.setOrgIntelligentSearchPara(p);
/*     */     } 
/* 126 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public OrgIntelligentSearchDTO getOrgInfoByEab001(String aab001) throws AppException {
/* 136 */     HBSession sess = HBUtil.getHBSession();
/* 137 */     String dept = SysUtil.getCacheCurrentUser().getUser().getDept();
/* 138 */     Query hqlQuery = null;
/* 139 */     hqlQuery = sess
/* 140 */       .createQuery("select b.aab019,b.aab030,e.aab004,b.aaz001,b.aab001,b.eab009 from Ab01 b,Ae10 e where b.aaz001=e.aaz001 and b.aab001 like '%" + aab001 + "%' ");
/* 141 */     Iterator<?> iterator = hqlQuery.iterate();
/* 142 */     OrgIntelligentSearchDTO dto = new OrgIntelligentSearchDTO();
/* 143 */     if (iterator.hasNext()) {
/* 144 */       Object[] obj = (Object[])iterator.next();
/* 145 */       dto.setAab019((String)obj[0]);
/* 146 */       dto.setAab030((String)obj[1]);
/* 147 */       dto.setAab004((String)obj[2]);
/* 148 */       dto.setAaz001((Long)obj[3]);
/* 149 */       dto.setAab001((String)obj[4]);
/* 150 */       dto.setEab009((String)obj[5]);
/*     */     } else {
/*     */       
/* 153 */       throw new AppException("鍗曚綅缂栫爜涓嶅瓨鍦?);
/*     */     } 
/* 155 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public OrgIntelligentSearchDTO getOrgInfoByAab030(String aab030) throws AppException {
/* 165 */     HBSession sess = HBUtil.getHBSession();
/* 166 */     String dept = SysUtil.getCacheCurrentUser().getUser().getDept();
/* 167 */     Query hqlQuery = null;
/* 168 */     if (dept == null || "".equalsIgnoreCase(dept)) {
/* 169 */       hqlQuery = sess
/* 170 */         .createQuery("select b.aab019,b.aab030,e.aab004,b.aaz001,b.aab001,b.eab009 from Ab01 b,Ae10 e where b.aaz001=e.aaz001 and b.aab030 like '%" + aab030 + "%' ");
/*     */     } else {
/* 172 */       hqlQuery = sess
/* 173 */         .createQuery("select b.aab019,b.aab030,e.aab004,b.aaz001,b.aab001,b.eab009 from Ab01 b,Ae10 e where b.aaz001=e.aaz001 and b.aab030 like '%" + aab030 + "%'  and (b.eab009 is null or b.eab009 =' " + dept + "'");
/* 174 */     }  Iterator<?> iterator = hqlQuery.iterate();
/* 175 */     OrgIntelligentSearchDTO dto = new OrgIntelligentSearchDTO();
/* 176 */     if (iterator.hasNext()) {
/* 177 */       Object[] obj = (Object[])iterator.next();
/* 178 */       dto.setAab019((String)obj[0]);
/* 179 */       dto.setAab030((String)obj[1]);
/* 180 */       dto.setAab004((String)obj[2]);
/* 181 */       dto.setAaz001((Long)obj[3]);
/* 182 */       dto.setAab001((String)obj[4]);
/* 183 */       dto.setEab009((String)obj[5]);
/*     */     } else {
/*     */       
/* 186 */       throw new AppException("鍗曚綅绋庡彿涓嶅瓨鍦?);
/*     */     } 
/* 188 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public OrgIntelligentSearchDTO getOrgInfoByAae044(String aab004) throws AppException {
/* 198 */     HBSession sess = HBUtil.getHBSession();
/* 199 */     String dept = SysUtil.getCacheCurrentUser().getUser().getDept();
/* 200 */     Query hqlQuery = null;
/* 201 */     if (dept == null || "".equalsIgnoreCase(dept)) {
/* 202 */       hqlQuery = sess
/* 203 */         .createQuery("select b.aab019,b.aab030,e.aab004,b.aaz001,b.aab001,e.ead009 from Ab01 b,Ae10 e where b.aaz001=e.aaz001 and e.aab004 like '%" + aab004 + "%' ");
/*     */     } else {
/* 205 */       hqlQuery = sess.createQuery("select e.aab019,b.aab030,e.aab004,b.aaz001,b.aab001,e.ead009 from Ab01 b,Ae10 e where b.aaz001=e.aaz001 and e.aab004 like '%" + aab004 + "%' and (e.eab009 is null or e.eab009 =' " + dept + "'");
/* 206 */     }  Iterator<?> iterator = hqlQuery.iterate();
/* 207 */     OrgIntelligentSearchDTO dto = new OrgIntelligentSearchDTO();
/* 208 */     if (iterator.hasNext()) {
/* 209 */       Object[] obj = (Object[])iterator.next();
/* 210 */       dto.setAab019((String)obj[0]);
/* 211 */       dto.setAab030((String)obj[1]);
/* 212 */       dto.setAab004((String)obj[2]);
/* 213 */       dto.setAaz001((Long)obj[3]);
/* 214 */       dto.setAab001((String)obj[4]);
/* 215 */       dto.setEab009((String)obj[5]);
/*     */     } else {
/*     */       
/* 218 */       throw new AppException("鍗曚綅鍚嶇О涓嶅瓨鍦?);
/*     */     } 
/* 220 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private String getSearchFieldByName(int mode) throws AppException {
/* 230 */     switch (mode) {
/*     */       
/*     */       case 0:
/* 233 */         return "aab001";
/*     */       
/*     */       case 1:
/* 236 */         return "aab004";
/*     */       
/*     */       case 2:
/* 239 */         return "aab030";
/*     */     } 
/* 241 */     throw new AppException("涓嶆敮鎸佺殑鎼滅储妯″紡");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\comm\bs\OrgIntelligentSearchBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
