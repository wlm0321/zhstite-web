/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.takemedicneabroadrecord;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*    */ import com.insigma.siis.local.business.common.bs.MedicalSearchBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.CheckRegDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.TakemedicneabroadrecordBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.TakemedicneabroadrecordDTO;
/*    */ import com.insigma.siis.local.module.task.taskzw20.TaskZw20VS;
/*    */ import com.lbs.leaf.cp.util.SysUtil;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class TakemedicneabroadrecordVS
/*    */   extends VSSupport
/*    */ {
/*    */   private Long aaz002;
/*    */   private Long aaz308;
/* 23 */   TakemedicneabroadrecordBS bs = new TakemedicneabroadrecordBS();
/*    */   public void doSave(TakemedicneabroadrecordDTO tmrdto) throws AppException {
/* 25 */     String flag = tmrdto.getFlag();
/* 26 */     if (flag.equals("2")) {
/* 27 */       BusinessLogDTO logDto = new BusinessLogDTO();
/*    */       
/* 29 */       logDto.setAaa121("K10085");
/*    */       try {
/* 31 */         this.aaz002 = BusinessLogBS.initializeBusLog("K10085", "2");
/* 32 */         this.aaz308 = BusinessLogBS.initializeBusEvent(this.aaz002, "KC41");
/* 33 */       } catch (Exception e) {
/* 34 */         throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*    */       } 
/* 36 */       tmrdto.setAaz002(this.aaz002);
/* 37 */       tmrdto.setAaz308(this.aaz308);
/*    */       
/* 39 */       this.bs.doSave(tmrdto);
/*    */       
/* 41 */       updateTelInfo(tmrdto.getAac001(), tmrdto.getEac101(), tmrdto.getAae0142());
/*    */ 
/*    */       
/* 44 */       if (tmrdto.getProjid() != null && !"".equals(tmrdto.getProjid())) {
/* 45 */         (new TaskZw20VS()).Bjzw8008(SysUtil.getCacheCurrentUser().getUser().getUsername(), tmrdto.getProjid(), "10");
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */       
/*    */       }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/*    */     }
/* 76 */     else if (flag.equals("1")) {
/* 77 */       this.bs.update(tmrdto);
/*    */     } else {
/* 79 */       this.bs.deleteinfo(tmrdto);
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public TakemedicneabroadrecordDTO query(CheckRegDTO chrDTO) throws AppException {
/* 86 */     return this.bs.query(chrDTO);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void updateTelInfo(Long aac001, String eac101, String aae014) throws AppException {
/* 97 */     MedicalSearchBS bs = new MedicalSearchBS();
/* 98 */     bs.updateTelInfo(aac001, eac101, aae014);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\takemedicneabroadrecord\TakemedicneabroadrecordVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
