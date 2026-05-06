/*     */ package WEB.com.insigma.siis.local.module.landtransmgmt.landtransorgquery;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.comm.query.PageQueryData;
/*     */ import com.insigma.siis.local.business.common.search.SearchDTO;
/*     */ import com.insigma.siis.local.business.landlessmgmt.bs.LandlessInsureRegBS;
/*     */ import com.insigma.siis.local.business.landlessmgmt.bs.LandlessOrgQueryBS;
/*     */ import com.insigma.siis.local.business.landlessmgmt.bs.OrgInfoDTO;
/*     */ import com.insigma.siis.local.business.landtransmgmt.bs.LandtransOrgInfoAlterBS;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class LandtransOrgQueryVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<KeyAndValueDTO<Long, String>> getOrg(String eab009) throws AppException {
/*  24 */     List<KeyAndValueDTO<Long, String>> list = (new LandtransOrgInfoAlterBS()).getOrglist(eab009);
/*  25 */     if (list.size() <= 0) {
/*  26 */       return null;
/*     */     }
/*  28 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public OrgInfoDTO getOrgBasic(Long aaz001) throws AppException {
/*  38 */     return (new LandlessOrgQueryBS()).getOrgBasic(aaz001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public OrgInfoDTO getNum(Long aaz001, String aae140) throws AppException {
/*  49 */     return (new LandlessOrgQueryBS()).getNum(aaz001, aae140);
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
/*     */   public PageQueryData searchInsInfo(Long aaz001, String aae140, int start, int limit) throws AppException {
/*  62 */     StringBuffer sb = new StringBuffer();
/*  63 */     sb.append("select ac01.aac001,ac01.eac001,ac01.aae135,ac01.aac003,ac01.aac004,ac01.aac006,ac02.aae041,ac20.aaz289 from Ac01 ac01, Ac02 ac02, Ac20 ac20 where ac01.aac001=ac02.aac001 and ac02.aaz159=ac20.aaz159 and ac02.aae140=ac20.aae140 and ac02.aac008='1' and ac02.eac070='0' and ac02.aae140='");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  69 */     sb.append(aae140);
/*  70 */     sb.append("' and ac20.aaz001=");
/*  71 */     sb.append(aaz001);
/*  72 */     sb.append(" order by ac02.aaz308");
/*  73 */     SearchDTO searchDTO = new SearchDTO();
/*  74 */     searchDTO.setSearchText(sb.toString());
/*  75 */     searchDTO.setStart(start);
/*  76 */     searchDTO.setLimit(limit);
/*  77 */     PageQueryData data = (new LandlessInsureRegBS()).searchPersonInfo(searchDTO);
/*  78 */     return data;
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
/*     */   public PageQueryData searchRetireInfo(Long aaz001, String aae140, int start, int limit) throws AppException {
/*  91 */     StringBuffer sb = new StringBuffer();
/*  92 */     sb.append("select ac01.aac001,ac01.eac001,ac01.aae135,ac01.aac003,ac01.aac004,ac01.aac006,ac02.aae041,ac20.aaz289,ac60.eae007,ac60.aae008,ac60.aae010 from Ac01 ac01, Ac02 ac02, Ac20 ac20, Ac60 ac60 where ac01.aac001=ac02.aac001 and ac02.aaz159=ac20.aaz159 and ac02.aae140=ac20.aae140 and ac02.aac008='1' and ac02.eac070='2' and ac02.aae140=ac60.eae003 and ac20.aaz001=ac60.aaz001 and ac02.aac001=ac60.aac001 and ac60.aae116='0' and ac60.eae003='");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  99 */     sb.append(aae140);
/* 100 */     sb.append("' and ac60.aaz001=");
/* 101 */     sb.append(aaz001);
/* 102 */     sb.append(" order by ac02.aaz308");
/* 103 */     SearchDTO searchDTO = new SearchDTO();
/* 104 */     searchDTO.setSearchText(sb.toString());
/* 105 */     searchDTO.setStart(start);
/* 106 */     searchDTO.setLimit(limit);
/* 107 */     PageQueryData data = (new LandlessInsureRegBS()).searchPersonInfo(searchDTO);
/* 108 */     return data;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\landtransmgmt\landtransorgquery\LandtransOrgQueryVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
