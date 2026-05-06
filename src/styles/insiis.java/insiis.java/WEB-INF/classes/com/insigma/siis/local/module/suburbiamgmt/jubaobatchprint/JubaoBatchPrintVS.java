/*    */ package WEB.com.insigma.siis.local.module.suburbiamgmt.jubaobatchprint;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.comm.query.PageQueryData;
/*    */ import com.insigma.siis.local.business.common.search.SearchDTO;
/*    */ import com.insigma.siis.local.business.suburbiamgmt.bs.JubaoBatchFundCalcBS;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class JubaoBatchPrintVS
/*    */   extends VSSupport
/*    */ {
/*    */   public PageQueryData searchPersonInfo(Long aac001, Long aaz001, String eab009, int start, int limit) throws AppException {
/* 19 */     Boolean flag = Boolean.valueOf(true);
/* 20 */     StringBuffer sb = new StringBuffer();
/* 21 */     sb.append("select adf2.eac001,adf2.aac003,adf2.aae135,adf2.ezd003,adf2.ezd005,adf2.ezd404 from adf2 adf2,ac01 ac01,adf3 adf3,ad10 ad10 where adf2.ezd404 like 'TNO%' and adf2.ezd007 = '0' and adf2.aac001=ac01.aac001 and adf2.ezd001=adf3.ezd001 and adf3.ead001=ad10.ead001 and ad10.aaa121 in('T20090','T20091')");
/*    */     
/* 23 */     if (aac001 != null && aac001.longValue() != 0L) {
/* 24 */       sb.append(" and adf2.aac001=" + aac001);
/* 25 */       flag = Boolean.valueOf(false);
/*    */     } 
/* 27 */     if (aaz001 != null && aaz001.longValue() != 0L) {
/* 28 */       sb.append(" and adf2.aaz001=" + aaz001);
/* 29 */       flag = Boolean.valueOf(false);
/*    */     } 
/* 31 */     if (eab009 != null && !eab009.equals("")) {
/* 32 */       sb.append(" and adf2.eaz100='" + eab009 + "'");
/*    */       
/* 34 */       flag = Boolean.valueOf(false);
/*    */     } 
/*    */     
/* 37 */     if (flag.booleanValue()) {
/* 38 */       throw new AppException("鏈€夋嫨鏌ヨ鏉′欢锛屼笉鍏佽杩涜鏃犳潯浠舵煡璇紒");
/*    */     }
/* 40 */     sb.append(" order by ac01.aac006 asc");
/* 41 */     SearchDTO searchDTO = new SearchDTO();
/*    */     
/* 43 */     searchDTO.setSearchText(sb.toString());
/* 44 */     searchDTO.setStart(start);
/* 45 */     searchDTO.setLimit(limit);
/* 46 */     PageQueryData data = (new JubaoBatchFundCalcBS()).searchPersonInfo(searchDTO);
/* 47 */     return data;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\suburbiamgmt\jubaobatchprint\JubaoBatchPrintVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
