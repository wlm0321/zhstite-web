/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.medsubmaintain;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalmaintainmgmt.bs.MedSubMaintainBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalmaintainmgmt.bs.MedSubMaintainDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalmaintainmgmt.bs.MedSubMaintainQueryDTO;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class MedSubMaintainVS
/*    */   extends VSSupport
/*    */ {
/*    */   public MedSubMaintainDTO medSubQuery1(MedSubMaintainQueryDTO msmqDTO) throws AppException {
/* 17 */     return (new MedSubMaintainBS()).medSubQuery1(msmqDTO);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public MedSubMaintainDTO medSubQuery2(MedSubMaintainQueryDTO msmqDTO) throws AppException {
/* 26 */     return (new MedSubMaintainBS()).medSubQuery2(msmqDTO);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public MedSubMaintainDTO medSubQuery3(MedSubMaintainQueryDTO msmqDTO) throws AppException {
/* 35 */     return (new MedSubMaintainBS()).medSubQuery3(msmqDTO);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(MedSubMaintainDTO msmDTO) throws AppException {
/* 43 */     MedSubMaintainBS msmBS = new MedSubMaintainBS();
/* 44 */     msmBS.save(msmDTO);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\medsubmaintain\MedSubMaintainVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
