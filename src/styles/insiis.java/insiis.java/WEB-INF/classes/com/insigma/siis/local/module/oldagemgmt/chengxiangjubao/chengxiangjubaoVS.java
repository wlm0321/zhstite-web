/*    */ package WEB.com.insigma.siis.local.module.oldagemgmt.chengxiangjubao;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.entity.Aa02;
/*    */ import com.insigma.siis.local.business.oldage.bs.ChengxiangjubaoBS;
/*    */ import com.insigma.siis.local.module.oldagemgmt.chengxiangjubao.Icn8DTO;
/*    */ import com.insigma.siis.local.module.oldagemgmt.chengxiangjubao.chengxiangjubaoDTO;
/*    */ import java.util.List;
/*    */ 
/*    */ public class chengxiangjubaoVS
/*    */   extends VSSupport {
/*    */   public List<Aa02> getAa02(String aaa042) throws AppException {
/* 16 */     ChengxiangjubaoBS cxjb = new ChengxiangjubaoBS();
/* 17 */     return cxjb.getAa02(aaa042);
/*    */   }
/*    */   
/*    */   public List<Ac02> getac02(Long aac001) throws AppException {
/* 21 */     ChengxiangjubaoBS cxjb = new ChengxiangjubaoBS();
/* 22 */     return cxjb.getAc02(aac001);
/*    */   }
/*    */   
/*    */   public List<Icn8DTO> geticn8(Long aac001) throws AppException {
/* 26 */     ChengxiangjubaoBS cxjb = new ChengxiangjubaoBS();
/* 27 */     return cxjb.geticn8(aac001);
/*    */   }
/*    */   
/*    */   public int icn8info(Long aac001, String enc001) throws AppException {
/* 31 */     ChengxiangjubaoBS cxjb = new ChengxiangjubaoBS();
/* 32 */     return cxjb.icn8info(aac001, enc001);
/*    */   }
/*    */   
/*    */   public Long getEac003(Long aac001, String aae140) throws AppException {
/* 36 */     ChengxiangjubaoBS cxjb = new ChengxiangjubaoBS();
/* 37 */     return cxjb.getEac003(aac001, aae140);
/*    */   }
/*    */ 
/*    */   
/*    */   public void save(chengxiangjubaoDTO cxjbdto) throws AppException {
/* 42 */     ChengxiangjubaoBS cxjb = new ChengxiangjubaoBS();
/* 43 */     Long aaz002 = null;
/*    */     try {
/* 45 */       aaz002 = BusinessLogBS.initializeBusLog("T20024", "2");
/* 46 */     } catch (Exception e) {
/* 47 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*    */     } 
/* 49 */     cxjbdto.setAaz002(aaz002);
/* 50 */     if (cxjbdto.getFlag().equals("1")) {
/* 51 */       cxjb.save(cxjbdto);
/*    */     }
/* 53 */     if (cxjbdto.getFlag().equals("2"))
/* 54 */       cxjb.update(cxjbdto); 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\chengxiangjubao\chengxiangjubaoVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
