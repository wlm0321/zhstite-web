/*    */ package WEB.com.insigma.siis.local.module.netdeclare.netOneTimeMedicalSubsidies;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*    */ import com.insigma.siis.local.business.netdeclare.bs.NetOneTimeMedicalSubsidiesBS;
/*    */ import com.insigma.siis.local.module.netdeclare.netOneTimeMedicalSubsidies.NetOneTimeMedicalSubsidiesForm;
/*    */ import com.insigma.siis.local.module.netdeclare.netOneTimeMedicalSubsidies.Net_ac51DTO;
/*    */ import java.util.List;
/*    */ 
/*    */ public class NetOneTimeMedicalSubsidiesVS extends VSSupport {
/*    */   public List<Net_ac51DTO> getNET_AC51(String begindate, String enddate, String aae135, String eac001, String aaz001) throws Exception {
/* 15 */     return (new NetOneTimeMedicalSubsidiesBS()).getNET_AC51(begindate, enddate, aae135, eac001, aaz001);
/*    */   }
/*    */   public String save(NetOneTimeMedicalSubsidiesForm form) throws AppException {
/* 18 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 19 */     logDto.setAaa121("A10068");
/* 20 */     Long aaz002 = null;
/*    */     try {
/* 22 */       aaz002 = BusinessLogBS.initializeBusLog("A10068", "1");
/* 23 */     } catch (Exception e) {
/* 24 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*    */     } 
/* 26 */     form.setAaz002(aaz002);
/* 27 */     String cae001 = (new NetOneTimeMedicalSubsidiesBS()).save(form);
/* 28 */     AuditManager.addAudit(aaz002);
/* 29 */     return cae001;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\netdeclare\netOneTimeMedicalSubsidies\NetOneTimeMedicalSubsidiesVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
