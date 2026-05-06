/*    */ package WEB.com.insigma.siis.local.business.civilcheckmgmt.queryinputinfo;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.siis.local.business.civilmgmt.bs.CivilUtil;
/*    */ import com.insigma.siis.local.business.civilmgmt.bs.HK25DTO;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class QueryCheckInfoBS
/*    */ {
/*    */   public List<HK25DTO> takeInfo(Long aac001) throws AppException {
/* 17 */     HK25DTO dto = new HK25DTO();
/* 18 */     dto.setFunctionid("'2e0968b5f07a3dd12571bb3238b414fb'");
/*    */ 
/*    */     
/* 21 */     String filter = " and a.aae011 in (select username from sysuser where userid in(" + (new CivilUtil()).filterArea() + ")) and not exists(select 1 from hk25 where hkc001=a.hkc001 and hkc313='1')  ";
/*    */     
/* 23 */     return (new CivilUtil()).takeHK20(dto, filter);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\civilcheckmgmt\queryinputinfo\QueryCheckInfoBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
