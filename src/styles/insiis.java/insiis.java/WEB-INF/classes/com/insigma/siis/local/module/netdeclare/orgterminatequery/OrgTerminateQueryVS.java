/*    */ package WEB.com.insigma.siis.local.module.netdeclare.orgterminatequery;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.comm.query.PageQueryData;
/*    */ import com.insigma.siis.local.business.common.search.SearchDTO;
/*    */ import com.insigma.siis.local.business.netdeclare.bs.NetDeclareQueryBS;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class OrgTerminateQueryVS
/*    */   extends VSSupport
/*    */ {
/*    */   public PageQueryData getOrgTerminateInfo(String jsrq, String aae036, String flag, int start, int limit) throws AppException {
/* 28 */     SearchDTO searchDTO = new SearchDTO();
/* 29 */     searchDTO.setStart(start);
/* 30 */     searchDTO.setLimit(limit);
/* 31 */     return (new NetDeclareQueryBS()).getOrgTerminateInfo(searchDTO, jsrq, aae036, flag);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\netdeclare\orgterminatequery\OrgTerminateQueryVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
