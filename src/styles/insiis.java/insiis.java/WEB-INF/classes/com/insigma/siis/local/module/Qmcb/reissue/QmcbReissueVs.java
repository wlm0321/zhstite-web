/*    */ package WEB.com.insigma.siis.local.module.Qmcb.reissue;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.QMCBLX.bs.QmcbInfoBackDTO;
/*    */ import com.insigma.siis.local.business.common.entity.Ac01;
/*    */ import com.insigma.siis.local.business.qmcbInfoSelect.bs.QmcbReissueBS;
/*    */ import java.util.List;
/*    */ 
/*    */ public class QmcbReissueVs
/*    */   extends VSSupport {
/*    */   public QmcbInfoBackDTO reissue(String eaj001, Long aac001, String kind) throws AppException {
/* 15 */     return (new QmcbReissueBS()).reissue(eaj001, aac001, kind);
/*    */   }
/*    */   public Ac01 getInfo2(Long aac001) throws AppException {
/* 18 */     HBSession sess = HBUtil.getHBSession();
/* 19 */     List<Ac01> li_ac01 = sess.createQuery("from Ac01 where aac001=" + aac001).list();
/* 20 */     if (li_ac01.size() <= 0) throw new AppException("绯荤粺浜哄憳ID閿欒鎴栫郴缁熸病鏈夎浜哄憳"); 
/* 21 */     return li_ac01.get(0);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\Qmcb\reissue\QmcbReissueVs.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
