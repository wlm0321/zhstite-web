/*    */ package WEB.com.insigma.siis.local.module.netdeclare.netdeclarequery;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.comm.query.PageQueryData;
/*    */ import com.insigma.siis.local.business.common.search.SearchDTO;
/*    */ import com.insigma.siis.local.business.netdeclare.bs.NetDeclareDTO;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ public class NetDeclareQueryVS
/*    */   extends VSSupport
/*    */ {
/*    */   public PageQueryData getNetDeclareVerifyInfo(int start, int limit, String aaa121, String aae002beg, String aae002end, String orgInfo, String aac003, String aae135) throws AppException {
/* 32 */     NetDeclareQueryBS bs = new NetDeclareQueryBS();
/* 33 */     SearchDTO searchDTO = new SearchDTO();
/* 34 */     searchDTO.setStart(start);
/* 35 */     searchDTO.setLimit(limit);
/* 36 */     return bs.getNetDeclareVerifyInfo(searchDTO, aaa121, aae002beg, aae002end, orgInfo, aac003, aae135);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public NetDeclareDTO getNetDeclareVerifyAuditPerson() throws AppException {
/* 45 */     return (new NetDeclareQueryBS()).getNetDeclareVerifyAuditPerson();
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\netdeclare\netdeclarequery\NetDeclareQueryVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
