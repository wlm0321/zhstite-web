/*    */ package WEB.com.insigma.siis.local.business.yewuyingxiang;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.siis.local.business.yewuyingxiang.ImanBS;
/*    */ import com.insigma.siis.local.business.yewuyingxiang.ImanDTO;
/*    */ import com.insigma.siis.local.business.yewuyingxiang.ImanListDTO;
/*    */ import java.util.List;
/*    */ 
/*    */ public class ImanVS
/*    */   extends VSSupport {
/*    */   public ImanDTO getImanAcceptNo(String businessType) {
/* 14 */     return (new ImanBS()).getImanAcceptNo(businessType);
/*    */   }
/*    */ 
/*    */   
/*    */   public List<ImanListDTO> getImanList(Long opseno, String aaa121) throws AppException {
/* 19 */     return (new ImanBS()).getImanList(opseno, aaa121);
/*    */   }
/*    */   
/*    */   public void saveEa51(HBSession sess, Long aaz308, Long aaz002, String aaa121, Long ekc001, Long aac001) throws AppException {
/* 23 */     (new ImanBS()).saveEa51(sess, aaz308, aaz002, aaa121, ekc001, aac001);
/*    */   }
/*    */   
/*    */   public void saveEa50(HBSession sess, Long ekc001, String acceptno) throws AppException {
/* 27 */     (new ImanBS()).saveEa50(sess, ekc001, acceptno);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\yewuyingxiang\ImanVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
