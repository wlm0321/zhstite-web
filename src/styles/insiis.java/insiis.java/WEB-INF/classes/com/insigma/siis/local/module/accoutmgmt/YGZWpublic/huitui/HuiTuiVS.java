/*    */ package WEB.com.insigma.siis.local.module.accoutmgmt.YGZWpublic.huitui;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.ygzwutil.bs.YgJfjlUtil;
/*    */ import com.insigma.siis.local.business.ygzwutil.bs.YgzwUtil;
/*    */ 
/*    */ public class HuiTuiVS extends VSSupport {
/*    */   public String huitui(Long opseno) throws AppException {
/* 10 */     YgzwUtil bs = new YgzwUtil();
/* 11 */     bs.TongyBack(opseno);
/* 12 */     return null;
/*    */   }
/*    */   
/*    */   public String huituijf(Long opseno) throws AppException {
/* 16 */     YgJfjlUtil bs = new YgJfjlUtil();
/* 17 */     bs.TongyBackJf(opseno);
/* 18 */     return null;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\accoutmgmt\YGZWpublic\huitui\HuiTuiVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
