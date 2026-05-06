/*    */ package WEB.com.insigma.siis.local.module.landlessmgmt.landlesspersonquery;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.comm.query.PageQueryData;
/*    */ import com.insigma.siis.local.business.common.search.SearchDTO;
/*    */ import com.insigma.siis.local.business.landlessmgmt.bs.LandlessInsureRegBS;
/*    */ 
/*    */ public class LandlessPersonQueryVS extends VSSupport {
/*    */   public PageQueryData searchPersonInfo(Long aaz001, String ryzt, String aae140, String check, int start, int limit) throws AppException {
/* 11 */     StringBuffer sb = new StringBuffer();
/* 12 */     sb.append("select ac01.aac001,ac01.eac001,ac01.aae135,ac01.aac003,ac01.aac004,ac01.aac006,ac02.aac033,ae10.aab004,ac20.aaz289");
/* 13 */     if (ryzt.equals("4") || ryzt.equals("5") || ryzt.equals("6")) {
/* 14 */       sb.append(",ac60.aae010 ");
/*    */     }
/* 16 */     sb.append(" from Ac01 ac01, Ac02 ac02, Ac20 ac20, Ae10 ae10");
/* 17 */     if (ryzt.equals("4") || ryzt.equals("5") || ryzt.equals("6")) {
/* 18 */       sb.append(", Ac60 ac60");
/*    */     }
/* 20 */     if (ryzt.equals("1")) {
/* 21 */       sb.append(", Ac43 ac43");
/*    */     }
/* 23 */     sb.append(" where ac01.aac001=ac02.aac001 and ac02.aaz159=ac20.aaz159 and ac02.aae140=ac20.aae140 and ae10.aaz001=ac20.aaz001 ");
/* 24 */     if (aaz001 != null) {
/* 25 */       sb.append(" and ac20.aaz001=");
/* 26 */       sb.append(aaz001);
/*    */     } 
/* 28 */     if (ryzt.equals("1")) {
/* 29 */       sb.append(" and ac02.aac008='1' and ac02.eac070='0' and ac20.aae140=ac43.aae140 and ac20.aac001=ac43.aac001 and ac20.aaz001=ac43.aaz001 and ac43.aae078='0'");
/*    */     
/*    */     }
/* 32 */     else if (ryzt.equals("2")) {
/* 33 */       sb.append(" and ac02.aac008='1' and ac02.eac070='0'");
/*    */     }
/* 35 */     else if (ryzt.equals("3")) {
/* 36 */       sb.append(" and ac02.aac008='4' and ac02.eac070='0'");
/*    */     }
/* 38 */     else if (ryzt.equals("4")) {
/* 39 */       sb.append(" and ac02.aac008='1' and ac02.eac070='2' and ac60.aae116='0' and ac60.eae003=ac02.aae140 and ac60.aac001=ac20.aac001");
/*    */     
/*    */     }
/* 42 */     else if (ryzt.equals("5")) {
/* 43 */       sb.append(" and ac02.aac008='1' and ac02.eac070='2' and ac60.aae116='1' and ac60.eae003=ac02.aae140 and ac60.aac001=ac20.aac001");
/*    */     
/*    */     }
/* 46 */     else if (ryzt.equals("6")) {
/* 47 */       sb.append(" and ac02.aac008='4' and ac02.eac070='2' and ac60.aae116='2' and ac60.eae003=ac02.aae140 and ac60.aac001=ac20.aac001");
/*    */     
/*    */     }
/* 50 */     else if (!ryzt.equals("7")) {
/*    */ 
/*    */       
/* 53 */       if (ryzt.equals("8"))
/* 54 */         sb.append(" and ac20.aae140='15' and ac20.aaz289=1201"); 
/*    */     } 
/* 56 */     sb.append(" and ac02.aae140='");
/* 57 */     sb.append(aae140);
/* 58 */     sb.append("'");
/*    */     
/* 60 */     if (check.equals("1") && ryzt.equals("4")) {
/* 61 */       sb.append(" and (ac60.aae010='0' or ac60.aae010 is null)");
/*    */     }
/*    */     
/* 64 */     SearchDTO searchDTO = new SearchDTO();
/* 65 */     searchDTO.setSearchText(sb.toString());
/* 66 */     searchDTO.setStart(start);
/* 67 */     searchDTO.setLimit(limit);
/* 68 */     PageQueryData data = (new LandlessInsureRegBS()).searchPersonInfo(searchDTO);
/* 69 */     return data;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\landlessmgmt\landlesspersonquery\LandlessPersonQueryVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
