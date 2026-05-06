/*    */ package WEB.com.insigma.siis.local.module.unemploymentmgmt.benefitpayback;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.print.PrintManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.unemployment.bs.ArchivesQueryEventBS;
/*    */ import com.insigma.siis.local.business.unemployment.bs.BenefitPayBackBS;
/*    */ import com.insigma.siis.local.business.unemployment.bs.BenefitPayBackDTO;
/*    */ import com.insigma.siis.local.util.DateUtil;
/*    */ import com.insigma.siis.local.util.SysCal;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class BenefitPayBackVS
/*    */   extends VSSupport
/*    */ {
/*    */   public Long retriveAac001(String ejc001) throws AppException {
/* 23 */     return (new ArchivesQueryEventBS()).retriveAac001(ejc001);
/*    */   }
/*    */   
/*    */   public BenefitPayBackDTO findperson(Long aac001) throws AppException {
/* 27 */     return (new BenefitPayBackBS()).findperson(aac001);
/*    */   }
/*    */   
/*    */   public Long save(BenefitPayBackDTO dto) throws AppException {
/* 31 */     String aaa121 = "J10021";
/* 32 */     String bus_Type = "2";
/* 33 */     Long aaz002 = BusinessLogBS.initializeBusLog(aaa121, bus_Type);
/* 34 */     dto.setAaz002(aaz002);
/* 35 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "JC12");
/* 36 */     dto.setAaz308(aaz308);
/* 37 */     SysCal syscal = new SysCal();
/* 38 */     dto.setAae002(new Long(DateUtil.getYM(syscal.getSysdate()).intValue()));
/*    */     
/* 40 */     BenefitPayBackBS bs = new BenefitPayBackBS();
/*    */     
/* 42 */     bs.setDto(dto);
/* 43 */     bs.save();
/* 44 */     PrintManager.addBillPrint("JX02010097", "", "YWRZID " + aaz002, true, 1);
/* 45 */     return aaz002;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\modul\\unemploymentmgmt\benefitpayback\BenefitPayBackVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
