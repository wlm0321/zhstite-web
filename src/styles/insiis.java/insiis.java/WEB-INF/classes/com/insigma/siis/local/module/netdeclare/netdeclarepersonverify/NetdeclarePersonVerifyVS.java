/*    */ package WEB.com.insigma.siis.local.module.netdeclare.netdeclarepersonverify;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*    */ import com.insigma.siis.local.business.netdeclare.bs.NetdeclarePersonVerifyBS;
/*    */ import com.insigma.siis.local.business.netdeclare.bs.NetdeclarePersonVerifyDTO;
/*    */ import java.util.List;
/*    */ 
/*    */ public class NetdeclarePersonVerifyVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List getApplyInfo(String type) throws AppException {
/* 15 */     NetdeclarePersonVerifyBS bs = new NetdeclarePersonVerifyBS();
/* 16 */     return bs.getApplyInfo(type);
/*    */   }
/*    */   
/*    */   public List<NetdeclarePersonVerifyDTO> checkMSG(String data) throws AppException {
/* 20 */     NetdeclarePersonVerifyBS bs = new NetdeclarePersonVerifyBS();
/* 21 */     return bs.checkMSG(data);
/*    */   }
/*    */   public void save(NetdeclarePersonVerifyDTO dto) throws AppException {
/* 24 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 25 */     logDto.setAaa121("A40008");
/* 26 */     Long aaz002 = null;
/*    */     try {
/* 28 */       aaz002 = BusinessLogBS.initializeBusLog("A40008", "1");
/* 29 */     } catch (Exception e) {
/* 30 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*    */     } 
/*    */     
/* 33 */     NetdeclarePersonVerifyBS bs = new NetdeclarePersonVerifyBS();
/* 34 */     bs.save(dto);
/*    */   }
/*    */   
/*    */   public void saveFail(NetdeclarePersonVerifyDTO dto) throws AppException {
/* 38 */     NetdeclarePersonVerifyBS bs = new NetdeclarePersonVerifyBS();
/* 39 */     bs.save(dto);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\netdeclare\netdeclarepersonverify\NetdeclarePersonVerifyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
