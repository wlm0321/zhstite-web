/*    */ package WEB.com.insigma.siis.local.module.landlessmgmt.paperprint;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.comm.query.PageQueryData;
/*    */ import com.insigma.siis.local.business.common.search.SearchDTO;
/*    */ import com.insigma.siis.local.business.landlessmgmt.bs.LandlessInsureRegBS;
/*    */ 
/*    */ public class PaperPrintVS extends VSSupport {
/*    */   public PageQueryData searchPersonInfo(Long aaz001, Long aac001, String aae140, int start, int limit) throws AppException {
/* 11 */     StringBuffer sb = new StringBuffer();
/* 12 */     sb.append("select ac01.aac001,ac01.eac001,ac01.aae135,ac01.aac003,ac01.aac004,ac01.aac006,ac02.aae041,ac20.aaz289 from Ac01 ac01,Ac02 ac02,Ac20 ac20");
/*    */     
/* 14 */     sb.append(" where ac02.aaz159=ac20.aaz159 and ac02.aac001=ac01.aac001 and ac02.eac070='0'");
/* 15 */     if (aae140 != null && !aae140.equals("")) {
/* 16 */       sb.append(" and ac20.aae140=");
/* 17 */       sb.append(aae140);
/*    */     } else {
/*    */       
/* 20 */       sb.append(" and ac20.aae140 in ('12','13','15')");
/*    */     } 
/* 22 */     if (aaz001 != null && aaz001.longValue() != 0L) {
/* 23 */       sb.append(" and ac20.aaz001=");
/* 24 */       sb.append(aaz001);
/*    */     } 
/* 26 */     if (aac001 != null && aac001.longValue() != 0L) {
/* 27 */       sb.append(" and ac02.aac001=");
/* 28 */       sb.append(aac001);
/*    */     } 
/* 30 */     sb.append(" order by ac02.aaz308");
/*    */     
/* 32 */     SearchDTO searchDTO = new SearchDTO();
/* 33 */     searchDTO.setSearchText(sb.toString());
/* 34 */     searchDTO.setStart(start);
/* 35 */     searchDTO.setLimit(limit);
/* 36 */     PageQueryData data = (new LandlessInsureRegBS()).searchPersonInfo(searchDTO);
/* 37 */     return data;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\landlessmgmt\paperprint\PaperPrintVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
