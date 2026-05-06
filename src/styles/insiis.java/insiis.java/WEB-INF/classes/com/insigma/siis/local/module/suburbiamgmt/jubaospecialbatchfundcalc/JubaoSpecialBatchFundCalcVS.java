/*    */ package WEB.com.insigma.siis.local.module.suburbiamgmt.jubaospecialbatchfundcalc;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.comm.query.PageQueryData;
/*    */ import com.insigma.siis.local.business.common.search.SearchDTO;
/*    */ import com.insigma.siis.local.business.suburbiamgmt.bs.JubaoBatchFundCalcBS;
/*    */ import com.insigma.siis.local.business.suburbiamgmt.bs.JubaoSpecialBatchFundCalcBS;
/*    */ import com.insigma.siis.local.module.suburbiamgmt.jubaobatchfundcalc.JubaoBatchFundCalcDTO;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class JubaoSpecialBatchFundCalcVS
/*    */   extends VSSupport
/*    */ {
/*    */   public PageQueryData searchPersonInfo(Long aaz001, String eab009, int start, int limit) throws AppException {
/* 24 */     Boolean flag = Boolean.valueOf(true);
/* 25 */     StringBuffer sb = new StringBuffer();
/* 26 */     sb.append("select ac01.aac001,ac01.eac001,ac01.aae135,ac01.aac003,ac01.aac004,ac01.aac006,ac02.aac033,ac20.aaz001,ab01.aab001,ae10.aab004,ac01.eac068,ac20.aac013,ac20.aaz157,ac20.aic020,ac20.aaz289,ac02.aaz159 from Ac01 ac01,Ac02 ac02,Ac20 ac20,Ab01 ab01,Ae10 ae10 where ac02.aaz159=ac20.aaz159 and ac20.aae140='12'");
/*    */     
/* 28 */     sb.append(" and ac01.eac068 in ('9','12','13') ");
/* 29 */     sb.append(" and ac02.aac001=ac01.aac001 and ac02.eac070='0' and ac20.aac031='1' and ac20.aaz001=ab01.aaz001 and ab01.aaz001=ae10.aaz001");
/* 30 */     sb.append(" and not exists (select 1 from Ac43 ac43 where ac43.aac001=ac20.aac001 and ac43.aae140='12' and substr(ac43.aae003,0,4)>=to_char(sysdate,'yyyy') ) ");
/* 31 */     if (aaz001 != null && aaz001.longValue() != 0L) {
/* 32 */       sb.append(" and ac20.aaz001=" + aaz001);
/* 33 */       flag = Boolean.valueOf(false);
/*    */     } 
/* 35 */     if (eab009 != null && !eab009.equals("")) {
/* 36 */       sb.append(" and ab01.eab009=" + eab009);
/* 37 */       flag = Boolean.valueOf(false);
/*    */     } 
/* 39 */     if (flag.booleanValue()) {
/* 40 */       throw new AppException("鏈€夋嫨鏌ヨ鏉′欢锛屼笉鍏佽杩涜鏃犳潯浠舵煡璇紒");
/*    */     }
/* 42 */     sb.append(" order by ac01.aac006 asc");
/* 43 */     SearchDTO searchDTO = new SearchDTO();
/* 44 */     searchDTO.setSearchText(sb.toString());
/* 45 */     searchDTO.setStart(start);
/* 46 */     searchDTO.setLimit(limit);
/* 47 */     PageQueryData data = (new JubaoBatchFundCalcBS()).searchPersonInfo(searchDTO);
/* 48 */     return data;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(JubaoBatchFundCalcDTO dto) throws AppException {
/* 54 */     JubaoSpecialBatchFundCalcBS bs = new JubaoSpecialBatchFundCalcBS();
/* 55 */     bs.save(dto.getEab009(), dto.getAaz001());
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\suburbiamgmt\jubaospecialbatchfundcalc\JubaoSpecialBatchFundCalcVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
