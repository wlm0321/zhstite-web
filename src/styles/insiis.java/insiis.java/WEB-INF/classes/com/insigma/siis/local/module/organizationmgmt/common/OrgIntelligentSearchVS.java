/*     */ package WEB.com.insigma.siis.local.module.organizationmgmt.common;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.comm.query.PageQueryData;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.OrgIntelligentSearchBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.OrgIntelligentSearchDTO;
/*     */ import com.insigma.siis.local.business.common.search.SearchDTO;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class OrgIntelligentSearchVS
/*     */   extends VSSupport
/*     */ {
/*     */   public PageQueryData intelligentSearchOrgInfo(String searchText, int start, int limit) throws AppException {
/*  24 */     SearchDTO searchDTO = new SearchDTO();
/*  25 */     searchDTO.setSearchText((searchText == null) ? "" : searchText.trim());
/*  26 */     searchDTO.setStart(start);
/*  27 */     searchDTO.setLimit(limit);
/*     */ 
/*     */ 
/*     */     
/*  31 */     if (containsChinese(searchText)) {
/*     */       
/*  33 */       searchDTO.setMode(1);
/*     */ 
/*     */ 
/*     */     
/*     */     }
/*  38 */     else if (searchText.length() <= 10) {
/*  39 */       searchDTO.setMode(0);
/*     */     } else {
/*  41 */       searchDTO.setMode(2);
/*     */     } 
/*     */     
/*  44 */     return (new OrgIntelligentSearchBS()).intelligentSearchOrgInfo(searchDTO);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public OrgIntelligentSearchDTO checkTheInfoNumberIsOne(String searchText) throws AppException {
/*  54 */     SearchDTO searchDTO = new SearchDTO();
/*  55 */     searchDTO.setSearchText((searchText == null) ? "" : searchText.trim());
/*     */     
/*  57 */     if (containsChinese(searchText)) {
/*     */       
/*  59 */       searchDTO.setMode(1);
/*     */ 
/*     */ 
/*     */     
/*     */     }
/*  64 */     else if (searchText.length() <= 10) {
/*  65 */       searchDTO.setMode(0);
/*     */     } else {
/*  67 */       searchDTO.setMode(2);
/*     */     } 
/*     */     
/*  70 */     return (new OrgIntelligentSearchBS()).checkTheInfoNumberIsOne(searchDTO);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public OrgIntelligentSearchDTO getOrgInfoByEab001(String eab001) throws AppException {
/*  79 */     return (new OrgIntelligentSearchBS()).getOrgInfoByEab001(eab001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public OrgIntelligentSearchDTO getOrgInfoByAab030(String aab030) throws AppException {
/*  89 */     return (new OrgIntelligentSearchBS()).getOrgInfoByAab030(aab030);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public OrgIntelligentSearchDTO getOrgInfoByAae044(String aae044) throws AppException {
/*  99 */     return (new OrgIntelligentSearchBS()).getOrgInfoByAae044(aae044);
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
/* 111 */     for (int i = 0; i < str.length(); i++) {
/*     */       
/* 113 */       if (str.substring(i, i + 1).matches("[\\u4e00-\\u9fa5]+"))
/* 114 */         return true; 
/*     */     } 
/* 116 */     return false;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\organizationmgmt\common\OrgIntelligentSearchVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
