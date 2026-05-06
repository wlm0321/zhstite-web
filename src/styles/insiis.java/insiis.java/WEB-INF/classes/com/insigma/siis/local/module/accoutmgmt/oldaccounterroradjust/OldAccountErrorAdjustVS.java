/*    */ package WEB.com.insigma.siis.local.module.accoutmgmt.oldaccounterroradjust;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.accountmanage.entity.Ic02;
/*    */ import com.insigma.siis.local.business.transfer.util.DateFactory;
/*    */ import com.insigma.siis.local.module.accoutmgmt.oldaccounterroradjust.OldAccountErrorAdjustDTO;
/*    */ import com.insigma.siis.local.module.accoutmgmt.oldaccounterroradjust.OldAccountErrorAdjustForm;
/*    */ import java.util.List;
/*    */ 
/*    */ public class OldAccountErrorAdjustVS extends VSSupport {
/*    */   public void save(OldAccountErrorAdjustForm form) {
/* 13 */     HBSession sess = HBUtil.getHBSession();
/* 14 */     List<OldAccountErrorAdjustDTO> lidto = DateFactory.JsonOne(OldAccountErrorAdjustDTO.class, form.getSaveData(), null);
/* 15 */     for (int i = 0; i < lidto.size(); i++) {
/* 16 */       List<Ic02> li_ic02 = sess.createQuery("from Ic02 where aaz117=" + ((OldAccountErrorAdjustDTO)lidto.get(i)).getAaz117()).list();
/* 17 */       for (int j = 0; j < li_ic02.size(); j++) {
/* 18 */         ((Ic02)li_ic02.get(j)).setEac040(((OldAccountErrorAdjustDTO)lidto.get(i)).getEac040());
/* 19 */         sess.update(li_ic02.get(j));
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\accoutmgmt\oldaccounterroradjust\OldAccountErrorAdjustVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
