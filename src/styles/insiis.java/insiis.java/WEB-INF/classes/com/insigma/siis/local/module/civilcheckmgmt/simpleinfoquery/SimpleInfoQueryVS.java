/*    */ package WEB.com.insigma.siis.local.module.civilcheckmgmt.simpleinfoquery;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.civilcheckmgmt.queryinputinfo.QueryCheckInfoBS;
/*    */ import com.insigma.siis.local.business.civilmgmt.bs.CivilUtil;
/*    */ import com.insigma.siis.local.business.civilmgmt.bs.HK25DTO;
/*    */ import com.insigma.siis.local.business.civilmgmt.bs.InterfaceQueryDTO;
/*    */ import com.insigma.siis.local.business.civilmgmt.bs.QueryInfoDTO;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class SimpleInfoQueryVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<QueryInfoDTO> queryInfo(InterfaceQueryDTO dto) throws AppException {
/* 22 */     CivilUtil cu = new CivilUtil();
/* 23 */     String flag = dto.getFlag();
/* 24 */     if (flag != null && flag.equals("1")) {
/* 25 */       cu.takeInterface(dto);
/*    */     }
/* 27 */     return cu.queryInfo(dto);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public List<HK25DTO> takeHK25(Long aac001) throws AppException {
/* 37 */     return (new QueryCheckInfoBS()).takeInfo(aac001);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\civilcheckmgmt\simpleinfoquery\SimpleInfoQueryVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
