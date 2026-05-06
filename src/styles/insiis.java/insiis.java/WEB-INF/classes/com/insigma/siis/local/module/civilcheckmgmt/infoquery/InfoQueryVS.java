/*    */ package WEB.com.insigma.siis.local.module.civilcheckmgmt.infoquery;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.civilmgmt.bs.CivilUtil;
/*    */ import com.insigma.siis.local.business.civilmgmt.bs.InterfaceQueryDTO;
/*    */ import com.insigma.siis.local.business.civilmgmt.bs.QueryInfoDTO;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class InfoQueryVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<QueryInfoDTO> queryInfo(InterfaceQueryDTO dto) throws AppException {
/* 19 */     CivilUtil cu = new CivilUtil();
/* 20 */     String flag = dto.getFlag();
/* 21 */     if (flag != null && flag.equals("1")) {
/* 22 */       cu.takeInterface(dto);
/*    */     }
/* 24 */     return cu.queryInfo(dto);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\civilcheckmgmt\infoquery\InfoQueryVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
