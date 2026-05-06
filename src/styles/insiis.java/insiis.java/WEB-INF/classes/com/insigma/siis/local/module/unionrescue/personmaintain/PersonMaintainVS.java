/*    */ package WEB.com.insigma.siis.local.module.unionrescue.personmaintain;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.unionrescue.bs.PersonMaintainBS;
/*    */ import com.insigma.siis.local.module.unionrescue.personmaintain.PersonMaintainDTO;
/*    */ 
/*    */ public class PersonMaintainVS extends VSSupport {
/*    */   public void doSave(PersonMaintainDTO dto) throws AppException {
/* 10 */     PersonMaintainBS eimbs = new PersonMaintainBS();
/* 11 */     if (dto.getFlag().equals("1")) {
/* 12 */       eimbs.goBack(dto);
/* 13 */     } else if (dto.getFlag().equals("2")) {
/* 14 */       eimbs.doSave(dto);
/*    */     } else {
/* 16 */       eimbs.doUpdate(dto);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\modul\\unionrescue\personmaintain\PersonMaintainVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
