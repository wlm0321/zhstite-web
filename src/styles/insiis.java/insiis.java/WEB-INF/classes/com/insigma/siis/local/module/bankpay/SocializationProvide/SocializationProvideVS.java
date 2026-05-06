/*    */ package WEB.com.insigma.siis.local.module.bankpay.SocializationProvide;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.comm.query.PageQueryData;
/*    */ import com.insigma.siis.local.business.bankpay.SocializationProvide.SocializationProvideBS;
/*    */ import com.insigma.siis.local.business.common.search.SearchDTO;
/*    */ import com.insigma.siis.local.module.bankpay.SocializationProvide.BankInfoDto;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class SocializationProvideVS
/*    */   extends VSSupport
/*    */ {
/*    */   public Long sendbank(String aae008, Long aae002) throws AppException {
/* 16 */     SocializationProvideBS bs = new SocializationProvideBS();
/* 17 */     return bs.send1101(aae008, aae002);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public PageQueryData getBankInfo(int start, int limit, String aae008, String aae002) throws AppException {
/* 27 */     SearchDTO searchDTO = new SearchDTO();
/* 28 */     searchDTO.setStart(start);
/* 29 */     searchDTO.setLimit(limit);
/* 30 */     SocializationProvideBS bs = new SocializationProvideBS();
/* 31 */     return bs.getBankInfo(searchDTO, aae008, aae002);
/*    */   }
/*    */ 
/*    */   
/*    */   public BankInfoDto getBankInfoSum(String aae008, String aae002) throws AppException {
/* 36 */     SocializationProvideBS bs = new SocializationProvideBS();
/* 37 */     return bs.getBankInfoSum(aae008, aae002);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\bankpay\SocializationProvide\SocializationProvideVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
